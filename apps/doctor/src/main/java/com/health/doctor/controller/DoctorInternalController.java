package com.health.doctor.controller;

import com.health.doctor.do.YishengxinxiDO;
import com.health.doctor.service.impl.YishengxinxiServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Date;

@RestController
@RequestMapping("/internal/doctor")
public class DoctorInternalController {
    @Autowired private YishengxinxiServiceImpl svc;
    @GetMapping("/{id}") public Result<YishengxinxiDO> findById(@PathVariable Long id) { return Result.success(svc.getById(id)); }
    @GetMapping("/{id}/available") public Result<Boolean> isAvailable(@PathVariable Long id, @RequestParam long timestamp) { return Result.success(svc.isAvailable(id, new Date(timestamp))); }
}
