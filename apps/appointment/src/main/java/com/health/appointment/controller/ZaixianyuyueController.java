package com.health.appointment.controller;

import com.health.appointment.do.ZaixianyuyueDO;
import com.health.appointment.service.impl.ZaixianyuyueServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/zaixianyuyue")
public class ZaixianyuyueController {
    @Autowired private ZaixianyuyueServiceImpl svc;
    @GetMapping("/page") public Result<Map<String, Object>> page(@RequestParam Map<String, Object> p, ZaixianyuyueDO z) { return Result.success(svc.queryPage(p, z)); }
    @GetMapping("/info/{id}") public Result<ZaixianyuyueDO> info(@PathVariable Long id) {
        ZaixianyuyueDO z = svc.getById(id);
        if (z != null) { z.setClicknum(z.getClicknum() == null ? 1 : z.getClicknum() + 1); svc.updateById(z); }
        return Result.success(z);
    }
    @PostMapping("/save") public Result<Void> save(@RequestBody ZaixianyuyueDO z) { svc.save(z); return Result.success(); }
    /** Seata AT 分布式事务入口 — 真实业务流程 */
    @PostMapping("/book") public Result<ZaixianyuyueDO> book(@RequestBody ZaixianyuyueDO z, @RequestParam Long doctorId) {
        return Result.success(svc.createAppointment(z, doctorId));
    }
    @PostMapping("/update") public Result<Void> update(@RequestBody ZaixianyuyueDO z) { svc.updateById(z); return Result.success(); }
    @PostMapping("/delete") public Result<Void> delete(@RequestBody Long[] ids) { svc.removeByIds(Arrays.asList(ids)); return Result.success(); }
}
