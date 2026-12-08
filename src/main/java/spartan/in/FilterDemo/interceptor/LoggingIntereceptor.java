package spartan.in.FilterDemo.interceptor;

import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;


@Component
public class LoggingIntereceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws java.lang.Exception {


        System.out.println("prehandler called");

        return true;
    }




    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,  ModelAndView modelAndView) throws java.lang.Exception {


         System.out.println("posthandler called");



    }


    @Override
   public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,  Exception ex) throws java.lang.Exception {

        System.out.println("after completion called");
    }


}
