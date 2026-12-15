package com.health.community.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("chat")
public class ChatDO implements Serializable {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private Date addtime;
    @TableField("userid") private Long userid;
    @TableField("adminid") private Long adminid;
    @TableField("ask") private String ask;
    @TableField("reply") private String reply;
    @TableField("isreply") private Integer isreply;
}
