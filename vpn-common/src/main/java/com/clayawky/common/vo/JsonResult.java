package com.clayawky.common.vo;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
@Setter
@Getter
@ToString
@NoArgsConstructor

public class JsonResult implements  Serializable {

    private static final long serialVersionUID = -8153908997490969009L;

    private  int state=1;
    private  String message="success";
    private  Object data;

    public JsonResult setState(int state) {
        this.state = state;
        return  this;
    }

    public  JsonResult(String message){
        this.message=message;
    }
    public  JsonResult(Object data){
        this.data=data;
    }
    public JsonResult(String message ,Object data){
        this.data=data;
        this.message=message;
    }
    public JsonResult(Throwable e) {
        this.state=-1;
        this.message=e.getMessage();
    }
}
