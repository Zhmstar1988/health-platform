package com.health.doctor.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("keshileixing")
public class KeshileixingDO implements Serializable {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private Date addtime;
    @TableField("keshileixing") private String keshileixing;
}
