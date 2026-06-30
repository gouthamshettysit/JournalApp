package com.example.myFirstProject.controller;

import com.example.myFirstProject.entity.User;
import com.example.myFirstProject.entity.journalEntry;
import com.example.myFirstProject.service.UserEntryService;
import com.example.myFirstProject.service.journalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class journalEntryControllermongodb {
    @Autowired
    private journalEntryService JournalService;
    @Autowired
    private UserEntryService userService;

    @GetMapping
    public ResponseEntity<?> getAllJournalEntriesofUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User byUser = userService.findByUser(userName);
        List<journalEntry> all = byUser.getJournalentries();
        if (all!=null&&!all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PostMapping
    public ResponseEntity<journalEntry> create(@RequestBody journalEntry myEntry){
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();
            myEntry.setDate(LocalDateTime.now());
            JournalService.save(myEntry,userName);
            return new ResponseEntity<>(myEntry,HttpStatus.CREATED);
        } catch (Exception e) {
            System.out.println(e);
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }
    @GetMapping("id/{myId}")
    public ResponseEntity<journalEntry> getJournalEntryById(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User byUser = userService.findByUser(userName);
        List<journalEntry> collect = byUser.getJournalentries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if (!collect.isEmpty()){
        Optional<journalEntry> byId = JournalService.findById(myId);
        if(byId.isPresent()){
            return new ResponseEntity<>(byId.get(),HttpStatus.OK);
        }}
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
    @DeleteMapping("/{myId}")
    public ResponseEntity<?> deleteEntryById(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User byUser = userService.findByUser(userName);
        List<journalEntry> collect = byUser.getJournalentries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if (!collect.isEmpty()){
            Optional<journalEntry> byId = JournalService.findById(myId);
            if(byId.isPresent()){
                JournalService.deleteById(myId,userName);
                return new ResponseEntity<>("Deleted "+byId.get().getTitle()+" of User",HttpStatus.OK);
            }}

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PutMapping("id/{myId}")
    public ResponseEntity<?> update(@PathVariable ObjectId myId,
                                    @RequestBody journalEntry newEntry
    ){
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();
            User byUser = userService.findByUser(userName);
            List<journalEntry> collect = byUser.getJournalentries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
            if (!collect.isEmpty()){
               Optional<journalEntry> byId = JournalService.findById(myId);
                if(byId.isPresent()) {
                    journalEntry old = byId.get();

                    old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().isBlank() ? newEntry.getTitle()
                                    : old.getTitle()
                    );

                    old.setContent(
                            newEntry.getContent() != null &&
                                    !newEntry.getContent().isBlank()
                                    ? newEntry.getContent()
                                    : old.getContent()
                    );

                    JournalService.saveEntry(old);

                    return new ResponseEntity<>(old, HttpStatus.OK);
                }
             }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

}
