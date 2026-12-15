-- video-service: 健康视频 + 视频类型 + 视频评论
CREATE TABLE IF NOT EXISTS shipinleixing (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  addtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  shipinleixing VARCHAR(200) DEFAULT NULL COMMENT '视频类型',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='视频类型';

CREATE TABLE IF NOT EXISTS jiankangshipin (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  addtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  shipinmingcheng VARCHAR(200) NOT NULL COMMENT '视频名称',
  shipinleixing VARCHAR(200) NOT NULL COMMENT '视频类型',
  shipinjianjie LONGTEXT COMMENT '视频简介',
  shipin VARCHAR(500) DEFAULT NULL COMMENT '视频 (MinIO key)',
  tupian VARCHAR(500) DEFAULT NULL COMMENT '图片',
  thumbsupnum INT DEFAULT 0 COMMENT '赞',
  crazilynum INT DEFAULT 0 COMMENT '踩',
  clicktime DATETIME DEFAULT NULL COMMENT '最近点击时间',
  clicknum INT DEFAULT 0 COMMENT '点击次数',
  PRIMARY KEY (id),
  KEY idx_shipinleixing (shipinleixing),
  KEY idx_clicknum (clicknum)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='健康视频';

CREATE TABLE IF NOT EXISTS discussjiankangshipin (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
  addtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  refid BIGINT NOT NULL COMMENT '关联表id',
  userid BIGINT NOT NULL COMMENT '用户id',
  nickname VARCHAR(200) DEFAULT NULL COMMENT '用户名',
  content LONGTEXT NOT NULL COMMENT '评论内容',
  reply LONGTEXT COMMENT '回复内容',
  PRIMARY KEY (id),
  KEY idx_refid (refid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='健康视频评论表';
