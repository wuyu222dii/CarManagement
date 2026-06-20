package com.wfit.carmanagement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wfit.carmanagement.domain.pojo.Comment;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CommentMapper extends BaseMapper<Comment> {
}
