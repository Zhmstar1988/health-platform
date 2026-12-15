package com.health.payment.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.health.payment.do.PaymentDO;
import java.util.Map;
public interface PaymentService extends IService<PaymentDO> {
    Long createPayment(Map<String, Object> body);
    PaymentDO pay(Long id);
    PaymentDO refund(Long id);
    Map<String, Object> queryPage(Map<String, Object> params);
}
