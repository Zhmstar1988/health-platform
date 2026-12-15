package com.health.user.controller;

import com.health.user.do.YonghuDO;
import com.health.user.service.impl.YonghuServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/yonghu")
public class YonghuController {
    @Autowired private YonghuServiceImpl yonghuService;
    @GetMapping("/page") public Result<Map<String, Object>> page(@RequestParam Map<String, Object> p, YonghuDO y) { return Result.success(yonghuService.queryPage(p, y)); }
    @GetMapping("/info/{id}") public Result<YonghuDO> info(@PathVariable Long id) { return Result.success(yonghuService.getById(id)); }
    @PostMapping("/save") public Result<Void> save(@RequestBody YonghuDO y) { yonghuService.save(y); return Result.success(); }
    @PostMapping("/register") public Result<Void> register(@RequestBody YonghuDO y) { yonghuService.register(y); return Result.success(); }
    @PostMapping("/login") public Result<YonghuDO> login(@RequestBody YonghuDO y) { return Result.success(yonghuService.login(y.getZhanghao(), y.getMima())); }
    @PostMapping("/update") public Result<Void> update(@RequestBody YonghuDO y) { yonghuService.updateById(y); return Result.success(); }
    @PostMapping("/delete") public Result<Void> delete(@RequestBody Long[] ids) { yonghuService.removeByIds(Arrays.asList(ids)); return Result.success(); }
}
