package com.example.jwt;

import com.example.jwt.Config.EnvLoader;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JwtApplication {

    public static void main(String[] args) {
        new EnvLoader();
        SpringApplication.run(JwtApplication.class, args);
    }

}
