package com.universidad.tarea2.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class RequestLoggingInterceptor implements HandlerInterceptor {

    private static final Logger LOGGER = LoggerFactory.getLogger(RequestLoggingInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute("startTime", System.currentTimeMillis());
        LOGGER.info("preHandle -> {} {}", request.getMethod(), request.getRequestURI());
        return true;
    }

    @Override
    public void postHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            ModelAndView modelAndView
    ) {
        LOGGER.info("postHandle -> status={} path={}", response.getStatus(), request.getRequestURI());
    }

    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex
    ) {
        Object startTimeObj = request.getAttribute("startTime");
        long startTime = startTimeObj instanceof Long ? (Long) startTimeObj : System.currentTimeMillis();
        long elapsed = System.currentTimeMillis() - startTime;
        LOGGER.info("afterCompletion -> {} {} en {} ms", request.getMethod(), request.getRequestURI(), elapsed);
        if (ex != null) {
            LOGGER.error("Excepcion capturada por interceptor: {}", ex.getMessage());
        }
    }
}
