package com.clayawky.sso.User.dto;

import lombok.Data;

@Data
public class SysUserLoginDTO {
private String username;
private  String password;
private  String verifyCode;
}
