package com.cms.config;

import com.cms.model.User;
import com.cms.service.UserService;
import com.cms.utility.JwtUtility;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Configuration
@AllArgsConstructor
@Component
public class JwtFilter extends OncePerRequestFilter {
    private final JwtUtility jwtUtility;
    private final UserService userService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
       /// intercept the token , validate it or else throw an exception
        final String authorizationHeader=request.getHeader("Authorization");
        String username=null;
        String jwt=null;

        try {
            if(authorizationHeader!=null&& authorizationHeader.startsWith("Bearer ")){
                jwt=authorizationHeader.substring(7);//--It will extract the Token
                username=jwtUtility.extractUsername(jwt);//--It will extract the Username
            }

            //Now Validate Check whether the user is not logged in
            if(username!=null && SecurityContextHolder.getContext().getAuthentication() == null){
                User user=(User) userService.loadUserByUsername(username);

                if(jwtUtility.validateToken(jwt,user.getUsername())){
                    UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
                            new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                    usernamePasswordAuthenticationToken
                            .setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
                }
            }

            filterChain.doFilter(request,response);


        }
        catch (Exception e){
            throw new RuntimeException("Token Not Found....");
        }
    }
}
