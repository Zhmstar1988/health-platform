package com.health.user.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("yonghu")
public class YonghuDO implements Serializable {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private Date addtime;
    @TableField("zhanghao") private String zhanghao;
    @TableField("mima") private String mima;
    @TableField("xingming") private String xingming;
    @TableField("xingbie") private String xingbie;
    @TableField("shouji") private String shouji;
    @TableField("youxiang") private String youxiang;
    @TableField("touxiang") private String touxiang;
}
