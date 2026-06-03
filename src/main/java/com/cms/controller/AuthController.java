package com.cms.controller;

import com.cms.dto.LoginResDto;
import com.cms.dto.TokenReqDto;
import com.cms.model.User;
import com.cms.service.UserService;
import com.cms.utility.JwtUtility;
import lombok.AllArgsConstructor;
import lombok.extern.java.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {
    private final UserService userService;
    private final JwtUtility jwtUtility;
    private final Logger logger= LoggerFactory.getLogger(AuthController.class);

    @GetMapping("/login")
    public TokenReqDto login(Principal principal){
        String username= principal.getName();
        String token=jwtUtility.generateToken(username);
        return new TokenReqDto(
                username,
                token
        );

    }

    @GetMapping("/get-details")
    public LoginResDto getDetail(Principal principal){
        String username= principal.getName();
        User user=(User) userService.loadUserByUsername(username);
        return new LoginResDto(
                user.getId(),
                user.getUsername(),
                user.getRole().toString()
        );

    }
}
