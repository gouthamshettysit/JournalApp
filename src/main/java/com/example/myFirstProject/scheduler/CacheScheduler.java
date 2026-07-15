package com.example.myFirstProject.scheduler;


import com.example.myFirstProject.cache.AppCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

@Component
public class CacheScheduler {

    @Autowired
    private AppCache appCache;

    @Scheduled(fixedRate = 6000000)
    public void refreshAppCache(){
        appCache.init();
    }
}
