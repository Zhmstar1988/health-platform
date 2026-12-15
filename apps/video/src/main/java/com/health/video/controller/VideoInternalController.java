package com.health.video.controller;

import com.health.video.do.JiankangshipinDO;
import com.health.video.service.impl.JiankangshipinServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/video")
public class VideoInternalController {
    @Autowired private JiankangshipinServiceImpl svc;
    @GetMapping("/{id}") public Result<JiankangshipinDO> findById(@PathVariable Long id) { return Result.success(svc.getById(id)); }
}
