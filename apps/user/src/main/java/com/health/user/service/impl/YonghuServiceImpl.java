package com.health.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.health.user.mapper.YonghuMapper;
import com.health.user.do.YonghuDO;
import com.health.user.service.YonghuService;
import com.health.common.core.exception.BizException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class YonghuServiceImpl extends ServiceImpl<YonghuMapper, YonghuDO> implements YonghuService {

    @Override
    public Map<String, Object> queryPage(Map<String, Object> params, YonghuDO yonghu) {
        int page = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
        int limit = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
        Page<YonghuDO> p = new Page<>(page, limit);
        QueryWrapper<YonghuDO> ew = new QueryWrapper<>();
        if (yonghu.getZhanghao() != null) ew.like("zhanghao", yonghu.getZhanghao());
        if (yonghu.getXingming() != null) ew.like("xingming", yonghu.getXingming());
        ew.orderByDesc("id");
        Page<YonghuDO> result = this.page(p, ew);
        Map<String, Object> r = new HashMap<>();
        r.put("list", result.getRecords());
        r.put("total", result.getTotal());
        return r;
    }

    public void register(YonghuDO yonghu) {
        YonghuDO existing = this.getOne(new QueryWrapper<YonghuDO>().eq("zhanghao", yonghu.getZhanghao()));
        if (existing != null) throw new BizException("账号已存在");
        this.save(yonghu);
    }

    public YonghuDO login(String zhanghao, String mima) {
        YonghuDO u = this.getOne(new QueryWrapper<YonghuDO>().eq("zhanghao", zhanghao).eq("mima", mima));
        if (u == null) throw new BizException("账号或密码错误");
        return u;
    }
}
