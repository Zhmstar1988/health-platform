package com.health.appointment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.health.appointment.mapper.ZaixianyuyueMapper;
import com.health.appointment.do.ZaixianyuyueDO;
import com.health.appointment.service.ZaixianyuyueService;
import com.health.appointment.feign.DoctorClient;
import com.health.appointment.feign.VideoClient;
import com.health.appointment.feign.PaymentClient;
import com.health.common.core.exception.BizException;
import com.health.common.core.util.SnowflakeIdGenerator;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class ZaixianyuyueServiceImpl extends ServiceImpl<ZaixianyuyueMapper, ZaixianyuyueDO> implements ZaixianyuyueService {

    @Autowired private DoctorClient doctorClient;
    @Autowired private VideoClient videoClient;
    @Autowired private PaymentClient paymentClient;

    @Override
    public Map<String, Object> queryPage(Map<String, Object> params, ZaixianyuyueDO z) {
        int page = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
        int limit = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
        Page<ZaixianyuyueDO> p = new Page<>(page, limit);
        QueryWrapper<ZaixianyuyueDO> ew = new QueryWrapper<>();
        if (z.getZhanghao() != null) ew.eq("zhanghao", z.getZhanghao());
        if (z.getYishengxingming() != null) ew.like("yishengxingming", z.getYishengxingming());
        ew.orderByDesc("id");
        Page<ZaixianyuyueDO> result = this.page(p, ew);
        Map<String, Object> r = new HashMap<>();
        r.put("list", result.getRecords());
        r.put("total", result.getTotal());
        return r;
    }

    /**
     * Seata AT 分布式事务 — COORDINATOR
     * 事务链：appointment-service → doctor-service(availability check via Feign)
     *                                 → video-service(content lock if booking video consultation)
     *                                 → payment-service(create payment) → 本地 INSERT
     * 全部参与方需要 seata-spring-boot-starter + undo_log 表
     */
    @Override
    @GlobalTransactional(
        rollbackFor = Exception.class,
        timeoutMills = 30000,
        name = "createAppointment"   // 唯一事务名 — 显示在 Seata Server 控制台
    )
    public ZaixianyuyueDO createAppointment(ZaixianyuyueDO z, Long doctorId) {
        // Step 1: 医生可用性检查 — 远程 Feign 调用 (注册 Seata 分支事务)
        Boolean available = doctorClient.isAvailable(doctorId, z.getYuyueshijian().getTime()).getData();
        if (available == null || !available) {
            throw new BizException("医生在预约时间不可出诊");
        }

        // Step 2: 确认医生存在
        Object doctor = doctorClient.findById(doctorId).getData();
        if (doctor == null) throw new BizException("医生不存在");

        // Step 3: 远程调用 payment-service 创建支付记录 (注册 Seata 分支事务)
        Map<String, Object> payBody = new HashMap<>();
        payBody.put("appointmentId", -1L); // 占位，本地插入后更新
        payBody.put("zhanghao", z.getZhanghao());
        payBody.put("amount", 0); // 在线预约目前免费
        Long payId = paymentClient.createPayment(payBody).getData();
        if (payId == null) throw new BizException("支付记录创建失败");

        // Step 4: 本地 INSERT — Seata 代理数据源自动写 undo_log
        if (z.getId() == null) {
            z.setId(SnowflakeIdGenerator.getInstance().nextId());
        }
        z.setAddtime(new Date());
        this.save(z);

        return z;
    }
}
