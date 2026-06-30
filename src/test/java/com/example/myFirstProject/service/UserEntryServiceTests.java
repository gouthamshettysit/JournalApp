package com.example.myFirstProject.service;


import com.example.myFirstProject.entity.User;
import com.example.myFirstProject.repository.UserEntryRepo;
import org.assertj.core.util.Strings;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserEntryServiceTests {

    @Autowired
    private UserEntryRepo userEntryrepository;

    @Autowired
    private UserEntryService userEntryService;

    @ParameterizedTest
    @ArgumentsSource(UserArgumentProvider.class)
    void userfindByUserName(User userName) {

        System.out.println(userName);
        assertTrue(userEntryService.save(userName));

    }

    @Disabled
    @ParameterizedTest
    @ValueSource( strings=
            {   "ram","sutta","horn"
    })

    public void findByUserName(String userName){
        assertEquals(4,2*2);
        assertTrue(!userEntryrepository.findByUsername(userName).getJournalentries().isEmpty());
        assertNotNull(userEntryrepository.findByUsername(userName));
    }

    @Disabled
    @ParameterizedTest
    @CsvSource({"4,5,2",
    "1,3,4"})
    public void add(int a,int b,int expected){
        assertEquals(expected,a+b);
    }
}
