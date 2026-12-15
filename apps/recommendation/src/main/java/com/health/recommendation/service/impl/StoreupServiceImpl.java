package com.health.recommendation.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.health.recommendation.mapper.StoreupMapper;
import com.health.recommendation.do.StoreupDO;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class StoreupServiceImpl extends ServiceImpl<StoreupMapper, StoreupDO> {

    public Map<String, Object> queryPage(Map<String, Object> params, StoreupDO s) {
        int page = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
        int limit = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
        Page<StoreupDO> p = new Page<>(page, limit);
        QueryWrapper<StoreupDO> ew = new QueryWrapper<>();
        if (s.getUserid() != null) ew.eq("userid", s.getUserid());
        if (s.getTablename() != null) ew.eq("tablename", s.getTablename());
        ew.orderByDesc("id");
        Page<StoreupDO> result = this.page(p, ew);
        Map<String, Object> r = new HashMap<>();
        r.put("list", result.getRecords()); r.put("total", result.getTotal());
        return r;
    }

    /** 智能推荐 — 基于收藏记录的协同过滤简化版 */
    public java.util.List<StoreupDO> recommend(Long userid, int limit) {
        // 取出该用户收藏过的 tablename
        java.util.List<StoreupDO> mine = this.list(new QueryWrapper<StoreupDO>().eq("userid", userid));
        if (mine.isEmpty()) return java.util.Collections.emptyList();
        java.util.Set<String> tables = new java.util.HashSet<>();
        mine.forEach(m -> tables.add(m.getTablename()));
        // 找同 tablename 下最热门的收藏
        return this.list(new QueryWrapper<StoreupDO>()
            .in("tablename", tables)
            .ne("userid", userid)
            .orderByDesc("id")
            .last("LIMIT " + limit));
    }
}
