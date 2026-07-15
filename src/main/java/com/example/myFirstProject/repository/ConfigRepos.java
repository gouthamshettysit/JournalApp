package com.example.myFirstProject.repository;

import com.example.myFirstProject.entity.Config;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConfigRepos extends MongoRepository<Config, ObjectId> {
}
