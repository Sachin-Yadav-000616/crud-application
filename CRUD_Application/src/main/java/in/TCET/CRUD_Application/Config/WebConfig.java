package in.TCET.CRUD_Application.Config;

import in.TCET.CRUD_Application.Interceptor.DeleteRecordInterceptor;
import in.TCET.CRUD_Application.Interceptor.RequestInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final RequestInterceptor requestInterceptor ;
    private final DeleteRecordInterceptor deleteRecordInterceptor ;

    public WebConfig (RequestInterceptor requestInterceptor ,
                      DeleteRecordInterceptor deleteRecordInterceptor) {
        this.requestInterceptor = requestInterceptor ;
        this.deleteRecordInterceptor = deleteRecordInterceptor ;
    }

    // Interceptors Configuration
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(requestInterceptor)
                .addPathPatterns("/api/**")
                .order(1);

        registry.addInterceptor(deleteRecordInterceptor)
                .addPathPatterns("/api/student/soft-delete/*")
                .order(2) ;
    }


}
