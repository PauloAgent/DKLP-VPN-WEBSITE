package com.clayawky.sso.User.dto;

import lombok.Data;

@Data
public class SysUserPhoneLoginDTO {
    private String phoneNumber;
    private String verifyCode;
}
