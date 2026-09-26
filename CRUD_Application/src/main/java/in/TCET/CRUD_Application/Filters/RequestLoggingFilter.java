package in.TCET.CRUD_Application.Filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
@Order(1)
public class RequestLoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest httpServletRequest =
                            (HttpServletRequest) request;
        HttpServletResponse httpServletResponse =
                            (HttpServletResponse) response;

        String requestId = UUID.randomUUID().toString();
        httpServletRequest.setAttribute("requestId" , requestId);

        // Log incoming request
        System.out.println("========== INCOMING REQUEST ==========");
        System.out.println("Request ID : " + requestId);
        System.out.println("Method :- " + httpServletRequest.getMethod());
        System.out.println("URI :- " + httpServletRequest.getRequestURI());
        System.out.println("URL :- " + httpServletRequest.getRequestURL());
        System.out.println("Remote IP :- " + httpServletRequest.getRemoteAddr());
        System.out.println("User-Agent : " + httpServletRequest.getHeader("User-Agent"));

        try {
            chain.doFilter(request, response);
        } finally {
            //Log response
            System.out.println("Status : " + httpServletResponse.getStatus());
            System.out.println("========== REQUEST COMPLETED ==========");
        }
    }
}
