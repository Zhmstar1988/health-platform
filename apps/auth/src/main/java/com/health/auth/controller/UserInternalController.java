package com.health.auth.controller;

import com.health.auth.mapper.UserMapper;
import com.health.auth.do.UserDO;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/user")
public class UserInternalController {
    @Autowired private UserMapper userMapper;

    @GetMapping("/{id}")
    public Result<UserDO> findById(@PathVariable Long id) {
        return Result.success(userMapper.selectById(id));
    }
}
