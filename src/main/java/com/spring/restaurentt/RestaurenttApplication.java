package com.spring.restaurentt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
//@EnableConfigurationProperties
//ConfigurationPropertiesScan@
public class RestaurenttApplication {
    public static void main(String[] args) {
        SpringApplication.run(RestaurenttApplication.class, args);
    }

}
