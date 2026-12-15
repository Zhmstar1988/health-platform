package com.health.video.controller;

import com.health.video.do.JiankangshipinDO;
import com.health.video.service.impl.JiankangshipinServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/jiankangshipin")
public class JiankangshipinController {
    @Autowired private JiankangshipinServiceImpl svc;
    @GetMapping("/page") public Result<Map<String, Object>> page(@RequestParam Map<String, Object> p, JiankangshipinDO v) { return Result.success(svc.queryPage(p, v)); }
    @GetMapping("/info/{id}") public Result<JiankangshipinDO> info(@PathVariable Long id) {
        JiankangshipinDO v = svc.getById(id);
        if (v != null) { v.setClicknum(v.getClicknum() == null ? 1 : v.getClicknum() + 1); svc.updateById(v); }
        return Result.success(v);
    }
    @PostMapping("/save") public Result<Void> save(@RequestBody JiankangshipinDO v) { svc.save(v); return Result.success(); }
    @PostMapping("/update") public Result<Void> update(@RequestBody JiankangshipinDO v) { svc.updateById(v); return Result.success(); }
    @PostMapping("/delete") public Result<Void> delete(@RequestBody Long[] ids) { svc.removeByIds(Arrays.asList(ids)); return Result.success(); }
}
