package com.health.community.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("forum")
public class ForumDO implements Serializable {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private Date addtime;
    @TableField("title") private String title;
    @TableField("content") private String content;
    @TableField("parentid") private Long parentid;
    @TableField("userid") private Long userid;
    @TableField("username") private String username;
    @TableField("isdone") private String isdone;
}
