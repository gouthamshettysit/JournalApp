package com.example.myFirstProject.service;

import com.example.myFirstProject.entity.User;
import com.example.myFirstProject.repository.UserEntryRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class UserEntryService {
    @Autowired
    private UserEntryRepo userEntryrepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public void saveEntry(User userEntry){
        userEntryrepository.save(userEntry);
    }
    public boolean save(User userEntry){
            userEntry.setPassword(passwordEncoder.encode(userEntry.getPassword()));
            userEntry.setRoles(Arrays.asList("User"));
            userEntryrepository.save(userEntry);
            return true;
    }
    public void saveAdmin(User userEntry){
        userEntry.setPassword(passwordEncoder.encode(userEntry.getPassword()));
        userEntry.setRoles(Arrays.asList("User","Admin"));
        userEntryrepository.save(userEntry);
    }
    public User updateUser(User existingUser, User updatedUser){
        if (updatedUser.getUsername() != null && !updatedUser.getUsername().isBlank()) {
            existingUser.setUsername(updatedUser.getUsername());
        }
        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isBlank()) {
            existingUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        }
        return userEntryrepository.save(existingUser);
    }
    public List<User> getAll(){
        return  userEntryrepository.findAll();
    }
    public Optional<User> findById(ObjectId id){
        return userEntryrepository.findById(id);
    }
    public void deleteById(ObjectId id){
        userEntryrepository.deleteById(id);
    }
    public User findByUser(String username){
        return userEntryrepository.findByUsername(username);
    }
    public void deleteByName(String user){
        userEntryrepository.deleteByUsername(user);
    }

}
