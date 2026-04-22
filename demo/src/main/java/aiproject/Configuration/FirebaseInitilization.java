package aiproject.Configuration;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.cloud.FirestoreClient;

public class FirebaseInitilization {
    private static final Logger logger = Logger.getLogger(FirebaseInitilization.class.getName());
    private static FirebaseApp firebaseApp;

    static {
        init();
    }

    public static void init() {
        if (firebaseApp == null) {
            try {
                FileInputStream serviceAccount = new FileInputStream(
                        "D:\\MyProject\\Ai Note\\demo\\src\\main\\resources\\ai-notes-2e5bf-firebase-adminsdk-fbsvc-1dae028e35.json");

                FirebaseOptions options = new FirebaseOptions.Builder()
                        .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                        .build();

                // ✅ store the reference
                firebaseApp = FirebaseApp.initializeApp(options);
                logger.info("Firebase initialized successfully");

            } catch (IOException e) {
                logger.log(Level.SEVERE, "Error initializing Firebase: " + e.getMessage(), e);
            }
        } else {
            logger.warning("Firebase already initialized");
        }
    }

    public static FirebaseAuth getFirebaseAuth() {
        if (firebaseApp == null) {
            throw new IllegalStateException("FirebaseApp has not been initialized");
        }
        return FirebaseAuth.getInstance(firebaseApp);
    }

    public static Firestore getFirestore() {
        if (firebaseApp == null) {
            throw new IllegalStateException("FirebaseApp has not been initialized");
        }
        return FirestoreClient.getFirestore(firebaseApp);
    }
}
