package com.koyta.observability.util;

import com.koyta.observability.constants.TraceConstants;
import org.slf4j.MDC;

public final class TraceUtils {

    private TraceUtils() {
    }

    public static String getCorrelationId() {

        return MDC.get(
                TraceConstants.MDC_CORRELATION_ID
        );
    }
}