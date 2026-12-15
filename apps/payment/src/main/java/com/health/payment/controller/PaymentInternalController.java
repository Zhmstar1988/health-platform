package com.health.payment.controller;

import com.health.payment.service.impl.PaymentServiceImpl;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/internal/payment")
public class PaymentInternalController {
    @Autowired private PaymentServiceImpl svc;
    @PostMapping("/create") public Result<Long> create(@RequestBody Map<String, Object> body) { return Result.success(svc.createPayment(body)); }
}
