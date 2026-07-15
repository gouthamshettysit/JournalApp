package com.example.myFirstProject.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "config_Journal_App")
@Data
@NoArgsConstructor
public class Config {

    private String key;
    private String value;
}
