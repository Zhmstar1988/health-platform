package com.health.gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import javax.crypto.SecretKey;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;

/**
 * JWT 认证全局过滤器
 * Reactive (WebFlux) — Gateway 是 reactive 应用
 * JJWT 0.12.x API: Jwts.parser().verifyWith(key).build() — 不是旧版 parserBuilder()
 */
@Component
public class JwtAuthFilter implements GlobalFilter, Ordered {

    private static final String[] WHITELIST = {
        "/api/auth/login",
        "/api/auth/register",
        "/actuator/**",
        "/auth/login",
        "/auth/register"
    };

    /** JJWT 0.12.x — HMAC SHA-256 key 最少 32 bytes */
    private final SecretKey signingKey = Keys.hmacShaKeyFor(
        "health-platform-secret-key-must-be-at-least-32-bytes-long!".getBytes(StandardCharsets.UTF_8)
    );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        // 白名单放行
        for (String wl : WHITELIST) {
            String pattern = wl.replace("**", ".*");
            if (path.matches(pattern)) {
                return chain.filter(exchange);
            }
        }

        String token = request.getHeaders().getFirst("Authorization");
        if (token == null || !token.startsWith("Bearer ")) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        try {
            String jwt = token.substring(7);
            // JJWT 0.12.x API — 关键！不是 .parserBuilder()
            Claims claims = Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(jwt)
                .getPayload();

            // 注入下游 header — 微服务内部通过 X-User-Id 获取用户
            ServerHttpRequest mutated = request.mutate()
                .header("X-User-Id", claims.getSubject())
                .header("X-User-Role", claims.get("role", String.class))
                .build();
            return chain.filter(exchange.mutate().request(mutated).build());
        } catch (Exception e) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
    }

    @Override
    public int getOrder() { return -100; }  // 最高优先级 — 在 RateLimit 之前
}
