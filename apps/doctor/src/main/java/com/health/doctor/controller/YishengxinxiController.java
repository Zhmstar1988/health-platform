package com.health.doctor.controller;

import com.health.doctor.do.YishengxinxiDO;
import com.health.doctor.service.impl.YishengxinxiServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/yishengxinxi")
public class YishengxinxiController {
    @Autowired private YishengxinxiServiceImpl svc;
    @GetMapping("/page") public Result<Map<String, Object>> page(@RequestParam Map<String, Object> p, YishengxinxiDO d) { return Result.success(svc.queryPage(p, d)); }
    @GetMapping("/info/{id}") public Result<YishengxinxiDO> info(@PathVariable Long id) {
        YishengxinxiDO d = svc.getById(id);
        if (d != null) { d.setClicknum(d.getClicknum() == null ? 1 : d.getClicknum() + 1); svc.updateById(d); }
        return Result.success(d);
    }
    @PostMapping("/save") public Result<Void> save(@RequestBody YishengxinxiDO d) { svc.saveDoctor(d); return Result.success(); }
    @PostMapping("/update") public Result<Void> update(@RequestBody YishengxinxiDO d) { svc.updateById(d); return Result.success(); }
    @PostMapping("/delete") public Result<Void> delete(@RequestBody Long[] ids) { svc.removeByIds(Arrays.asList(ids)); return Result.success(); }
}
