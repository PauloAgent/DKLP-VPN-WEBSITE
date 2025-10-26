package com.clayawky.common.exception;

public class TokenException extends  RuntimeException {
    private  String token;
    private  String msg;

    public TokenException(String token,String msg){
       super(msg);
       this.msg=msg;
       this.token=token;
   }
}
