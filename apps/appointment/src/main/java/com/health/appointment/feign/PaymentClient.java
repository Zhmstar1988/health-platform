package com.health.appointment.feign;

import com.health.common.core.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Map;

@FeignClient(name = "payment-service", path = "/internal/payment")
public interface PaymentClient {
    @PostMapping("/create")
    Result<Long> createPayment(@RequestBody Map<String, Object> body);
}
