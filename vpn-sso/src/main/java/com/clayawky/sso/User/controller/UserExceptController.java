package com.clayawky.sso.User.controller;

import com.clayawky.common.exception.ErrorCode;
import com.clayawky.common.vo.JsonResult;
import com.nimbusds.jose.JOSEException;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;
@RestController
public class UserExceptController {
    @RequestMapping("/noauth")
    @RequestBody
    public JsonResult unAuthorization() throws ParseException, JOSEException {
        JsonResult fail = new JsonResult();
        fail.setMessage("账号没有授权无法访问");
        fail.setState(ErrorCode.UNAUTHORIZED);
        return fail;
    }
}
