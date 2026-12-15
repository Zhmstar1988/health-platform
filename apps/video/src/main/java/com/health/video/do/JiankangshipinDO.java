package com.health.video.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("jiankangshipin")
public class JiankangshipinDO implements Serializable {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private Date addtime;
    @TableField("shipinmingcheng") private String shipinmingcheng;
    @TableField("shipinleixing") private String shipinleixing;
    @TableField("shipinjianjie") private String shipinjianjie;
    @TableField("shipin") private String shipin;
    @TableField("tupian") private String tupian;
    @TableField("thumbsupnum") private Integer thumbsupnum;
    @TableField("crazilynum") private Integer crazilynum;
    @TableField("clicktime") private Date clicktime;
    @TableField("clicknum") private Integer clicknum;
}
