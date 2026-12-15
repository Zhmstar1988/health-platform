package com.health.appointment.feign;

import com.health.common.core.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "video-service", path = "/internal/video")
public interface VideoClient {
    @GetMapping("/{id}")
    Result<Object> findById(@PathVariable("id") Long id);
}
