package com.example.StudentsManagement.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyConfig {

    @Bean
    public  ModelMapper getMapper(){
        return new ModelMapper();
    }
}
