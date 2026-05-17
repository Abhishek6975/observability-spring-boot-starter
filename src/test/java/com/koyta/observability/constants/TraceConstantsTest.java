package com.koyta.observability.constants;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TraceConstantsTest {

    @Test
    void shouldValidateConstants() {

        assertEquals("X-Correlation-Id", TraceConstants.CORRELATION_ID_HEADER);

        assertEquals("correlation_id", TraceConstants.MDC_CORRELATION_ID);
    }
}