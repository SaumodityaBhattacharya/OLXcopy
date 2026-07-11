package com.example.NewWorld;

import com.example.NewWorld.redis.RedisTestService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class NewWorldApplication {

	public static void main(String[] args){
    SpringApplication.run(NewWorldApplication.class, args);
	}
    @Bean
    CommandLineRunner runner(RedisTestService redisTestService){
        return args -> {
            redisTestService.testRedis();
        };
    }
}
