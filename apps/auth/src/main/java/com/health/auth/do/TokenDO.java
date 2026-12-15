package com.health.auth.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("token")
public class TokenDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField("userid")
    private Long userid;
    @TableField("username")
    private String username;
    @TableField("tablename")
    private String tablename;
    @TableField("role")
    private String role;
    @TableField("token")
    private String token;
    @TableField("addtime")
    private Date addtime;
    @TableField("expiratedtime")
    private Date expiratedtime;
}
