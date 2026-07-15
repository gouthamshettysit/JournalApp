package com.example.myFirstProject.cache;

import com.example.myFirstProject.entity.Config;
import com.example.myFirstProject.repository.ConfigRepos;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {

    @Autowired
    private ConfigRepos configRepos;

    public Map<String, String> configAppCache;

    @PostConstruct
    public void init() {
        configAppCache = new HashMap<>();
        List<Config> all = configRepos.findAll();
        for (Config config : all) {
            configAppCache.put(config.getKey(), config.getValue());
        }
        System.out.println(configAppCache);
    }
}
