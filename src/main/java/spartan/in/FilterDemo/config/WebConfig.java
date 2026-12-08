package spartan.in.FilterDemo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import spartan.in.FilterDemo.interceptor.LoggingIntereceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    public LoggingIntereceptor loggingIntereceptor;

    public WebConfig(LoggingIntereceptor intereceptor){
        this.loggingIntereceptor=intereceptor;
    }

    @Override
    public void addInterceptors (InterceptorRegistry registry){
        registry.addInterceptor(loggingIntereceptor);

    }
}
