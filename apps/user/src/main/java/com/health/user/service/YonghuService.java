package com.health.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.health.user.do.YonghuDO;
import java.util.Map;

public interface YonghuService extends IService<YonghuDO> {
    Map<String, Object> queryPage(Map<String, Object> params, YonghuDO yonghu);
}
