package com.health.doctor.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.health.doctor.mapper.YishengxinxiMapper;
import com.health.doctor.do.YishengxinxiDO;
import com.health.doctor.service.YishengxinxiService;
import com.health.common.core.exception.BizException;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class YishengxinxiServiceImpl extends ServiceImpl<YishengxinxiMapper, YishengxinxiDO> implements YishengxinxiService {

    @Override
    public Map<String, Object> queryPage(Map<String, Object> params, YishengxinxiDO d) {
        int page = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
        int limit = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
        Page<YishengxinxiDO> p = new Page<>(page, limit);
        QueryWrapper<YishengxinxiDO> ew = new QueryWrapper<>();
        if (d.getYishengxingming() != null) ew.like("yishengxingming", d.getYishengxingming());
        if (d.getKeshileixing() != null) ew.eq("keshileixing", d.getKeshileixing());
        ew.orderByDesc("id");
        Page<YishengxinxiDO> result = this.page(p, ew);
        Map<String, Object> r = new HashMap<>();
        r.put("list", result.getRecords());
        r.put("total", result.getTotal());
        return r;
    }

    public void saveDoctor(YishengxinxiDO d) {
        if (d.getYishengxingming() == null || d.getYishengxingming().isEmpty()) throw new BizException("医生姓名必填");
        this.save(d);
    }

    @Override
    public boolean isAvailable(Long id, Date time) {
        YishengxinxiDO d = this.getById(id);
        if (d == null) return false;
        // 检查出诊时间窗口
        if (d.getChuzhenshijiancong() != null && d.getDao() != null) {
            return !time.before(d.getChuzhenshijiancong()) && !time.after(d.getDao());
        }
        return true;
    }
}
