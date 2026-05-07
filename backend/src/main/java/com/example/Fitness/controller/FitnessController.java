package com.example.Fitness.controller;

import com.example.Fitness.model.Booking;
import com.example.Fitness.model.Trainer;
import com.example.Fitness.model.UserHabit;
import com.example.Fitness.service.FirestoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/fitness")
public class FitnessController {

    @Autowired
    private FirestoreService firestoreService;

    @PostMapping("/habit")
    public String saveHabit(@RequestBody UserHabit habit) throws ExecutionException, InterruptedException {
        return "Habit saved successfully at: " + firestoreService.saveUserHabit(habit);
    }

    @PostMapping("/booking")
    public String makeBooking(@RequestBody Booking booking) throws ExecutionException, InterruptedException {
        return "Booking created successfully at: " + firestoreService.saveBooking(booking);
    }

    @GetMapping("/booking")
    public List<Booking> getBookings() throws ExecutionException, InterruptedException {
        return firestoreService.getAllBookings();
    }

    @PutMapping("/booking/{id}/status")
    public String updateBookingStatus(@PathVariable String id, @RequestParam String status) throws ExecutionException, InterruptedException {
        return "Booking status updated at: " + firestoreService.updateBookingStatus(id, status);
    }

    // TRAINER ENDPOINTS
    @GetMapping("/trainers")
    public List<Trainer> getTrainers() throws ExecutionException, InterruptedException {
        return firestoreService.getAllTrainers();
    }

    @PostMapping("/trainers")
    public String saveTrainer(@RequestBody Trainer trainer) throws ExecutionException, InterruptedException {
        return "Trainer saved at: " + firestoreService.saveTrainer(trainer);
    }

    @PutMapping("/trainers/{id}")
    public String updateTrainer(@PathVariable String id, @RequestBody Trainer trainer) throws ExecutionException, InterruptedException {
        trainer.setId(id);
        return "Trainer updated at: " + firestoreService.saveTrainer(trainer);
    }

    @DeleteMapping("/trainers/{id}")
    public String deleteTrainer(@PathVariable String id) throws ExecutionException, InterruptedException {
        return "Trainer deleted at: " + firestoreService.deleteTrainer(id);
    }

    @GetMapping("/test")
    public String test() {
        return "Backend Fitness is Running!";
    }
}
