package web.utils;

import helperfunctions.ConfigLoader;
import helperfunctions.EncryptAndDecrypt;
import net.minidev.json.JSONUtil;
import org.json.JSONObject;
import org.openqa.selenium.remote.SessionId;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;

import static azurevault.vaultdata.getVaultData;

public class ReusableMethods {

    public void updateBS_SessionName(SessionId sessionID, String sessionName) {
        try {
            // Construct the URL
            String urlString = "https://api.browserstack.com/automate/sessions/" + sessionID.toString() + ".json";
            URL url = new URL(urlString);

            // Create HttpURLConnection object
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoOutput(true);
            connection.setRequestMethod("PUT");
            connection.setRequestProperty("Content-Type", "application/json");

            // Set the Basic Auth credentials
            String encodedCredentials = Base64.getEncoder().encodeToString((getVaultData("BROWSERSTACK-USER") + ":" + getVaultData("BROWSERSTACK-PASSWORD")).getBytes(StandardCharsets.UTF_8));
            connection.setRequestProperty("Authorization", "Basic " + encodedCredentials);

            // Create JSON payload
            String jsonInputString = "{\"name\":\"" + sessionName + "\"}";

            // Send the request
            try (OutputStream os = connection.getOutputStream()) {
                byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            // Get the response
            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            // Optionally, you can read the response here

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
