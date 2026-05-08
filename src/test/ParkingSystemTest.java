package test;
	
	import model.*;
	import service.AuthService;
	import org.junit.jupiter.api.BeforeEach;
	import org.junit.jupiter.api.Test;
	import java.time.LocalDateTime;

	import static org.junit.jupiter.api.Assertions.*;

	public class ParkingSystemTest {

	    private AuthService authService;
	    private Student student;
	    private ParkingSpace parkingSpace;

	    // BeforeEach runs before every single test
	    // It sets up fresh objects so tests don't affect each other
	    @BeforeEach
	    public void setUp() {
	        authService = new AuthService();

	        student = new Student(
	            "U001",
	            "Ahmed",
	            "ahmed@test.com",
	            "0551234567",
	            "pass123",
	            "S001"
	        );

	        parkingSpace = new ParkingSpace("P001", "A01", "ZONE_A");

	        // register the student in the system
	        authService.register(student);
	    }

	    // ── Test 1 ────────────────────────────────────────────
	    // Tests that a registered user can login with correct credentials
	    @Test
	    public void testLoginSuccess() {
	        boolean result = authService.login("ahmed@test.com", "pass123");
	        assertTrue(result, "Login should succeed with correct credentials");
	    }

	    // ── Test 2 ────────────────────────────────────────────
	    // Tests that login fails with wrong password
	    @Test
	    public void testLoginFailure() {
	        boolean result = authService.login("ahmed@test.com", "wrongpassword");
	        assertFalse(result, "Login should fail with incorrect password");
	    }

	    // ── Test 3 ────────────────────────────────────────────
	    // Tests that a student can successfully make a reservation
	    @Test
	    public void testMakeReservationSuccess() {
	        LocalDateTime start = LocalDateTime.now().plusHours(1);
	        LocalDateTime end = start.plusHours(2);

	        Reservation reservation = student.makeReservation(parkingSpace, start, end);

	        assertNotNull(reservation, "Reservation should not be null");
	        assertEquals(student, reservation.getUser(), "Reservation user should be the student");
	        assertEquals(parkingSpace, reservation.getParkingSpace(), "Reservation space should match");
	    }
	}


