package com.health.appointment.feign;

import com.health.common.core.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "doctor-service", path = "/internal/doctor")
public interface DoctorClient {
    @GetMapping("/{id}")
    Result<Object> findById(@PathVariable("id") Long id);

    @GetMapping("/{id}/available")
    Result<Boolean> isAvailable(@PathVariable("id") Long id, @RequestParam("timestamp") long timestamp);
}
