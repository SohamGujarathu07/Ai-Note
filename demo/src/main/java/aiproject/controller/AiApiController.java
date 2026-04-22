package aiproject.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import io.github.cdimascio.dotenv.Dotenv;

public class AiApiController {

    private final String ai_apiKey;

    // Load API key from .env
    public AiApiController() {
        Dotenv dotenv = Dotenv.load();
        this.ai_apiKey = dotenv.get("GEMINI_API_KEY");

        if (this.ai_apiKey == null) {
            throw new RuntimeException("GEMINI_API_KEY not found in .env file");
        }
    }

    public String callGeminiAPI(String ai_prompt) {
        StringBuilder ai_response = new StringBuilder();

        try {
            URL ai_url = new URL(
                    "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="
                            + ai_apiKey);

            HttpURLConnection ai_conn = (HttpURLConnection) ai_url.openConnection();
            ai_conn.setRequestMethod("POST");
            ai_conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            ai_conn.setDoOutput(true);

            // Build JSON request
            JSONObject ai_jsonRequest = new JSONObject().put("contents",
                    List.of(Map.of("parts",
                            List.of(Map.of("text", ai_prompt + " Give this in 5 to 6 lines")))));

            // Send request
            OutputStream ai_os = ai_conn.getOutputStream();
            byte[] input = ai_jsonRequest.toString().getBytes(StandardCharsets.UTF_8);
            ai_os.write(input, 0, input.length);

            // Read response
            int responseCode = ai_conn.getResponseCode();
            InputStream ai_ipStream = (responseCode >= 200 && responseCode < 300)
                    ? ai_conn.getInputStream()
                    : ai_conn.getErrorStream();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(ai_ipStream, StandardCharsets.UTF_8));

            String line;
            while ((line = reader.readLine()) != null) {
                ai_response.append(line);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        JSONObject ai_jsonResponse = new JSONObject(ai_response.toString());

        return ai_jsonResponse
                .getJSONArray("candidates")
                .getJSONObject(0)
                .getJSONObject("content")
                .getJSONArray("parts")
                .getJSONObject(0)
                .getString("text");
    }
}