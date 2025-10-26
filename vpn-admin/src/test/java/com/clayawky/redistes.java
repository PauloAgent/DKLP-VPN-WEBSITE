package com.clayawky;

import org.junit.Test;
import org.springframework.data.redis.connection.jedis.JedisSentinelConnection;
import redis.clients.jedis.*;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class redistes {
    @Test
    public void SharedJedis() throws IOException {
        String host ="clayawky.com";
        List<HostAndPort> shards = new ArrayList<>();
        shards.add(new HostAndPort(host, 6479));
        shards.add(new HostAndPort(host, 6380));
        shards.add(new HostAndPort(host, 6381));
        JedisSharding shard = new JedisSharding(shards);
        shard.set("shards1", "nani");
        System.out.println(shard.get("shards1"));
    }

     @Test
    public void sentinelPool() throws IOException {
         JedisPoolConfig config = new JedisPoolConfig();
         config.setMaxIdle(5);
         config.setMaxTotal(500);
         config.setMaxWait(Duration.ofDays(1000 * 100));
        String host ="clayawky.com:26379";
        Set<String> sentinels = new HashSet<String>();
        sentinels.add(host);
        JedisSentinelPool pool = new JedisSentinelPool("mymaster", sentinels,config);
       Jedis redis =pool.getResource();
       redis.set("redisSentinel","redis哨兵机制检测");
        System.out.println(redis.get("redisSentinel"));

    }

    @Test
    public void jedisCluster() throws IOException {
        String host ="121.228.74.115";
        Set<HostAndPort> nodeSet=new HashSet();
        nodeSet.add(new HostAndPort(host,7000));
        nodeSet.add(new HostAndPort(host,7001));
        nodeSet.add(new HostAndPort(host,7002));
        nodeSet.add(new HostAndPort(host,7003));
        nodeSet.add(new HostAndPort(host,7004));
        nodeSet.add(new HostAndPort(host,7005));
        nodeSet.add(new HostAndPort(host,7006));
        nodeSet.add(new HostAndPort(host,7007));
        nodeSet.add(new HostAndPort(host,7008));
        JedisCluster cluster = new JedisCluster(nodeSet);
        cluster.set("redisCluster","集群测试");
        System.out.println(cluster.get("redisCluster"));
//        return  cluster;
    }
}
