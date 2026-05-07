package com.example.Fitness.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Trainer {
    private String id;
    private String name;
    private String specialty;
    private String image; // Stores Base64 or URL
    private String description;
    private String experience;
}
