package com.lab.lostfound.filter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import java.io.IOException;

/**
 * 统一编码过滤器：拦截 /*，在进入 Servlet 前把请求与响应编码设为 UTF-8。
 * 在 web.xml 中显式配置，filter-mapping 声明在最前。
 */
public class EncodingFilter implements Filter {

    private String encoding = "UTF-8";

    @Override
    public void init(FilterConfig filterConfig) {
        String initEncoding = filterConfig.getInitParameter("encoding");
        if (initEncoding != null && !initEncoding.trim().isEmpty()) {
            this.encoding = initEncoding.trim();
        }
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        request.setCharacterEncoding(encoding);
        response.setCharacterEncoding(encoding);
        response.setContentType("text/html;charset=" + encoding);
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
