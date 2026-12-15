package com.health.medication.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.health.medication.mapper.YaopinliebiaoMapper;
import com.health.medication.do.YaopinliebiaoDO;
import com.health.medication.service.YaopinliebiaoService;
import com.health.common.core.exception.BizException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class YaopinliebiaoServiceImpl extends ServiceImpl<YaopinliebiaoMapper, YaopinliebiaoDO> implements YaopinliebiaoService {

    @Override
    public Map<String, Object> queryPage(Map<String, Object> params, YaopinliebiaoDO y) {
        int page = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
        int limit = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
        Page<YaopinliebiaoDO> p = new Page<>(page, limit);
        QueryWrapper<YaopinliebiaoDO> ew = new QueryWrapper<>();
        if (y.getYaopinmingcheng() != null) ew.like("yaopinmingcheng", y.getYaopinmingcheng());
        if (y.getYaopinleixing() != null) ew.eq("yaopinleixing", y.getYaopinleixing());
        ew.orderByDesc("id");
        Page<YaopinliebiaoDO> result = this.page(p, ew);
        Map<String, Object> r = new HashMap<>();
        r.put("list", result.getRecords());
        r.put("total", result.getTotal());
        return r;
    }

    public void saveYaopin(YaopinliebiaoDO y) {
        if (y.getYaopinmingcheng() == null || y.getYaopinmingcheng().isEmpty()) throw new BizException("药品名称必填");
        this.save(y);
    }

    @Transactional
    @Override
    public void markPaid(Long id) {
        YaopinliebiaoDO y = this.getById(id);
        if (y == null) throw new BizException("药品不存在");
        y.setIspay("已支付");
        this.updateById(y);
    }
}
