package com.example.myFirstProject.service;

import com.example.myFirstProject.entity.User;
import com.example.myFirstProject.repository.UserEntryRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.stubbing.Answer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@Disabled
public class UserDetailServiceTests {

    @InjectMocks
    UserDetailService userDetailService;

    @Mock
    UserEntryRepo userEntryRepo;

    @BeforeEach
    void setup(){
        MockitoAnnotations.openMocks(this);
    }

@Disabled
    @Test
    void loadUserName(){
        when(userEntryRepo.findByUsername("Ram")).thenReturn(User.builder().username("Ram").password("esfefseeee").roles(Arrays.asList("USER","Admin")).build());
        UserDetails userDetails = userDetailService.loadUserByUsername("Ram");
        Assertions.assertNotNull(userDetails);
        System.out.println(userDetails.getUsername());
        System.out.println(userDetails.getPassword());
        System.out.println(userDetails.getAuthorities());
    }
}
