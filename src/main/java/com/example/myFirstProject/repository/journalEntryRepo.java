package com.example.myFirstProject.repository;

import com.example.myFirstProject.entity.journalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface journalEntryRepo extends MongoRepository<journalEntry, ObjectId> {
}

