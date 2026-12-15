package com.health.appointment.controller;

import com.health.appointment.do.ZaixianyuyueDO;
import com.health.appointment.service.impl.ZaixianyuyueServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/appointment")
public class AppointmentInternalController {
    @Autowired private ZaixianyuyueServiceImpl svc;
    @GetMapping("/{id}") public Result<ZaixianyuyueDO> findById(@PathVariable Long id) { return Result.success(svc.getById(id)); }
}
