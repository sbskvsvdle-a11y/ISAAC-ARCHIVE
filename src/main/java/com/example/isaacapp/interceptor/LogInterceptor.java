package com.example.isaacapp.interceptor;

import com.example.isaacapp.IsaacappApplication;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;

@Log4j2
@Component
public class LogInterceptor implements HandlerInterceptor {

    private final IsaacappApplication isaacappApplication;
    private static final String START_TIME = "startTime";

    LogInterceptor(IsaacappApplication isaacappApplication) {
        this.isaacappApplication = isaacappApplication;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler){
        long startTime = System.currentTimeMillis();
        request.setAttribute(START_TIME, startTime);

        log.info("[REQUEST] {} {} (IP: {})",
                request.getMethod(),
                request.getRequestURI(),
                request.getRemoteAddr());
        return true;
    };

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex){
        Long startTime = (Long) request.getAttribute(START_TIME);
        long duration = (startTime != null) ? (System.currentTimeMillis() - startTime) : 0L;

        if (ex != null){
            log.error("[RESPONSE-ERROR] {} {} - Status: {} ({}ms), exception: {}",
                    request.getMethod(),
                    request.getRequestURI(),
                    response.getStatus(),
                    duration,
                    ex.getMessage());

        }else{
            log.info("[RESPONSE] {} {} - status: {} ({}ms)",
                    request.getMethod(),
                    request.getRequestURI(),
                    response.getStatus(),
                    duration);
        }
    }

}
