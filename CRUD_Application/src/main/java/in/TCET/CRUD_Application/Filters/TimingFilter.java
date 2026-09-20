package in.TCET.CRUD_Application.Filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(3)
public class TimingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest httpServletRequest =
                            (HttpServletRequest) request;
        HttpServletResponse httpServletResponse =
                            (HttpServletResponse) response;

        long startTime = System.currentTimeMillis();
        try {
            chain.doFilter(request, response);
        } finally {
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            System.out.println("\n ------------------ Response -------------- ");
            System.out.println("Request ID : " + httpServletRequest.getAttribute("requestId"));
            System.out.println("Duration : " + executionTime + " ms");
        }
    }
}
