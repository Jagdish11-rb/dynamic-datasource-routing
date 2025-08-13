package com.test.dynamic_datasoure_manager;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class BankCodeFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String bankCode = request.getHeader("bankCode");
        if (bankCode != null) {
            BankContext.setBankCode(bankCode);
        }

        try {
            filterChain.doFilter(request, response);
        } finally {
            BankContext.clear();
        }
    }
}
