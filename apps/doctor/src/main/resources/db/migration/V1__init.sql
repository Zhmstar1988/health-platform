-- doctor-service: 医生信息 + 科室类型
CREATE TABLE IF NOT EXISTS keshileixing (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  addtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  keshileixing VARCHAR(200) DEFAULT NULL COMMENT '科室类型',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='科室类型';

CREATE TABLE IF NOT EXISTS yishengxinxi (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  addtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  yishengxingming VARCHAR(200) NOT NULL COMMENT '医生姓名',
  yiyuanmingcheng VARCHAR(200) DEFAULT NULL COMMENT '医院名称',
  yishengjianjie LONGTEXT COMMENT '医生简介',
  chuzhenshijiancong DATETIME DEFAULT NULL COMMENT '出诊时间从',
  dao DATETIME DEFAULT NULL COMMENT '到',
  keshileixing VARCHAR(200) DEFAULT NULL COMMENT '科室类型',
  tupian VARCHAR(500) DEFAULT NULL COMMENT '图片',
  clicktime DATETIME DEFAULT NULL COMMENT '最近点击时间',
  clicknum INT DEFAULT 0 COMMENT '点击次数',
  PRIMARY KEY (id),
  KEY idx_keshileixing (keshileixing),
  KEY idx_clicknum (clicknum)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='医生信息';
