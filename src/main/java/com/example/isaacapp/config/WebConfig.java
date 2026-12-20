package com.example.isaacapp.config;

import com.example.isaacapp.interceptor.LogInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import lombok.extern.log4j.Log4j2;

@Configuration
@Log4j2
@ReadingConverter
public class WebConfig implements WebMvcConfigurer {
    
private final LogInterceptor logInterceptor;

    WebConfig(LogInterceptor logInterceptor) {
        this.logInterceptor = logInterceptor;
    }

@Override
    public void addCorsMappings(CorsRegistry registry){

        log.info("webconfig - CORS 설정이 등록되었습니다");

        registry.addMapping("/**")
                .allowedOrigins("http://localhost:3000", "http://localhost:5173")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
   
    @Override
    public void addInterceptors(InterceptorRegistry registry){
        log.info("webconfig- Loginterceptor가 등록되었습니다");

        registry.addInterceptor(logInterceptor)
                .order(1)
                .addPathPatterns("/**")
                .excludePathPatterns("/css/**", "/*.ico", "/error");
    }

}
