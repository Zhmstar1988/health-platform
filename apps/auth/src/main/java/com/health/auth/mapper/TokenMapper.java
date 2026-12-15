package com.health.auth.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.health.auth.do.TokenDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TokenMapper extends BaseMapper<TokenDO> {}
