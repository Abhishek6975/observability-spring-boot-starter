package com.koyta.observability.config;

import com.koyta.observability.filter.CorrelationIdFilter;
import com.koyta.observability.interceptor.CorrelationFeignInterceptor;
import feign.RequestInterceptor;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ObservabilityAutoConfiguration {

    @Bean
    public FilterRegistrationBean<CorrelationIdFilter> correlationIdFilter() {

        FilterRegistrationBean<CorrelationIdFilter> registration = new FilterRegistrationBean<>();

        registration.setFilter(new CorrelationIdFilter());
        registration.addUrlPatterns("/*");
        registration.setOrder(1);

        return registration;
    }

    @Bean
    public RequestInterceptor correlationFeignInterceptor() {

        return new CorrelationFeignInterceptor();
    }
}