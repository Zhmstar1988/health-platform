package com.health.appointment.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("zaixianyuyue")
public class ZaixianyuyueDO implements Serializable {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private Date addtime;
    @TableField("zhanghao") private String zhanghao;
    @TableField("xingming") private String xingming;
    @TableField("yishengxingming") private String yishengxingming;
    @TableField("yiyuanmingcheng") private String yiyuanmingcheng;
    @TableField("keshileixing") private String keshileixing;
    @TableField("chuzhenshijiancong") private Date chuzhenshijiancong;
    @TableField("dao") private Date dao;
    @TableField("yishengjianjie") private String yishengjianjie;
    @TableField("tupian") private String tupian;
    @TableField("yuyueshijian") private Date yuyueshijian;
    @TableField("clicknum") private Integer clicknum;
}
