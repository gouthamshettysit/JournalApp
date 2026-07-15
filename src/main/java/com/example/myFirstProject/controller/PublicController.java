package com.example.myFirstProject.controller;

import com.example.myFirstProject.cache.AppCache;
import com.example.myFirstProject.entity.User;
import com.example.myFirstProject.service.UserDetailService;
import com.example.myFirstProject.service.UserEntryService;
import com.example.myFirstProject.util.JWTUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pub")
@Slf4j
public class PublicController {
    @Autowired
    private UserEntryService userService;
    @Autowired
    private AppCache appCache;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    UserDetailService userDetailService;
    @Autowired
    JWTUtil jwtUtil;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user) {
        try {
            userService.save(user);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Error occured for {}",user.getUsername(),e);
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
            UserDetails userDetails = userDetailService.loadUserByUsername(user.getUsername());
            String jwt = jwtUtil.generateToken(userDetails);
            return new ResponseEntity<>(jwt, HttpStatus.OK);

        } catch (AuthenticationException e) {
            throw new RuntimeException(e);
        }
    }

}