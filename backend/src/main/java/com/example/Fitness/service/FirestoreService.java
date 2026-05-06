package com.example.Fitness.service;

import com.example.Fitness.model.UserHabit;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.WriteResult;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

@Service
public class FirestoreService {

    public String saveUserHabit(UserHabit habit) throws ExecutionException, InterruptedException {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        ApiFuture<WriteResult> collectionsApiFuture = dbFirestore.collection("user_habits")
                .document(habit.getUserId())
                .set(habit);
        return collectionsApiFuture.get().getUpdateTime().toString();
    }

    public String saveBooking(com.example.Fitness.model.Booking booking) throws ExecutionException, InterruptedException {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        if (booking.getId() == null || booking.getId().isEmpty()) {
            booking.setId(UUID.randomUUID().toString());
        }
        ApiFuture<WriteResult> collectionsApiFuture = dbFirestore.collection("bookings")
                .document(booking.getId())
                .set(booking);
        return collectionsApiFuture.get().getUpdateTime().toString();
    }

    public List<com.example.Fitness.model.Booking> getAllBookings() throws ExecutionException, InterruptedException {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        return dbFirestore.collection("bookings").get().get().toObjects(com.example.Fitness.model.Booking.class);
    }

    public String updateBookingStatus(String id, String status) throws ExecutionException, InterruptedException {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        ApiFuture<WriteResult> collectionsApiFuture = dbFirestore.collection("bookings")
                .document(id)
                .update("status", status);
        return collectionsApiFuture.get().getUpdateTime().toString();
    }

    // TRAINER MANAGEMENT
    public String saveTrainer(com.example.Fitness.model.Trainer trainer) throws ExecutionException, InterruptedException {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        if (trainer.getId() == null || trainer.getId().isEmpty()) {
            trainer.setId(UUID.randomUUID().toString());
        }
        ApiFuture<WriteResult> collectionsApiFuture = dbFirestore.collection("trainers")
                .document(trainer.getId())
                .set(trainer);
        return collectionsApiFuture.get().getUpdateTime().toString();
    }

    public List<com.example.Fitness.model.Trainer> getAllTrainers() throws ExecutionException, InterruptedException {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        return dbFirestore.collection("trainers").get().get().toObjects(com.example.Fitness.model.Trainer.class);
    }

    public String deleteTrainer(String id) throws ExecutionException, InterruptedException {
        Firestore dbFirestore = FirestoreClient.getFirestore();
        ApiFuture<WriteResult> writeResult = dbFirestore.collection("trainers").document(id).delete();
        return writeResult.get().getUpdateTime().toString();
    }
}
