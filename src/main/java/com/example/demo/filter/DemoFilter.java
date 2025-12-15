package com.example.demo.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
//@WebFilter(urlPatterns = "/*")//拦截所有请求
@Slf4j
public class DemoFilter implements Filter {
    //初始化方法，web服务器启动时执行，只执行一次

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
        log.info("init 初始化方法");
    }
    //拦截到请求之后执行，执行一次

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        log.info("DemoFilter执行了,拦截到了请求");
        //放行
        filterChain.doFilter(servletRequest,servletResponse);
        log.info("DemoFilter执行完毕，放行了");
    }
    //销毁方法，web服务器关闭时执行，只执行一次

    @Override
    public void destroy() {
       log.info("destroy 销毁方法");
    }
}
