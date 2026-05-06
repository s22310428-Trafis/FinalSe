package com.example.Fitness.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
    private String id;
    private String userId;
    private String trainerId;
    private String trainerName;
    private Date sessionDate;
    private String status; // PENDING, CONFIRMED, COMPLETED, CANCELLED
    private String meetingType; // Offline, Online, etc.
}
