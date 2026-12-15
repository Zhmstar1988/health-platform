package com.health.community.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.health.community.mapper.ForumMapper;
import com.health.community.do.ForumDO;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class ForumServiceImpl extends ServiceImpl<ForumMapper, ForumDO> {

    public Map<String, Object> queryPage(Map<String, Object> params, ForumDO f) {
        int page = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
        int limit = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
        Page<ForumDO> p = new Page<>(page, limit);
        QueryWrapper<ForumDO> ew = new QueryWrapper<>();
        if (f.getTitle() != null) ew.like("title", f.getTitle());
        if (f.getUsername() != null) ew.like("username", f.getUsername());
        ew.eq("parentid", 0).orderByDesc("id");
        Page<ForumDO> result = this.page(p, ew);
        Map<String, Object> r = new HashMap<>();
        r.put("list", result.getRecords()); r.put("total", result.getTotal());
        return r;
    }
}
