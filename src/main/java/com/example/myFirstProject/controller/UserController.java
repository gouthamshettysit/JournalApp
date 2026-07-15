package com.example.myFirstProject.controller;


import com.example.myFirstProject.entity.User;
import com.example.myFirstProject.service.UserEntryService;
import com.example.myFirstProject.service.WeatherService;
import com.example.myFirstProject.service.api.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserEntryService userService;
    @Autowired
    private WeatherService weatherService;

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User oldUser){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        System.out.println("Logged in user = " + userName);
        User byUser = userService.findByUser(userName);
        byUser.setUsername(oldUser.getUsername());
        byUser.setPassword(oldUser.getPassword());
        userService.save(byUser);
        return new ResponseEntity<>("User updated successfully", HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String name = authentication.getName();
        userService.deleteByName(name);
        return new ResponseEntity<>("Deleted "+name,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> greeting() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        WeatherResponse weather =
                weatherService.getWeather("Mangalore");

        String message =
                "Greetings " + authentication.getName()
                        + "\nTemperature: " + weather.getCurrent().getTempC()
                        + "°C"
                        + "\nas per Time : " + weather.getCurrent().getLastUpdated();

        return ResponseEntity.ok(message);
    }

}
