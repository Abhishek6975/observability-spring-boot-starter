package com.koyta.observability.util;

import com.koyta.observability.constants.TraceConstants;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;

import static org.junit.jupiter.api.Assertions.*;

class TraceUtilsTest {

    @AfterEach
    void cleanup() {
        MDC.clear();
    }

    @Test
    void shouldReturnCorrelationId() {

        MDC.put(
                TraceConstants.MDC_CORRELATION_ID,
                "trace-123"
        );

        assertEquals(
                "trace-123",

                TraceUtils.getCorrelationId()
        );
    }

    @Test
    void shouldReturnNullWhenCorrelationIdMissing() {

        assertNull(
                TraceUtils.getCorrelationId()
        );
    }
}