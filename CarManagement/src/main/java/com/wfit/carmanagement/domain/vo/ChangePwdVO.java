package com.wfit.carmanagement.domain.vo;

import lombok.Data;

@Data
public class ChangePwdVO {
    private String oldPwd;
    private String newPwd;
}
