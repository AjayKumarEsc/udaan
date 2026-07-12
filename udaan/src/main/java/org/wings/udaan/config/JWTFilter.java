package org.wings.udaan.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.filter.OncePerRequestFilter;
import org.wings.udaan.util.JWtUtil;

import java.io.IOException;

@Configuration
public class JWTFilter extends OncePerRequestFilter {


    private final JWtUtil jWtUtil;
    private final  CustomUserDetailsService customUserDetailsService;

    public JWTFilter(JWtUtil jWtUtil, CustomUserDetailsService customUserDetailsService) {
        this.jWtUtil = jWtUtil;
        this.customUserDetailsService = customUserDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");

        String token = null;
        String userName = null;

        try{
            if(authHeader!=null){
                if(authHeader.startsWith("Bearer ")){
                    token = authHeader.substring(7);
                }
                userName = jWtUtil.getUsername(token);

                if(userName!=null && SecurityContextHolder.getContext().getAuthentication()==null){
                    //suer Details
                    UserDetails userDetails = customUserDetailsService.loadUserByUsername(userName);

                    if(userDetails!=null && jWtUtil.validateToken(token,userDetails)){
                        UsernamePasswordAuthenticationToken authtoken = new UsernamePasswordAuthenticationToken(userDetails.getUsername(),null,userDetails.getAuthorities());
                        authtoken.setDetails(request);
                        SecurityContextHolder.getContext().setAuthentication(authtoken);
                    }

                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        filterChain.doFilter(request,response);
    }
}
