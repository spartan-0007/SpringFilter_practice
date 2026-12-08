package spartan.in.FilterDemo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class ResponseHeaderFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("this Response Header is filter");

        HttpServletRequest httpRequest=
                (HttpServletRequest) servletRequest;


        HttpServletResponse httpResponse=
                (HttpServletResponse) servletResponse;

        //Cache

    }
}
