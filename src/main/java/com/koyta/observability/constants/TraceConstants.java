package com.koyta.observability.constants;

public final class TraceConstants {

    private TraceConstants() {
    }

    public static final String CORRELATION_ID_HEADER =
            "X-Correlation-Id";

    public static final String MDC_CORRELATION_ID =
            "correlation_id";
}