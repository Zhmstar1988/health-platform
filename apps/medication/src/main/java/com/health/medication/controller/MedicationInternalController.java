package com.health.medication.controller;

import com.health.medication.do.YaopinliebiaoDO;
import com.health.medication.service.impl.YaopinliebiaoServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/medication")
public class MedicationInternalController {
    @Autowired private YaopinliebiaoServiceImpl svc;
    @GetMapping("/{id}") public Result<YaopinliebiaoDO> findById(@PathVariable Long id) { return Result.success(svc.getById(id)); }
    @PostMapping("/{id}/paid") public Result<Void> markPaid(@PathVariable Long id) { svc.markPaid(id); return Result.success(); }
}
