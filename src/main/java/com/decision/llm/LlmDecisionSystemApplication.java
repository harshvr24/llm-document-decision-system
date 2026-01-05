package com.decision.llm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class LlmDecisionSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(LlmDecisionSystemApplication.class, args);
    }
}
