package com.weirdfish.mylogistics.config;

import com.weirdfish.mylogistics.interceptor.LoginCheckInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginCheckInterceptor()).excludePathPatterns(
                "/dispatcher/login",
                "/driver/login",
                "/dispatcher/register",
                "/driver/register",
                "/error"
        );
    }
}
