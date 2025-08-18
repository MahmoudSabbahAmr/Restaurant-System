package com.spring.restaurentt.filters;

import com.spring.restaurentt.Configration.SecurityConfig;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;

@Component
public class AuditFilter extends OncePerRequestFilter {

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        if(checkPath(path, SecurityConfig.PUBLIC_URLS)){
            return true;
        }
        return false;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        System.out.println("RequestPath: " + request.getServletPath());

        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            System.out.println("Username: " + username);
        } else {
            System.out.println("Username: not authenticated");
        }

        filterChain.doFilter(request, response);
    }
    //swagger
    private boolean checkPath(String originalPath,String[] publicPaths){
        String[] paths = originalPath.split("/");
        String finalPath = "/" + paths[1] + "/**";
        return Arrays.asList(publicPaths).contains(finalPath);
    }

}


