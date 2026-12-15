package com.health.doctor.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.health.doctor.do.YishengxinxiDO;
import java.util.Map;
public interface YishengxinxiService extends IService<YishengxinxiDO> {
    Map<String, Object> queryPage(Map<String, Object> params, YishengxinxiDO d);
    boolean isAvailable(Long id, Date time);
}
