package in.TCET.CRUD_Application.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

public class DeleteRecordInterceptor implements HandlerInterceptor {

    private String role ;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        System.out.println("Inside preHandle : DeleteRecordInterceptor");
        role = (String) request.getAttribute("X-ROLE") ;
        if (role == null || role.isBlank()) {
            response.setStatus(
                    HttpServletResponse.SC_FORBIDDEN
            );
            response.getWriter()
                    .write(
                            "Permission Required...!!!"
                    );
            return false ;
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request,
                           HttpServletResponse response,
                           Object handler,
                           @Nullable ModelAndView modelAndView) throws Exception {
        System.out.println("Inside postHandle : DeleteRecordInterceptor");
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                @Nullable Exception ex) throws Exception {
        System.out.println("Inside afterCompletion : DeleteRecordInterceptor");
    }
}
