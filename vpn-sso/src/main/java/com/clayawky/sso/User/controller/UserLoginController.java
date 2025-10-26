package com.clayawky.sso.User.controller;
import com.clayawky.sso.User.dto.SysUserLoginDTO;
import com.clayawky.sso.User.oauth2.SysUserToken;
import com.clayawky.sso.User.services.SysUserService;
import com.clayawky.common.vo.JsonResult;
import com.nimbusds.jose.JOSEException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.Map;

@Controller
@Api(tags="用户请求")
@Slf4j
@RestController
@RequestMapping("user")
public class UserLoginController {
@Autowired
public SysUserToken token;
@Autowired
private SysUserService sysUserService;
    @ApiOperation(value = "登录",notes = "用于用户的登录接口,要么账号或者手机号和密码登录，要么手机和验证码登录，两个选择必须选一个！",
            httpMethod = "POST")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "username", value = "登录账号", dataType = "String", paramType = "query",dataTypeClass = String.class, example = "lihailin9073", required = false),
            @ApiImplicitParam(name = "password", value = "登录密码", dataType = "String", paramType = "query", dataTypeClass = String.class,example = "123456", required = false),
            @ApiImplicitParam(name = "verifyCode", value = "验证码", dataType = "String", paramType = "query", dataTypeClass = String.class,example = "3679", required =false),
    })
    @PostMapping("/login")
    public JsonResult userLogin( SysUserLoginDTO user) throws ParseException, JOSEException {
        Subject subject= SecurityUtils.getSubject();
        UsernamePasswordToken token=new UsernamePasswordToken();
        token.setUsername(user.getUsername());
        token.setPassword(user.getPassword().toCharArray());
        subject.login(token);
        JsonResult success = new JsonResult();
      return success;
  }
    @ApiOperation(value = "注册",  notes = "用于用户的注册接口", httpMethod = "POST")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "mobile", value = "手机号码", dataType = "String", paramType = "query",dataTypeClass = String.class,example = "13802780104", required = true),
            @ApiImplicitParam(name = "username", value = "登录账号", dataType = "String", paramType = "query",dataTypeClass = String.class, example = "lihailin9073", required = true),
            @ApiImplicitParam(name = "password", value = "登录密码", dataType = "String", paramType = "query",dataTypeClass = String.class ,example = "123456", required = true),
            @ApiImplicitParam(name = "validate_code", value = "验证码", dataType = "String", paramType = "query",dataTypeClass = String.class ,example = "3679", required =true),
    })
    @PostMapping("/regist")
    public JsonResult userRegist(String username,String password,String mobile,String validate_code)  {
      Map info=  sysUserService.sysUserRegistry(username,password,mobile);
      return new JsonResult(info);
    }
    @ApiOperation(value = "Token",  notes = "用于测试token接口",
            httpMethod = "POST")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "token", value = "token", dataType = "String",dataTypeClass = String.class, paramType = "query", required =true),
    })
    @PostMapping("/testoken")
    public JsonResult userTokenTest(String token) throws JOSEException, ParseException {
        System.out.println(token);
        JsonResult success = new JsonResult(this.token.volidToken(token));
        return success;
    }
}
