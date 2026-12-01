package com.lab.lostfound.filter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * 登录检查过滤器：拦截 /*，除白名单（/login、/logout）外，
 * Session 中无 loginUser 时重定向到登录页。
 * 在 web.xml 中声明在 EncodingFilter 之后，先统一编码再做鉴权。
 */
public class LoginFilter implements Filter {

    private static final List<String> WHITELIST = Arrays.asList("/login", "/logout", "/health");

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        String path = req.getServletPath();
        Object loginUser = req.getSession().getAttribute("loginUser");

        if (loginUser != null || WHITELIST.contains(path)) {
            chain.doFilter(request, response);
        } else {
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}
