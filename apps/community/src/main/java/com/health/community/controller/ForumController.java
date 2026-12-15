package com.health.community.controller;

import com.health.community.do.ForumDO;
import com.health.community.service.impl.ForumServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/forum")
public class ForumController {
    @Autowired private ForumServiceImpl svc;
    @GetMapping("/page") public Result<Map<String, Object>> page(@RequestParam Map<String, Object> p, ForumDO f) { return Result.success(svc.queryPage(p, f)); }
    @GetMapping("/info/{id}") public Result<ForumDO> info(@PathVariable Long id) { return Result.success(svc.getById(id)); }
    @PostMapping("/save") public Result<Void> save(@RequestBody ForumDO f) { svc.save(f); return Result.success(); }
    @PostMapping("/update") public Result<Void> update(@RequestBody ForumDO f) { svc.updateById(f); return Result.success(); }
    @PostMapping("/delete") public Result<Void> delete(@RequestBody Long[] ids) { svc.removeByIds(Arrays.asList(ids)); return Result.success(); }
}
