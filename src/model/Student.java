package model;

import java.time.LocalDateTime;

public class Student extends User {
    private String studentId;
    
    public Student(String userId, String name, String email, String phoneNumber, 
                   String password, String studentId) {
        super(userId, name, email, phoneNumber, password, "STUDENT");
        this.studentId = studentId;
    }
    
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    
    @Override
    public Reservation makeReservation(ParkingSpace space, LocalDateTime start, LocalDateTime end) {
        // Uses the Reservation class from your diagram
        System.out.println("🎓 Student " + getName() + " making reservation...");
        Reservation reservation = new Reservation(null, start, end, this, space);
        return reservation;
    }
    
    @Override
    public boolean cancelReservation(Reservation reservation) {
        // Uses the cancel() method from your Reservation class
        if (reservation != null) {
            return reservation.cancel();
        }
        return false;
    }
}