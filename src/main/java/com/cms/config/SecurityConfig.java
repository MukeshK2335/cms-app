package com.cms.config;

import com.cms.service.UserService;
import io.jsonwebtoken.Jwt;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
public class SecurityConfig {
    private final UserService userService;
    private final JwtFilter jwt;
//    @Bean
//    public UserDetailsService users() {
//        UserDetails user1 = User.builder()
//                .username("head_kumar")
//                .password("{noop}pass1234")
//                .roles("STATION_HEAD")
//                .build();
//        UserDetails user2 = User.builder()
//                .username("officer_raj")
//                .password("{noop}pass2345")
//                .roles("OFFICER")
//                .build();
//        return new InMemoryUserDetailsManager(user1, user2);
//    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)//--Spring need this for  POST,PUT & DELETE

                .authorizeHttpRequests(authorize -> authorize
                                .requestMatchers(HttpMethod.POST,"/api/officer/add").permitAll()
                                .requestMatchers(HttpMethod.GET,"/api/auth/login").authenticated()
                                .requestMatchers(HttpMethod.GET, "/api/station/by-incident/{incidentId}").permitAll()
                                .requestMatchers(HttpMethod.GET, "/api/incident/suspect/by-incident/{incidentId}").authenticated()
                                .requestMatchers(HttpMethod.GET, "/api/incident/all/v2").hasRole("OFFICER")
                                .requestMatchers(HttpMethod.GET, "/api/incident/get-one/{id}").hasAnyRole("OFFICER", "STATION_HEAD")
                                .requestMatchers(HttpMethod.POST, "/api/incident/add/v2/{officerId}").hasRole("OFFICER")
                                .requestMatchers(HttpMethod.GET, "/api/incident/get/officer/{officerId}").hasRole("STATION_HEAD")
                                .requestMatchers(HttpMethod.GET,"/api/officer/by-incident/stat").permitAll()
                                .requestMatchers(HttpMethod.GET,"/api/incident/getBy-status/stat").permitAll()
                                .requestMatchers(HttpMethod.POST,"/api/officer/id/upload").hasAuthority("OFFICER")
                        .anyRequest().authenticated()

                        //.anyRequest().permitAll() -- It will allow all api no auth is needed
                        //.anyRequest().authenticated()-- Even Though im used authenticated it will throw 403 Forbidden error
                        //to solve we should tell the spring that we are using basic auth
                );
        http.addFilterBefore(jwt, UsernamePasswordAuthenticationFilter.class);
        http.httpBasic(Customizer.withDefaults());//--this will tell the spring that we are using basic auth


        return http.build();
    }

    @Bean
    public DaoAuthenticationProvider getAuthenticateProvider(){
        DaoAuthenticationProvider dao=new DaoAuthenticationProvider(userService);
        dao.setPasswordEncoder(passwordEncoder());
        return dao;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
