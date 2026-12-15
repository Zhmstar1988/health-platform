package com.health.user.controller;

import com.health.user.do.YonghuDO;
import com.health.user.service.impl.YonghuServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/yonghu")
public class YonghuInternalController {
    @Autowired private YonghuServiceImpl yonghuService;
    @GetMapping("/{id}") public Result<YonghuDO> findById(@PathVariable Long id) { return Result.success(yonghuService.getById(id)); }
}
