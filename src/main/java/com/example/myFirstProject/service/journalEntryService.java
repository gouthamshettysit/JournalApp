package com.example.myFirstProject.service;

import com.example.myFirstProject.entity.User;
import com.example.myFirstProject.entity.journalEntry;
import com.example.myFirstProject.repository.journalEntryRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class journalEntryService {
    @Autowired
    private journalEntryRepo journalEntryrepository;
    @Autowired
    private UserEntryService userEntryService;

    @Transactional
    public void save(journalEntry Entry, String userName) {
        try {
            User user = userEntryService.findByUser(userName);
            if (user == null) {
                throw new RuntimeException("User not found: " + userName);
            }
            Entry.setDate(LocalDateTime.now());
            journalEntry saved = journalEntryrepository.save(Entry);
            user.getJournalentries().add(saved);
            userEntryService.saveEntry(user);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    public void saveEntry(journalEntry Entry) {
        journalEntryrepository.save(Entry);
    }

    public List<journalEntry> getAll() {
        return journalEntryrepository.findAll();
    }

    public Optional<journalEntry> findById(ObjectId id) {
        return journalEntryrepository.findById(id);
    }

    public void deleteById(ObjectId id, String userName) {
        User byUser = userEntryService.findByUser(userName);
        byUser.getJournalentries().removeIf(x -> x.getId().equals(id));
        userEntryService.saveEntry(byUser);
        journalEntryrepository.deleteById(id);
    }
}
