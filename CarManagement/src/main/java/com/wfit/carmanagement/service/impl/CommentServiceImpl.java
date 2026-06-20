package com.wfit.carmanagement.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wfit.carmanagement.domain.pojo.Comment;
import com.wfit.carmanagement.mapper.CommentMapper;
import com.wfit.carmanagement.service.CommentService;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {
}
