package com.health.video.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.health.video.mapper.JiankangshipinMapper;
import com.health.video.do.JiankangshipinDO;
import com.health.video.service.JiankangshipinService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class JiankangshipinServiceImpl extends ServiceImpl<JiankangshipinMapper, JiankangshipinDO> implements JiankangshipinService {

    @Override
    public Map<String, Object> queryPage(Map<String, Object> params, JiankangshipinDO v) {
        int page = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
        int limit = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
        Page<JiankangshipinDO> p = new Page<>(page, limit);
        QueryWrapper<JiankangshipinDO> ew = new QueryWrapper<>();
        if (v.getShipinmingcheng() != null) ew.like("shipinmingcheng", v.getShipinmingcheng());
        if (v.getShipinleixing() != null) ew.eq("shipinleixing", v.getShipinleixing());
        ew.orderByDesc("clicknum");
        Page<JiankangshipinDO> result = this.page(p, ew);
        Map<String, Object> r = new HashMap<>();
        r.put("list", result.getRecords());
        r.put("total", result.getTotal());
        return r;
    }
}
