package com.koyta.observability.interceptor;

import com.koyta.observability.constants.TraceConstants;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.slf4j.MDC;

public class CorrelationFeignInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {
        String correlationId = MDC.get(TraceConstants.MDC_CORRELATION_ID);

        if (correlationId != null) {
            template.header(TraceConstants.CORRELATION_ID_HEADER, correlationId);
        }
    }
}