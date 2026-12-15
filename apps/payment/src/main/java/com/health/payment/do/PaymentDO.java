package com.health.payment.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("pay_record")
public class PaymentDO implements Serializable {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private Date addtime;
    @TableField("order_id") private Long orderId;
    @TableField("order_type") private String orderType;
    @TableField("zhanghao") private String zhanghao;
    @TableField("amount") private Integer amount;
    @TableField("pay_status") private String payStatus;
    @TableField("pay_channel") private String payChannel;
}
