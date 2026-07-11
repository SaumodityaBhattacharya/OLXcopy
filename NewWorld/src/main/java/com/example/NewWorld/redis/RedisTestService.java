package com.example.NewWorld.redis;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
@Service
public class RedisTestService {
        private final StringRedisTemplate redisTemplate;

        public RedisTestService(StringRedisTemplate redisTemplate) {
            this.redisTemplate = redisTemplate;
        }

        public void testRedis() {

            redisTemplate.opsForValue().set("hello", "world");

            String value = redisTemplate.opsForValue().get("hello");

            System.out.println(value);
        }

}
