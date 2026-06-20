package com.wfit.carmanagement.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.wfit.carmanagement.annotate.RequireAdmin;
import com.wfit.carmanagement.annotate.SkipLoginValidation;
import com.wfit.carmanagement.domain.Result;
import com.wfit.carmanagement.domain.TokenThreadLocal;
import com.wfit.carmanagement.domain.pojo.CarInfo;
import com.wfit.carmanagement.domain.pojo.Comment;
import com.wfit.carmanagement.domain.pojo.User;
import com.wfit.carmanagement.domain.vo.CommentSubmitVO;
import com.wfit.carmanagement.domain.vo.CommentVO;
import com.wfit.carmanagement.service.CarInfoService;
import com.wfit.carmanagement.service.CommentService;
import com.wfit.carmanagement.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

@RestController
@RequestMapping("/comment")
public class CommentController {
    @Autowired
    private CommentService commentService;

    @Autowired
    private UserService userService;

    @Autowired
    private CarInfoService carInfoService;

    @RequireAdmin
    @PostMapping
    public Result add(@RequestBody Comment comment) {
        comment.setCreateTime(new Date());
        return Result.success(commentService.save(comment));
    }

    @RequireAdmin
    @PutMapping
    public Result update(@RequestBody Comment comment) {
        return Result.success(commentService.updateById(comment));
    }

    @RequireAdmin
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        return Result.success(commentService.removeById(id));
    }

    @RequireAdmin
    @GetMapping("/list")
    public Result list() {
        List<CommentVO> commentVOS = new ArrayList<>();
        List<Comment> list = commentService.list();
        for (Comment comment : list) {
            CommentVO commentVO = new CommentVO();
            BeanUtils.copyProperties(comment, commentVO);

            Long userId = comment.getUserId();

            // 处理用户信息
            User user = userService.getById(userId);
            if (user != null) {
                commentVO.setUserName(user.getUsername());
            } else {
                commentVO.setUserName("用户已删除"); // 默认值
            }

            // 处理车辆信息（确认是否应该使用comment.getCarId()）
            CarInfo carInfo = carInfoService.getById(comment.getCarInfoId());
            if (carInfo != null) {
                commentVO.setCarName(carInfo.getName());
            } else {
                commentVO.setCarName("未命名"); // 默认值
            }

            commentVOS.add(commentVO);
        }
        commentVOS.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(commentVOS);
    }


    @SkipLoginValidation
    @GetMapping("/getCommentByCarId/{id}")
    public Result getCommentByCarId(@PathVariable("id") Long id) {
        List<CommentVO> commentVOS = new ArrayList<>();
        QueryWrapper<Comment> query = new QueryWrapper<>();
        query.eq("car_info_id",id);
        List<Comment> list = commentService.list(query);
        for(Comment comment:list){
            CommentVO commentVO = new CommentVO();
            CarInfo carInfo = carInfoService.getById(comment.getCarInfoId());
            User user = userService.getById(comment.getUserId());
            BeanUtils.copyProperties(comment,commentVO);
            commentVO.setUserName(user.getUsername());
            commentVO.setImg(user.getImg());
            commentVO.setCarName(carInfo.getName());
            commentVOS.add(commentVO);
        }
        commentVOS.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));
        return Result.success(commentVOS);
    }

    @RequireAdmin
    @GetMapping("/{id}")
    public Result queryById(@PathVariable Long id) {
        return Result.success(commentService.getById(id));
    }

    @RequireAdmin
    @PostMapping("/query")
    public Result query(@RequestBody CommentVO query) {
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(query.getCarInfoId() != null, Comment::getCarInfoId, query.getCarInfoId());
        wrapper.eq(query.getUserId() != null, Comment::getUserId, query.getUserId());
        List<Comment> comments = commentService.list(wrapper);
        comments.sort((o1, o2) -> o2.getId().compareTo(o1.getId()));

        List<CommentVO> commentVOS = new ArrayList<>();
        for (Comment comment : comments) {
            User user = userService.getById(comment.getUserId());
            CommentVO commentVO = new CommentVO();
            CarInfo carInfo = carInfoService.getById(comment.getCarInfoId());
            BeanUtils.copyProperties(comment, commentVO);
            if (user != null) {
                commentVO.setUserName(user.getUsername());
            }
            if (carInfo != null) {
                commentVO.setCarName(carInfo.getName());
            }
            commentVOS.add(commentVO);
        }
        return Result.success(commentVOS);
    }

    @PostMapping("/submitComment")
    public Result submitComment(@RequestBody CommentSubmitVO submitVO){
        Comment comment = new Comment();
        comment.setContent(submitVO.getComment());
        comment.setCarInfoId(submitVO.getCarInfoId());
        comment.setUserId(TokenThreadLocal.getUserId());
        comment.setCreateTime(new Date());
        commentService.save(comment);
        return Result.success("评论成功");
    }

}
