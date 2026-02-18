package com.newyear.blessing;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.newyear.blessing.mapper")
public class NewYearBlessingApplication {

    public static void main(String[] args) {
        SpringApplication.run(NewYearBlessingApplication.class, args);
    }
}
