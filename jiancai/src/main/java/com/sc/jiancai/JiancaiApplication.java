package com.sc.jiancai;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.sc.jiancai.mapper")
public class JiancaiApplication {

    public static void main(String[] args) {
        SpringApplication.run(JiancaiApplication.class, args);
    }

}
