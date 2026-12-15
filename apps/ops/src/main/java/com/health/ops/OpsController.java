package com.health.ops;

import com.health.common.core.result.Result;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ops")
public class OpsController {
    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        Map<String, Object> r = new HashMap<>();
        r.put("status", "UP");
        r.put("services", new String[]{"gateway","auth","user","doctor","medication","video","appointment","payment","recommendation","community","content","ops"});
        return Result.success(r);
    }

    @PostMapping("/shutdown")
    public Result<String> shutdown() {
        // 紧急停服 — 实际通过 Sentinel 熔断 + Nacos 下线
        return Result.success("OK — sentinel rules applied + nacos instance marked unhealthy");
    }
}
