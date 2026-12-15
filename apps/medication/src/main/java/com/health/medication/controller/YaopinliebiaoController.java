package com.health.medication.controller;

import com.health.medication.do.YaopinliebiaoDO;
import com.health.medication.service.impl.YaopinliebiaoServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/yaopinliebiao")
public class YaopinliebiaoController {
    @Autowired private YaopinliebiaoServiceImpl svc;
    @GetMapping("/page") public Result<Map<String, Object>> page(@RequestParam Map<String, Object> p, YaopinliebiaoDO y) { return Result.success(svc.queryPage(p, y)); }
    @GetMapping("/info/{id}") public Result<YaopinliebiaoDO> info(@PathVariable Long id) { return Result.success(svc.getById(id)); }
    @PostMapping("/save") public Result<Void> save(@RequestBody YaopinliebiaoDO y) { svc.saveYaopin(y); return Result.success(); }
    @PostMapping("/update") public Result<Void> update(@RequestBody YaopinliebiaoDO y) { svc.updateById(y); return Result.success(); }
    @PostMapping("/delete") public Result<Void> delete(@RequestBody Long[] ids) { svc.removeByIds(Arrays.asList(ids)); return Result.success(); }
}
