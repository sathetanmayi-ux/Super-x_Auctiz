package com.core2web.config;

import java.io.FileInputStream;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

public class FireBaseAuth {
     static {
        getFireBaseConfig();
    }

    private static void getFireBaseConfig() {
        try {
            FileInputStream serviceAccount = new FileInputStream("src\\main\\resources\\assets\\json\\firebase_.json");

            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            FirebaseApp.initializeApp(options);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static Firestore getFireStore(){
       return FirestoreClient.getFirestore();
    }

}
