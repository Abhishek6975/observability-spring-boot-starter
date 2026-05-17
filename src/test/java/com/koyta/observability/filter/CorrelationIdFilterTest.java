package com.koyta.observability.filter;

import com.koyta.observability.constants.TraceConstants;
import jakarta.servlet.FilterChain;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CorrelationIdFilterTest {

    private final CorrelationIdFilter filter = new CorrelationIdFilter();

    @AfterEach
    void cleanup() {
        MDC.clear();
    }

    @Test
    void shouldGenerateCorrelationIdWhenHeaderMissing()
            throws Exception {

        MockHttpServletRequest request =
                new MockHttpServletRequest();

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        filter.doFilterInternal(
                request,
                response,
                chain
        );

        String correlationId =
                response.getHeader(
                        TraceConstants
                                .CORRELATION_ID_HEADER
                );

        assertNotNull(correlationId);

        verify(chain, times(1))
                .doFilter(request, response);
    }

    @Test
    void shouldReuseExistingCorrelationId()
            throws Exception {

        MockHttpServletRequest request =
                new MockHttpServletRequest();

        request.addHeader(
                TraceConstants.CORRELATION_ID_HEADER,
                "existing-id"
        );

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        filter.doFilterInternal(
                request,
                response,
                chain
        );

        assertEquals(
                "existing-id",

                response.getHeader(
                        TraceConstants
                                .CORRELATION_ID_HEADER
                )
        );
    }

    @Test
    void shouldClearMdcAfterExecution()
            throws Exception {

        MockHttpServletRequest request =
                new MockHttpServletRequest();

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        filter.doFilterInternal(
                request,
                response,
                chain
        );

        assertNull(
                MDC.get(
                        TraceConstants
                                .MDC_CORRELATION_ID
                )
        );
    }

    @Test
    void shouldClearMdcEvenWhenExceptionOccurs()
            throws Exception {

        MockHttpServletRequest request =
                new MockHttpServletRequest();

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        doThrow(new IOException("failure"))
                .when(chain)
                .doFilter(request, response);

        assertThrows(
                IOException.class,

                () -> filter.doFilterInternal(
                        request,
                        response,
                        chain
                )
        );

        assertNull(
                MDC.get(
                        TraceConstants
                                .MDC_CORRELATION_ID
                )
        );
    }

    @Test
    void shouldGenerateNewIdWhenHeaderBlank()
            throws Exception {

        MockHttpServletRequest request =
                new MockHttpServletRequest();

        request.addHeader(
                TraceConstants.CORRELATION_ID_HEADER,
                " "
        );

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        FilterChain chain = mock(FilterChain.class);

        filter.doFilterInternal(
                request,
                response,
                chain
        );

        String correlationId =
                response.getHeader(
                        TraceConstants
                                .CORRELATION_ID_HEADER
                );

        assertNotNull(correlationId);

        assertNotEquals(" ", correlationId);
    }
}