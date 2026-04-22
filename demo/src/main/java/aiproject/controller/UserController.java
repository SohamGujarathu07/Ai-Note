package aiproject.controller;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;
import javafx.scene.control.Alert;

public class UserController {
    public boolean authenticateUser(String ai_userName, String ai_password) {
        try {
            // Firebase Web API key (replace with your own if needed)
            String ai_apiKey = "AIzaSyA4r8Di0ZFWy1QuHtFNYTMbAKWLW0hlll0";
            // String c2w_ai_apiKey = "<YOUR_FIREBASE_WEB_API_KEY>";
            String url = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + ai_apiKey;

        String payload = "{ \"email\":\"" + ai_userName + "\", \"password\":\"" + ai_password + "\", \"returnSecureToken\":true }";

        HttpURLConnection ai_conn = (HttpURLConnection) new URL(url).openConnection();
        ai_conn.setDoOutput(true);
        ai_conn.setRequestMethod("POST");
        ai_conn.setRequestProperty("Content-Type", "application/json");
        ai_conn.getOutputStream().write(payload.getBytes());

        int responseCode = ai_conn.getResponseCode();
            // Check the response code to determine if login was successful
            if (ai_conn.getResponseCode() == 200) {
                // Login successful
                return true;
            } else {
                // Login failed, show error alert
                showAlert("Error", "Failed to log in user.");
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Show alert if an exception occurs
            showAlert("Error", "Failed to log in user: " + e.getMessage());
            return false;
        }
    }

    public boolean handleSignup(String userName, String password) {
        if (userName.isEmpty() || password.isEmpty()) {
            showAlert("Error", "UserName and password cannot be empty.");
            return false; // Return false if email or password is empty
        }
        try {
            // Create a new user request with the provided email and password
            UserRecord.CreateRequest request = new UserRecord.CreateRequest()
                    .setEmail(userName)
                    .setPassword(password)
                    .setDisabled(false); // Enable the user after creation
            // Create the user in Firebase Authentication
            UserRecord userRecord = FirebaseAuth.getInstance().createUser(request);
            System.out.println("Successfully created user: " +
                    userRecord.getUid());
            showAlert("Success", "User created successfully.");
            return true; // Return true if signup was successful
        } catch (FirebaseAuthException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to create user: " + e.getMessage());
            return false; // Return false if signup failed
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}