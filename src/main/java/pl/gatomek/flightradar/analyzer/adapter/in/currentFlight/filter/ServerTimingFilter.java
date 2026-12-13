package pl.gatomek.flightradar.analyzer.adapter.in.currentFlight.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;

@Component
public class ServerTimingFilter extends OncePerRequestFilter {
    private static final String SERVER_TIMING = "Server-Timing";

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(response);
        long startTime = System.nanoTime();

        try {
            filterChain.doFilter(request, responseWrapper);
        } finally {
            if (!response.isCommitted()) {
                long endTime = System.nanoTime();
                long executeTime = (endTime - startTime) / 1_000_000L;
                String serverTiming = "app;dur=" + executeTime + ";desc=\"Request handling\"";
                response.setHeader(SERVER_TIMING, serverTiming);
            }
            responseWrapper.copyBodyToResponse();
        }
    }
}
