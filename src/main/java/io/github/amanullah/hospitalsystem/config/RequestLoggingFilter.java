package io.github.amanullah.hospitalsystem.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class RequestLoggingFilter implements Filter {

    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Wrap request and response to cache content
        ContentCachingRequestWrapper requestWrapper = new ContentCachingRequestWrapper(req);
        ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(res);

        logger.info("➡️ Received {} request for {}", req.getMethod(), req.getRequestURI());

        chain.doFilter(requestWrapper, responseWrapper);

        // Log request body
        String requestBody = getRequestBody(requestWrapper);
        if (!requestBody.isEmpty()) {
            logger.info("📦 Request Body: {}", requestBody);
        }

        // Log response body
        String responseBody = getResponseBody(responseWrapper);
        if (!responseBody.isEmpty()) {
            logger.info("📤 Response Body: {}", responseBody);
        }

        // Copy response content back (important!)
        responseWrapper.copyBodyToResponse();

        logger.info("✅ Completed {} request for {} with status {}",
                req.getMethod(), req.getRequestURI(), res.getStatus());
    }

    private String getRequestBody(ContentCachingRequestWrapper request) {
        byte[] buf = request.getContentAsByteArray();
        if (buf.length > 0) {
            return new String(buf, 0, buf.length, StandardCharsets.UTF_8);
        }
        return "";
    }

    private String getResponseBody(ContentCachingResponseWrapper response) {
        byte[] buf = response.getContentAsByteArray();
        if (buf.length > 0) {
            return new String(buf, 0, buf.length, StandardCharsets.UTF_8);
        }
        return "";
    }
}
