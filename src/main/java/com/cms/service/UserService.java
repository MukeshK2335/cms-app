package com.cms.service;

import com.cms.exception.ResourceNotFoundException;
import com.cms.model.Officer;
import com.cms.model.User;
import com.cms.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
@AllArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    public User getById(int Id) {
        return userRepository.findById(Id).orElseThrow(()->new ResourceNotFoundException("Invalid User"));
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user=userRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("Invalid Credentials"));

        return user;

    }

    public User save(User user) {
        return userRepository.save(user);
    }
}