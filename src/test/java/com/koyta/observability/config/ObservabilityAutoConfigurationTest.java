package com.koyta.observability.config;

import com.koyta.observability.filter.CorrelationIdFilter;
import feign.RequestInterceptor;
import org.junit.jupiter.api.Test;
import org.springframework.boot.web.servlet.FilterRegistrationBean;

import static org.junit.jupiter.api.Assertions.*;

class ObservabilityAutoConfigurationTest {

    private final ObservabilityAutoConfiguration config =
            new ObservabilityAutoConfiguration();

    @Test
    void shouldCreateCorrelationFilterBean() {

        FilterRegistrationBean<CorrelationIdFilter> bean = config.correlationIdFilter();

        assertNotNull(bean);

        assertNotNull(bean.getFilter());

        assertEquals(1, bean.getOrder());
    }

    @Test
    void shouldCreateFeignInterceptorBean() {

        RequestInterceptor interceptor =
                config.correlationFeignInterceptor();

        assertNotNull(interceptor);
    }
}