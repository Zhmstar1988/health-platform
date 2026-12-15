package com.health.doctor.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("yishengxinxi")
public class YishengxinxiDO implements Serializable {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private Date addtime;
    @TableField("yishengxingming") private String yishengxingming;
    @TableField("yiyuanmingcheng") private String yiyuanmingcheng;
    @TableField("yishengjianjie") private String yishengjianjie;
    @TableField("chuzhenshijiancong") private Date chuzhenshijiancong;
    @TableField("dao") private Date dao;
    @TableField("keshileixing") private String keshileixing;
    @TableField("tupian") private String tupian;
    @TableField("clicktime") private Date clicktime;
    @TableField("clicknum") private Integer clicknum;
}
