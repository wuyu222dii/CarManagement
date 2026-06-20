package com.wfit.carmanagement.domain.pojo;

import com.wfit.carmanagement.domain.BasePojo;
import lombok.Data;

@Data
public class Reply extends BasePojo {
    private Long userId;
    private String answer;
    private Integer isRight;

}
