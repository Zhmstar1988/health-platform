package com.health.auth.service.impl;

import com.health.auth.mapper.UserMapper;
import com.health.auth.mapper.TokenMapper;
import com.health.auth.do.UserDO;
import com.health.auth.do.TokenDO;
import com.health.auth.service.AuthService;
import com.health.common.core.exception.BizException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class AuthServiceImpl implements AuthService {

    private static final SecretKey KEY = Keys.hmacShaKeyFor(
        "health-platform-secret-key-must-be-at-least-32-bytes-long!".getBytes(StandardCharsets.UTF_8)
    );

    @Autowired private UserMapper userMapper;
    @Autowired private TokenMapper tokenMapper;

    @Override
    @Transactional
    public String login(String username, String password, String tablename) {
        UserDO user = userMapper.selectOne(
            new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<UserDO>()
                .eq("username", username).eq("password", password)
        );
        if (user == null) throw new BizException("用户名或密码错误");

        String jwt = Jwts.builder()
            .subject(String.valueOf(user.getId()))
            .claim("role", user.getRole())
            .claim("tablename", tablename)
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + 3600_000))
            .signWith(KEY)
            .compact();

        TokenDO t = new TokenDO();
        t.setUserid(user.getId());
        t.setUsername(username);
        t.setTablename(tablename);
        t.setRole(user.getRole());
        t.setToken(jwt);
        t.setExpiratedtime(new Date(System.currentTimeMillis() + 3600_000));
        tokenMapper.insert(t);
        return jwt;
    }

    @Override public boolean register(String username, String password) {
        UserDO u = new UserDO(); u.setUsername(username); u.setPassword(password); u.setRole("用户");
        return userMapper.insert(u) > 0;
    }

    @Override public void logout(String token) {
        tokenMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<TokenDO>().eq("token", token));
    }

    @Override public boolean validateToken(String token) {
        try {
            Jwts.parser().verifyWith(KEY).build().parseSignedClaims(token);
            return true;
        } catch (Exception e) { return false; }
    }
}
