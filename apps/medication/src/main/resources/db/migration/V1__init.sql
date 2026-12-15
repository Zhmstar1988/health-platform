-- medication-service: 药品列表 + 药品类型
-- 注意: ShardingSphere 4库4表按 yaopinleixing 分片 (运行时配置)
CREATE TABLE IF NOT EXISTS yaopinleixing (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  addtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  yaopinleixing VARCHAR(200) DEFAULT NULL COMMENT '药品类型',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='药品类型';

CREATE TABLE IF NOT EXISTS yaopinliebiao (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  addtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  yaopinmingcheng VARCHAR(200) DEFAULT NULL COMMENT '药品名称',
  yaopinleixing VARCHAR(200) DEFAULT NULL COMMENT '药品类型',
  yaopinjianjie LONGTEXT COMMENT '药品简介',
  shiyongzhengzhuang LONGTEXT COMMENT '适用症状',
  jiage VARCHAR(50) DEFAULT NULL COMMENT '价格',
  tupian VARCHAR(500) DEFAULT NULL COMMENT '图片',
  ispay VARCHAR(50) DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (id),
  KEY idx_yaopinleixing (yaopinleixing)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='药品列表';
