package com.clayawky.sso.controller;

import com.clayawky.common.vo.JsonResult;
import com.clayawky.sso.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//要求返回的是JSON数据
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @RequestMapping("/getMsg")
    public String getMsg() {
        return "单点登陆系统配置成功!!!!";
    }
    @RequestMapping("/check/{param}/{type}")
    public JsonResult checkUser(@PathVariable String param,
                                @PathVariable Integer type,
                                String callback) {
        //查询后台数据库,检查数据是否存在.
        Boolean flag = userService.checkUser(param,type);
        //封装返回值结果x
        JsonResult sysResult=new JsonResult(callback);
        return sysResult;
    }
}
