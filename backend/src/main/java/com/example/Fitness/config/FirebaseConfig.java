package com.example.Fitness.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Configuration
public class FirebaseConfig {

    @PostConstruct
    public void initialization() {
        try {
            // Membaca file kunci dari resources
            InputStream serviceAccount = getClass().getClassLoader().getResourceAsStream("ServiceAccountkey.json");

            if (serviceAccount == null) {
                System.err.println("File ServiceAccountkey.json tidak ditemukan di src/main/resources/");
                return;
            }

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            // Cek jika Firebase belum diinisialisasi
            List<FirebaseApp> apps = FirebaseApp.getApps();
            if (apps.isEmpty()) {
                FirebaseApp.initializeApp(options);
                System.out.println("Firebase berhasil diinisialisasi!");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
