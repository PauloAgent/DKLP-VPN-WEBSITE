package com.clayawky;
import com.clayawky.common.utils.ClayawkyHost;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import redis.clients.jedis.Jedis;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = VpnAdminApplication.class)

class VpnAdminApplicationTests {
        @Autowired(required = false)
        public Jedis redis;
        @Autowired(required = false)
        public ClayawkyHost Host;

        @Test
        public void test02(){
                try {
                        redis.set("nani", "test success");
                        System.out.println(redis.get("nani"));
                }catch (Exception e){
                        e.printStackTrace();
                        System.out.println("发生错误，尝试断线重连");

                }
        }

}
