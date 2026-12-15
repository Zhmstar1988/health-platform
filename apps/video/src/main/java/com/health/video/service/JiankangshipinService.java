package com.health.video.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.health.video.do.JiankangshipinDO;
import java.util.Map;
public interface JiankangshipinService extends IService<JiankangshipinDO> {
    Map<String, Object> queryPage(Map<String, Object> params, JiankangshipinDO v);
}
