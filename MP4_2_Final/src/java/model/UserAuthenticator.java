
package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class UserAuthenticator {
    private Map<String, String> users = new HashMap<>();

    public void loadUsersFromCSV(String fileName) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String username = parts[0].trim();
                    String password = parts[1].trim();
                    String role = parts[2].trim();
                    users.put(username, password + "," + role);  // Store username and password with role
                }
            }
        }
    }

    public boolean authenticate(String username, String password) {
        if (users.containsKey(username)) {
            String storedValue = users.get(username);
            String storedPassword = storedValue.split(",")[0];
            return storedPassword.equals(password);
        }
        return false;
    }

    public String getRole(String username) {
        if (users.containsKey(username)) {
            return users.get(username).split(",")[1];  // Return the role (student or professor)
        }
        return null;
    }
    
        /**
     * Validates username and password and returns a status code.
     * @param username The username to check.
     * @param password The password to check.
     * @return 1 if username is invalid, 2 if password is invalid, 3 if both are invalid, 0 if both are valid.
     */
    public int validateCredentials(String username, String password) {
        if (!users.containsKey(username)) {
            return 1;  // Username is invalid
        }
        String storedValue = users.get(username);
        String storedPassword = storedValue.split(",")[0];
        if (!storedPassword.equals(password)) {
            return 2;  // Password is invalid
        }
        return 0;  // Both username and password are valid
    }
}
