package lab.core.controller;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/** Every page and controller except login needs a logged-in user, even when the URL is typed directly. */
@WebFilter(urlPatterns = {"/*"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        String p = r.getServletPath();
        boolean open = p.equals("/login.jsp") || p.equals("/MainController") || p.equals("/LoginController")
                || p.startsWith("/css/") || p.equals("/");
        if (!open && r.getSession().getAttribute("LOGIN_USER") == null) {
            ((HttpServletResponse) resp).sendRedirect(r.getContextPath() + "/login.jsp");
            return;
        }
        chain.doFilter(req, resp);
    }

    @Override
    public void init(FilterConfig fc) {
    }

    @Override
    public void destroy() {
    }
}
