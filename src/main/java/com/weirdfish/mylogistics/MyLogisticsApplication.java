package com.weirdfish.mylogistics;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.weirdfish.mylogistics.mapper")
public class MyLogisticsApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyLogisticsApplication.class, args);
    }

}
