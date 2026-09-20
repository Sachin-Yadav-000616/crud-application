package in.TCET.CRUD_Application.Filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(2)
public class AuthenticationFilter implements Filter {

    private static final String AUTH_HEADER = "Authorization";
    private static final String VALID_TOKEN = "my-secret-token";

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest httpServletRequest =
                            (HttpServletRequest) request ;
        HttpServletResponse httpServletResponse =
                            (HttpServletResponse) response ;

        String authorization = httpServletRequest.getHeader(AUTH_HEADER);
        if (authorization == null || authorization.isBlank()) {
            httpServletResponse.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED
            );
            httpServletResponse.getWriter()
                    .write(
                            "Authentication required"
                    );
            return;
        }

        // Expected format:
        // Authorization: Bearer my-secret-token

        if (!authorization.startsWith("Bearer ")) {
            httpServletResponse.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED
            );
            httpServletResponse.getWriter()
                    .write(
                            "Invalid Authorization format"
                    );
            return;
        }

        String token = authorization.substring(7);

        if (!VALID_TOKEN.equals(token)) {
            httpServletResponse.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED
            );
            httpServletResponse.getWriter()
                    .write(
                            "Invalid token"
                    );
            return;
        }

        // Authentication successful
        chain.doFilter(request, response);
    }
}
