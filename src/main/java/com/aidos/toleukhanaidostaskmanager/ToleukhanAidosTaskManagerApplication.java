package com.aidos.toleukhanaidostaskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class ToleukhanAidosTaskManagerApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                ToleukhanAidosTaskManagerApplication.class,
                args
        );
    }
}