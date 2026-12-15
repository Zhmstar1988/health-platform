package com.health.auth.controller;

import com.health.auth.service.AuthService;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired private AuthService authService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> body) {
        String token = authService.login(body.get("username"), body.get("password"), body.getOrDefault("tablename", "users"));
        Map<String, Object> r = new HashMap<>();
        r.put("token", token);
        return Result.success(r);
    }

    @PostMapping("/register")
    public Result<Void> register(@RequestBody Map<String, String> body) {
        authService.register(body.get("username"), body.get("password"));
        return Result.success();
    }

    @PostMapping("/logout")
    public Result<Void> logout(@RequestHeader(value = "Authorization", required = false) String auth) {
        if (auth != null && auth.startsWith("Bearer ")) authService.logout(auth.substring(7));
        return Result.success();
    }
}
