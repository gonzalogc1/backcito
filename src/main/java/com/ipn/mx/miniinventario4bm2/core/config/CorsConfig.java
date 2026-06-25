package com.ipn.mx.miniinventario4bm2.core.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Value("${allowed.origins:*}")
    private String[] allowedOrigins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        var mapping = registry.addMapping("/**")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "HEAD", "PATCH")
                .allowedHeaders("*");
        
        if (allowedOrigins.length > 0 && !allowedOrigins[0].equals("*")) {
            mapping.allowedOrigins(allowedOrigins).allowCredentials(true);
        } else {
            mapping.allowedOrigins("*");
        }
    }
}
