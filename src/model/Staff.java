package model;

import java.time.LocalDateTime;

public class Staff extends User {
    private String staffId;
    private String department;
    
    public Staff(String userId, String name, String email, String phoneNumber, 
                 String password, String staffId, String department) {
        super(userId, name, email, phoneNumber, password, "STAFF");
        this.staffId = staffId;
        this.department = department;
    }
    
    public String getStaffId() { return staffId; }
    public String getDepartment() { return department; }
    public void setStaffId(String staffId) { this.staffId = staffId; }
    public void setDepartment(String department) { this.department = department; }
    
    @Override
    public Reservation makeReservation(ParkingSpace space, LocalDateTime start, LocalDateTime end) {
        System.out.println("👔 Staff " + getName() + " from " + department + " making reservation...");
        return new Reservation(null, start, end, this, space);
    }
    
    @Override
    public boolean cancelReservation(Reservation reservation) {
        return reservation != null && reservation.cancel();
    }
}