package com.beauty.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License; // 使用正确的实现类

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI beautyRestaurantOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("佳丽餐饮")
                        .version("1.0")
                        .description("佳丽餐饮外卖项目")
                        .contact(new Contact()
                                .name("笑呵呵")
                                .email("tigerw88@126.com")
                                .url("https://example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://springdoc.org")));
    }
}



