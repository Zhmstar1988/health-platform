package com.health.appointment.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.health.appointment.do.ZaixianyuyueDO;
import java.util.Map;

public interface ZaixianyuyueService extends IService<ZaixianyuyueDO> {
    Map<String, Object> queryPage(Map<String, Object> params, ZaixianyuyueDO z);
    /** Seata AT 分布式事务：创建预约 — 协调者 */
    ZaixianyuyueDO createAppointment(ZaixianyuyueDO z, Long doctorId);
}
