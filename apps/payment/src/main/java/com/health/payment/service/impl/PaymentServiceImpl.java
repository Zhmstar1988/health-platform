package com.health.payment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.health.payment.mapper.PaymentMapper;
import com.health.payment.do.PaymentDO;
import com.health.payment.service.PaymentService;
import com.health.common.core.exception.BizException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class PaymentServiceImpl extends ServiceImpl<PaymentMapper, PaymentDO> implements PaymentService {

    @Transactional  // Seata AT 分支事务 — 必须加 @Transactional
    @Override
    public Long createPayment(Map<String, Object> body) {
        PaymentDO p = new PaymentDO();
        p.setAddtime(new Date());
        p.setOrderId(body.get("appointmentId") != null ? Long.valueOf(body.get("appointmentId").toString()) : null);
        p.setOrderType(body.getOrDefault("orderType", "appointment").toString());
        p.setZhanghao(body.getOrDefault("zhanghao", "").toString());
        p.setAmount(body.get("amount") != null ? Integer.valueOf(body.get("amount").toString()) : 0);
        p.setPayStatus("待支付");
        p.setPayChannel(body.getOrDefault("channel", "MOCK").toString());
        this.save(p);
        return p.getId();
    }

    @Transactional
    @Override
    public PaymentDO pay(Long id) {
        PaymentDO p = this.getById(id);
        if (p == null) throw new BizException("支付记录不存在");
        p.setPayStatus("已支付");
        p.setAddtime(new Date());
        this.updateById(p);
        return p;
    }

    @Transactional
    @Override
    public PaymentDO refund(Long id) {
        PaymentDO p = this.getById(id);
        if (p == null) throw new BizException("支付记录不存在");
        if (!"已支付".equals(p.getPayStatus())) throw new BizException("只有已支付才能退款");
        p.setPayStatus("已退款");
        this.updateById(p);
        return p;
    }

    @Override
    public Map<String, Object> queryPage(Map<String, Object> params) {
        int page = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
        int limit = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
        Page<PaymentDO> r = this.page(new Page<>(page, limit), new QueryWrapper<PaymentDO>().orderByDesc("id"));
        Map<String, Object> res = new HashMap<>();
        res.put("list", r.getRecords()); res.put("total", r.getTotal());
        return res;
    }
}
