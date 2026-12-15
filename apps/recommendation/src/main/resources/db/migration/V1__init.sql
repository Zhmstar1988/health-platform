-- recommendation-service: 收藏表
CREATE TABLE IF NOT EXISTS storeup (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  addtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  userid BIGINT NOT NULL COMMENT '用户id',
  refid BIGINT DEFAULT NULL COMMENT '收藏id',
  tablename VARCHAR(200) DEFAULT NULL COMMENT '表名',
  name VARCHAR(200) NOT NULL COMMENT '收藏名称',
  picture VARCHAR(500) NOT NULL COMMENT '收藏图片',
  PRIMARY KEY (id),
  KEY idx_userid (userid),
  KEY idx_tablename (tablename)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收藏表';
