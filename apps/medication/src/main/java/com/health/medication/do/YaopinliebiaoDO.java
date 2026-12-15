package com.health.medication.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("yaopinliebiao")
public class YaopinliebiaoDO implements Serializable {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private Date addtime;
    @TableField("yaopinmingcheng") private String yaopinmingcheng;
    @TableField("yaopinleixing") private String yaopinleixing;
    @TableField("yaopinjianjie") private String yaopinjianjie;
    @TableField("shiyongzhengzhuang") private String shiyongzhengzhuang;
    @TableField("jiage") private String jiage;
    @TableField("tupian") private String tupian;
    @TableField("ispay") private String ispay;
}
