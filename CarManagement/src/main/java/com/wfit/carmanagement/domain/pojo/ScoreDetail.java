package com.wfit.carmanagement.domain.pojo;

import com.wfit.carmanagement.domain.BasePojo;
import lombok.Data;

@Data
public class ScoreDetail extends BasePojo {
    private Long userId;
    private Long SubjectId;
    private Long getScore;
}
