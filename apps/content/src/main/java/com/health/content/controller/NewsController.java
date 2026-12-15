package com.health.content.controller;

import com.health.content.do.NewsDO;
import com.health.content.service.impl.NewsServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/news")
public class NewsController {
    @Autowired private NewsServiceImpl svc;
    @GetMapping("/page") public Result<Map<String, Object>> page(@RequestParam Map<String, Object> p, NewsDO n) { return Result.success(svc.queryPage(p, n)); }
    @GetMapping("/info/{id}") public Result<NewsDO> info(@PathVariable Long id) { return Result.success(svc.getById(id)); }
    @PostMapping("/save") public Result<Void> save(@RequestBody NewsDO n) { svc.saveNews(n); return Result.success(); }
    @PostMapping("/update") public Result<Void> update(@RequestBody NewsDO n) { svc.updateById(n); return Result.success(); }
    @PostMapping("/delete") public Result<Void> delete(@RequestBody Long[] ids) { svc.removeByIds(Arrays.asList(ids)); return Result.success(); }
}
