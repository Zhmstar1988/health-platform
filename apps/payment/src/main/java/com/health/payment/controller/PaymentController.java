package com.health.payment.controller;

import com.health.payment.service.impl.PaymentServiceImpl;
import com.health.payment.do.PaymentDO;
import com.health.common.core.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    @Autowired private PaymentServiceImpl svc;
    @GetMapping("/page") public Result<Map<String, Object>> page(@RequestParam Map<String, Object> p) { return Result.success(svc.queryPage(p)); }
    @GetMapping("/info/{id}") public Result<PaymentDO> info(@PathVariable Long id) { return Result.success(svc.getById(id)); }
    @PostMapping("/{id}/pay") public Result<PaymentDO> pay(@PathVariable Long id) { return Result.success(svc.pay(id)); }
    @PostMapping("/{id}/refund") public Result<PaymentDO> refund(@PathVariable Long id) { return Result.success(svc.refund(id)); }
}
