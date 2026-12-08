package spartan.in.FilterDemo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Order(1)
@Component
public class AuthenticationFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        System.out.println("this authentication is filter");

        HttpServletRequest httpRequest=
                (HttpServletRequest) servletRequest;


        HttpServletResponse httpResponse=
                (HttpServletResponse) servletResponse;

      String token = httpRequest.getHeader("token");

      if(token==null||!token.equals("12345")){
          httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

          return;
      }




        System.out.println(httpRequest.getMethod()+ "  "  +httpRequest.getRequestURI()+ "  "  +httpRequest.getAuthType());



        filterChain.doFilter(servletRequest,servletResponse);

        System.out.println(httpResponse.getStatus());
    }
}
