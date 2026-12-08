package spartan.in.FilterDemo.filter;


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Order(2)
@Component
public class LoggingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        System.out.println("this is logging filter");

        HttpServletRequest httpRequest=
                (HttpServletRequest) servletRequest;


        HttpServletResponse httpResponse=
                (HttpServletResponse) servletResponse;


        System.out.println(httpRequest.getMethod()+ "  "  +httpRequest.getRequestURI()+ "  "  +httpRequest.getAuthType());

        filterChain.doFilter(servletRequest,servletResponse);

        System.out.println(httpResponse.getStatus());


    }
}
