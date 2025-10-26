package com.clayawky.common.config;

import com.clayawky.common.utils.ClayawkyHost;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import redis.clients.jedis.*;
import java.io.IOException;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Configuration
public class RedisConfig {
    @Autowired
    private ClayawkyHost Host;
    private JedisPoolConfig poolConfig = new JedisPoolConfig();
    @Bean
    public JedisCluster SharedJedis() throws IOException {

        String host ="192.168.1.8";
      // 基本配置
        poolConfig.setMaxTotal(1000);           // 最大连接数
        poolConfig.setMaxIdle(32);              // 最大空闲连接数
        poolConfig.setMaxWait(Duration.ofDays(100*1000));  // 最大等待时间
        poolConfig.setTestOnBorrow(true);       // 检查连接可用性, 确保获取的redis实例可用
        Set<HostAndPort> shards = new HashSet<>();
        shards.add(new HostAndPort(host, 7000));
        shards.add(new HostAndPort(host, 7001));
        shards.add(new HostAndPort(host, 7002));
        shards.add(new HostAndPort(host, 7003));
        shards.add(new HostAndPort(host, 7004));
        shards.add(new HostAndPort(host, 7005));
        JedisCluster shard = new JedisCluster(shards);
        shard.set("shards", "测试redis分片机制!!!!");
        System.out.println(shard.get("shards"));
           return  shard;
    }
//
//    @Bean
//    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
//    public JedisCluster jedisCluster() throws IOException {
//        String host ="clayawky.com";
//        Set<HostAndPort> nodeSet=new HashSet();
//        nodeSet.add(new HostAndPort(host,7000));
//        nodeSet.add(new HostAndPort(host,7001));
//        nodeSet.add(new HostAndPort(host,7002));
//        nodeSet.add(new HostAndPort(host,7003));
//        nodeSet.add(new HostAndPort(host,7004));
//        nodeSet.add(new HostAndPort(host,7005));
//        nodeSet.add(new HostAndPort(host,7006));
//        nodeSet.add(new HostAndPort(host,7007));
//        nodeSet.add(new HostAndPort(host,7008));
//        JedisCluster cluster = new JedisCluster(nodeSet);
//        cluster.set("redisCluster","集群测试");
//        System.out.println(cluster.get("redisCluster"));
//        return  cluster;
//    }s
//
//
//    @Bean
//    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
//
//    public Jedis jedis() throws IOException {
//        String host ="clayawky.com";
//        return new Jedis(host,7878);
//    }
//
//
//   //    } @Bean
//    public Jedis sentinelPool() throws IOException {
//        String host ="clayawky.com:8999";
//        Set<String> sentinels = new HashSet<String>();
//        sentinels.add(host);
//
//        JedisSentinelPool pool = new JedisSentinelPool("mymaster", sentinels);
//       Jedis redis =pool.getResource();
//       redis.set("redisSentinel","redis哨兵机制检测");
//        System.out.println(redis.get("redisSentinel"));
//        return redis;
//    }
}


