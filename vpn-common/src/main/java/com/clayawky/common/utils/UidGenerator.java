package com.clayawky.common.utils;
import com.baomidou.mybatisplus.core.toolkit.Sequence;


public class UidGenerator {
    private final Sequence sequence;
    public UidGenerator(long workerId, long datacenterId) {
        this.sequence = new Sequence(workerId, datacenterId);
    }
   public Long nexId(){
        return  this.sequence.nextId();
   }
}
