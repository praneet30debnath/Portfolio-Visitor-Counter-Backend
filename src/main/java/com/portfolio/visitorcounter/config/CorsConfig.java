package com.portfolio.visitorcounter.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;
import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration corsConfiguration = new CorsConfiguration();

        // Allow your Netlify domain and localhost for development
        // UPDATE THIS WITH YOUR ACTUAL NETLIFY DOMAIN
        corsConfiguration.setAllowedOrigins(Arrays.asList(
            "https://harmonious-hotteok-fb5116.netlify.app/",  // Replace with your actual Netlify URL
            "http://localhost:3000",  // For local development
            "http://localhost:3001"   // Alternative local port
        ));

        // Allow common HTTP methods
        corsConfiguration.setAllowedMethods(Arrays.asList(
            "GET",
            "POST",
            "PUT",
            "DELETE",
            "OPTIONS"
        ));

        // Allow headers
        corsConfiguration.setAllowedHeaders(Arrays.asList(
            "Authorization",
            "Content-Type",
            "Accept",
            "X-Requested-With",
            "Origin"
        ));

        // Allow credentials
        corsConfiguration.setAllowCredentials(true);

        // Max age for preflight requests
        corsConfiguration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", corsConfiguration);

        return new CorsFilter(source);
    }
}
