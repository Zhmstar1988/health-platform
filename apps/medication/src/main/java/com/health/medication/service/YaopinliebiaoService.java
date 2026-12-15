package com.health.medication.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.health.medication.do.YaopinliebiaoDO;
import java.util.Map;
public interface YaopinliebiaoService extends IService<YaopinliebiaoDO> {
    Map<String, Object> queryPage(Map<String, Object> params, YaopinliebiaoDO y);
    void markPaid(Long id);
}
