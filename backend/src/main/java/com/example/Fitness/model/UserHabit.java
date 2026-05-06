package com.example.Fitness.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserHabit {
    private String userId;
    private String preferredTime; // Pagi, Siang, Malam
    private List<String> workoutDays; // ["Senin", "Rabu", "Jumat"]
    private String intensityPreference; // Low, Medium, High
}
