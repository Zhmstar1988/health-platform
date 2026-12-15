package com.health.gateway.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;

/**
 * 全局限流过滤器 — 基于 Redis INCR 滑动窗口
 * Reactive — 使用 ReactiveStringRedisTemplate (非阻塞)
 *
 * 阈值: /auth/login QPS=10, 其他 QPS=60
 */
@Component
public class RateLimitFilter implements GlobalFilter, Ordered {

    @Autowired
    private ReactiveStringRedisTemplate redis;  // MUST be Reactive — Gateway is reactive!

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String ip = request.getRemoteAddress().getAddress().getHostAddress();
        String path = request.getURI().getPath();
        String minute = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmm"));
        String key = "rate_limit:" + ip + ":" + path + ":" + minute;

        return redis.opsForValue().increment(key)
            .flatMap(count -> {
                // 首次访问设置过期时间
                Mono<Long> expireMono = count == 1 ? redis.expire(key, Duration.ofSeconds(60)).thenReturn(count) : Mono.just(count);
                return expireMono;
            })
            .flatMap(count -> {
                int THRESHOLD = path.contains("/auth/login") ? 10 : 60;
                if (count > THRESHOLD) {
                    exchange.getResponse().setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
                    exchange.getResponse().getHeaders().add("Retry-After", "60");
                    return exchange.getResponse().setComplete();
                }
                return chain.filter(exchange);
            })
            .onErrorResume(e -> chain.filter(exchange));  // Redis DOWN → 放行 (优雅降级)
    }

    @Override
    public int getOrder() { return -90; }  // JwtAuthFilter(-100) 之后执行
}
