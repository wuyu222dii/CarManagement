package com.wfit.carmanagement.domain.vo;

import com.wfit.carmanagement.domain.pojo.Comment;
import lombok.Data;

@Data
public class CommentVO extends Comment {
    private String userName;
    private String carName;
    private String img;
}
