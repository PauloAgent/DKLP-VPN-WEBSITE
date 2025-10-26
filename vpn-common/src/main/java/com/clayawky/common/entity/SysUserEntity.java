package com.clayawky.common.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
/**
 * 注册用户时需要的数据库字段
 * **/
@Data
@Accessors(chain = true)
@TableName(value="sys_user")
public class SysUserEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = -2950479794344291345L;
    private Long  uid;
    private String username;
    private String password;
    private String salt;
    private String email;
    private String role;
    private String mobile;
    private Integer status=1;
    private Integer head_url;
    private Date create_date;
    private Date id_card;
    private String real_name;
    private Integer user_type=0;
    private Integer super_admin=0;
    private Integer gender;
    private Integer del_flag=0;
}
