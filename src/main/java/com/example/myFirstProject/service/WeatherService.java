package com.example.myFirstProject.service;

import com.example.myFirstProject.cache.AppCache;
import com.example.myFirstProject.service.api.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class WeatherService {
    @Value("${weather.api.key}")
    private String YOUR_API_KEY;

    @Autowired
    private RestClient restClient;

    @Autowired
    private AppCache appCache;
    @Autowired
    RedisService redisService;

    public WeatherResponse getWeather(String city) {
        WeatherResponse weatherResponse = redisService.get("weather_of_" + city, WeatherResponse.class);
        if (weatherResponse != null) {
            return weatherResponse;
        } else {
            String url = appCache.configAppCache.get("weatherApi")
                    .replace("<YOUR_API_KEY>", YOUR_API_KEY)
                    .replace("<city>", city);
            WeatherResponse body = restClient.get().uri(url).retrieve().body(WeatherResponse.class);
            if (body != null) {
                redisService.set("weather_of_" + city, body, 300L);
            }
            return body;
        }
    }
}
