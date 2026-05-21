package org.example.java_web_service_session07_bai2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.EnableLoadTimeWeaving;

@SpringBootApplication
@EnableAspectJAutoProxy
public class JavaWebServiceSession07Bai2Application {

    public static void main(String[] args) {
        SpringApplication.run(JavaWebServiceSession07Bai2Application.class, args);
    }

//    @Bean
//    public CommandLineRunner runner(){
//        return args -> {
//
//        }
//    }

}
