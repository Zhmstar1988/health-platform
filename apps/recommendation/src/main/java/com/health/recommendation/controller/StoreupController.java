package com.health.recommendation.controller;

import com.health.recommendation.do.StoreupDO;
import com.health.recommendation.service.impl.StoreupServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/storeup")
public class StoreupController {
    @Autowired private StoreupServiceImpl svc;
    @GetMapping("/page") public Result<Map<String, Object>> page(@RequestParam Map<String, Object> p, StoreupDO s) { return Result.success(svc.queryPage(p, s)); }
    @GetMapping("/recommend") public Result<java.util.List<StoreupDO>> recommend(@RequestParam Long userid, @RequestParam(defaultValue = "10") int limit) { return Result.success(svc.recommend(userid, limit)); }
    @PostMapping("/save") public Result<Void> save(@RequestBody StoreupDO s) { svc.save(s); return Result.success(); }
    @PostMapping("/delete") public Result<Void> delete(@RequestBody Long[] ids) { svc.removeByIds(Arrays.asList(ids)); return Result.success(); }
}
