//package com.example.myFirstProject.controller;
//
//import com.example.myFirstProject.entity.journalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/_journal")
//public class journalEntryController {
//    private Map<Long, journalEntry> journalEntries=new HashMap<>();
//    @GetMapping
//    public List<journalEntry> getAll(){
//        System.out.println(journalEntries.values());
//        return new ArrayList<>(journalEntries.values());
//
//    }
//    @PostMapping
//    public boolean create(@RequestBody journalEntry myEntry){
//        journalEntries.put(myEntry.getId(), myEntry);
//        return true;
//    }
//    @GetMapping("id/{myId}")
//    public journalEntry getJournakEntryById(@PathVariable Long myId){
//        return journalEntries.get(myId);
//    }
//    @DeleteMapping("/{myId}")
//    public journalEntry deleteEntryById(@PathVariable Long myId){
//        return journalEntries.remove(myId);
//    }
//    @PutMapping("/{myId}")
//    public journalEntry update(@PathVariable Long myId,@RequestBody journalEntry myEntry){
//        return journalEntries.put(myId,myEntry);
//    }
//
//}
