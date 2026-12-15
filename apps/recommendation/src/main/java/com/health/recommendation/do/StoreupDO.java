package com.health.recommendation.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("storeup")
public class StoreupDO implements Serializable {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private Date addtime;
    @TableField("userid") private Long userid;
    @TableField("refid") private Long refid;
    @TableField("tablename") private String tablename;
    @TableField("name") private String name;
    @TableField("picture") private String picture;
}
