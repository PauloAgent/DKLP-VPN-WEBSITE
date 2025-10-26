package com.clayawky.common.entity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

@Data
@Accessors(chain = true)
@TableName(value = "sys_user_token")
public class SysUserTokenEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 5672758109903238241L;
    private Long  uid;
    private String token;
    private Date expire_date;
    private Date update_date;
    private Date create_date;
}
