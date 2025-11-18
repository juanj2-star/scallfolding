package co.edu.umanizales.soccerteam_api.logging;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private final CsvRequestLogger csvRequestLogger;

    public RequestLoggingFilter(CsvRequestLogger csvRequestLogger) {
        this.csvRequestLogger = csvRequestLogger;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        ContentCachingRequestWrapper wrapped = new ContentCachingRequestWrapper(request);
        try {
            filterChain.doFilter(wrapped, response);
        } finally {
            String method = wrapped.getMethod();
            String path = wrapped.getRequestURI();
            String query = wrapped.getQueryString();
            String contentType = wrapped.getContentType();
            String body = extractBody(wrapped);
            csvRequestLogger.log(method, path, query, contentType, body);
        }
    }

    private String extractBody(ContentCachingRequestWrapper request) {
        byte[] buf = request.getContentAsByteArray();
        if (buf == null || buf.length == 0) {
            return "";
        }
        Charset cs = StandardCharsets.UTF_8;
        String ct = request.getContentType();
        if (ct != null) {
            String[] parts = ct.split(";");
            for (String p : parts) {
                String s = p.trim().toLowerCase();
                if (s.startsWith("charset=")) {
                    try {
                        cs = Charset.forName(s.substring(8));
                    } catch (Exception ignored) {}
                }
            }
        }
        return new String(buf, cs);
    }
}
