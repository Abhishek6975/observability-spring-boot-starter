package com.koyta.observability.interceptor;

import com.koyta.observability.constants.TraceConstants;
import feign.RequestTemplate;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;

import static org.junit.jupiter.api.Assertions.*;

class CorrelationFeignInterceptorTest {

    private final CorrelationFeignInterceptor interceptor =
            new CorrelationFeignInterceptor();

    @AfterEach
    void cleanup() {
        MDC.clear();
    }

    @Test
    void shouldAddCorrelationIdHeader() {

        MDC.put(
                TraceConstants.MDC_CORRELATION_ID,
                "abc123"
        );

        RequestTemplate template =
                new RequestTemplate();

        interceptor.apply(template);

        assertTrue(
                template.headers()
                        .containsKey(
                                TraceConstants
                                        .CORRELATION_ID_HEADER
                        )
        );
    }

    @Test
    void shouldNotAddHeaderWhenCorrelationIdMissing() {

        RequestTemplate template =
                new RequestTemplate();

        interceptor.apply(template);

        assertFalse(
                template.headers()
                        .containsKey(
                                TraceConstants
                                        .CORRELATION_ID_HEADER
                        )
        );
    }
}