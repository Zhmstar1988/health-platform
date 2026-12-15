package com.health.content.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.health.content.mapper.NewsMapper;
import com.health.content.do.NewsDO;
import com.health.common.core.exception.BizException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class NewsServiceImpl extends ServiceImpl<NewsMapper, NewsDO> {

    public Map<String, Object> queryPage(Map<String, Object> params, NewsDO n) {
        int page = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
        int limit = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
        Page<NewsDO> p = new Page<>(page, limit);
        QueryWrapper<NewsDO> ew = new QueryWrapper<>();
        if (n.getTitle() != null) ew.like("title", n.getTitle());
        ew.orderByDesc("id");
        Page<NewsDO> result = this.page(p, ew);
        Map<String, Object> r = new HashMap<>();
        r.put("list", result.getRecords()); r.put("total", result.getTotal());
        return r;
    }

    public void saveNews(NewsDO n) {
        if (n.getTitle() == null || n.getTitle().isEmpty()) throw new BizException("标题必填");
        if (n.getContent() == null || n.getContent().isEmpty()) throw new BizException("内容必填");
        this.save(n);
    }
}
