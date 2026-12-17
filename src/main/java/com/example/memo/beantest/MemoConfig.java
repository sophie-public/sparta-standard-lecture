package com.example.memo.beantest;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class MemoConfig {

    public MemoConfig() {
        System.out.println("MemoConfig 생성자가 호출됐다고~");
    }
    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }
}
