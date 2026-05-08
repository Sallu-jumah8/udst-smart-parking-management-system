package model;

import java.time.LocalDateTime;

public abstract class User {
    protected String userId;
    protected String name;
    protected String email;
    protected String phoneNumber;
    protected String password;
    protected String role;
    
    public User(String userId, String name, String email, String phoneNumber, String password, String role) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.role = role;
    }
    
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
    
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public void logout() {
        System.out.println(name + " logged out successfully");
    }

    // These methods will work with the Reservation class you created
    public abstract Reservation makeReservation(ParkingSpace space, LocalDateTime start, LocalDateTime end);
    public abstract boolean cancelReservation(Reservation reservation);
  
    public Reservation getActiveReservation() {
        return null; 
    }
    
    @Override
    public String toString() {
        return "User{name='" + name + "', email='" + email + "', phone='" + phoneNumber + "', role='" + role + "'}";
    }
}