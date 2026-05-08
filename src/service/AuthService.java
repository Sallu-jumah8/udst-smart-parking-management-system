package service;

import model.Guest;
import model.User;
import java.util.HashMap;
import java.util.Map;

public class AuthService {
    private Map<String, User> usersByEmail = new HashMap<>();
    private User currentLoggedInUser;
    
    public boolean register(User guest) {
        if (usersByEmail.containsKey(guest.getEmail())) {
            System.out.println("❌ Email already exists!");
            return false;
        }
        usersByEmail.put(guest.getEmail(), guest);
        System.out.println("✅ Registered: " + guest.getName());
        return true;
    }
    
    public boolean login(String email, String password) {
        User user = usersByEmail.get(email);
        if (user != null && user.login(email, password)) {
            currentLoggedInUser = user;
            System.out.println("✅ Welcome " + user.getName());
            return true;
        }
        System.out.println("❌ Login failed!");
        return false;
    }
    
    public void logout() {
        if (currentLoggedInUser != null) {
            currentLoggedInUser.logout();
            currentLoggedInUser = null;
        }
    }
    
    public User getCurrentLoggedInUser() { return currentLoggedInUser; }
    public boolean isLoggedIn() { return currentLoggedInUser != null; }
    
    public void displayAllUsers() {
        System.out.println("\n📋 Registered Users:");
        for (User user : usersByEmail.values()) {
            System.out.println("   - " + user.getName() + " (" + user.getRole() + ")");
        }
    }
}