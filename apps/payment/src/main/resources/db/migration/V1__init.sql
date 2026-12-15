-- payment-service: 支付记录 (Seata AT 分支)
CREATE TABLE IF NOT EXISTS pay_record (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  addtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  order_id BIGINT DEFAULT NULL COMMENT '订单ID (预约ID)',
  order_type VARCHAR(50) DEFAULT 'appointment' COMMENT '订单类型',
  zhanghao VARCHAR(200) DEFAULT NULL COMMENT '用户账号',
  amount INT DEFAULT 0 COMMENT '金额 (分)',
  pay_status VARCHAR(50) DEFAULT '待支付' COMMENT '支付状态: 待支付/已支付/已退款',
  pay_channel VARCHAR(50) DEFAULT 'MOCK' COMMENT '支付渠道: ALIPAY/WECHAT/MOCK',
  PRIMARY KEY (id),
  KEY idx_order_id (order_id),
  KEY idx_zhanghao (zhanghao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='支付记录';
