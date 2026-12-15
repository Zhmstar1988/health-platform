-- appointment-service: 在线预约 (Seata AT 协调者)
-- 注意: 4库16表 ShardingSphere 分片 (运行时配置)
CREATE TABLE IF NOT EXISTS zaixianyuyue (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  addtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  zhanghao VARCHAR(200) DEFAULT NULL COMMENT '账号',
  xingming VARCHAR(200) DEFAULT NULL COMMENT '姓名',
  yishengxingming VARCHAR(200) NOT NULL COMMENT '医生姓名',
  yiyuanmingcheng VARCHAR(200) NOT NULL COMMENT '医院名称',
  keshileixing VARCHAR(200) NOT NULL COMMENT '科室类型',
  chuzhenshijiancong DATETIME NOT NULL COMMENT '出诊时间从',
  dao DATETIME NOT NULL COMMENT '到',
  yishengjianjie LONGTEXT COMMENT '医生简介',
  tupian VARCHAR(500) DEFAULT NULL COMMENT '图片',
  yuyueshijian DATETIME NOT NULL COMMENT '预约时间',
  clicknum INT DEFAULT 0 COMMENT '点击次数',
  PRIMARY KEY (id),
  KEY idx_zhanghao (zhanghao),
  KEY idx_yuyueshijian (yuyueshijian),
  KEY idx_yishengxingming (yishengxingming)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='在线预约';
