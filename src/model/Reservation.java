package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import interfaces.UIupdateObserver;

public class Reservation {
    private String reservationId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private ReservationStatus status;
    private User user;
    private ParkingSpace parkingSpace;
    private List<UIupdateObserver> observers;

    public Reservation() {
        this.observers = new ArrayList<>();
        this.status = ReservationStatus.PENDING;
    }
    
    public Reservation(String reservationId, User user,ParkingSpace parkingSpace, LocalDateTime startTime, LocalDateTime endTime
			) {
		super();
		this.reservationId = reservationId;
		this.startTime = startTime;
		this.endTime = endTime;
		this.user = user;
		this.parkingSpace = parkingSpace;
	}



	public Reservation(String reservationId, LocalDateTime startTime, LocalDateTime endTime,
                       User user, ParkingSpace parkingSpace) {
        this.reservationId = reservationId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.user = user;
        this.parkingSpace = parkingSpace;
        this.status = ReservationStatus.PENDING;
        this.observers = new ArrayList<>();
    }

    

    public String getReservationId() {
		return reservationId;
	}



	public void setReservationId(String reservationId) {
		this.reservationId = reservationId;
	}



	public LocalDateTime getStartTime() {
		return startTime;
	}



	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}



	public LocalDateTime getEndTime() {
		return endTime;
	}



	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}



	public LocalDateTime getCheckInTime() {
		return checkInTime;
	}



	public void setCheckInTime(LocalDateTime checkInTime) {
		this.checkInTime = checkInTime;
	}



	public LocalDateTime getCheckOutTime() {
		return checkOutTime;
	}



	public void setCheckOutTime(LocalDateTime checkOutTime) {
		this.checkOutTime = checkOutTime;
	}



	public ReservationStatus getStatus() {
		return status;
	}



	public void setStatus(ReservationStatus status) {
		this.status = status;
	}



	public User getUser() {
		return user;
	}



	public void setUser(User user) {
		this.user = user;
	}



	public ParkingSpace getParkingSpace() {
		return parkingSpace;
	}



	public void setParkingSpace(ParkingSpace parkingSpace) {
		this.parkingSpace = parkingSpace;
	}



	public List<UIupdateObserver> getObservers() {
		return observers;
	}



	public void setObservers(List<UIupdateObserver> observers) {
		this.observers = observers;
	}



	// Main Methods
    public boolean checkIn() {
        LocalDateTime now = LocalDateTime.now();

        // 15 min grace period
        if (status == ReservationStatus.CONFIRMED &&
                (now.isEqual(startTime) || now.isAfter(startTime)) &&
                now.isBefore(startTime.plusMinutes(15).plusSeconds(1))) {

            this.checkInTime = now;
            this.status = ReservationStatus.ACTIVE;
            notifyObservers();
            return true;
        }

        if (now.isAfter(startTime.plusMinutes(15))) {
            this.status = ReservationStatus.EXPIRED;
            notifyObservers();
        }

        return false;
    }

    public boolean checkOut() {
        if (status == ReservationStatus.ACTIVE) {
            this.checkOutTime = LocalDateTime.now();
            this.status = ReservationStatus.COMPLETED;
            notifyObservers();
            return true;
        }
        return false;
    }

    public boolean cancel() {
        LocalDateTime now = LocalDateTime.now();

        // 30 min rule
        if ((status == ReservationStatus.PENDING || status == ReservationStatus.CONFIRMED)
                && now.isBefore(startTime.minusMinutes(30))) {

            this.status = ReservationStatus.CANCELLED;
            notifyObservers();
            return true;
        }
        return false;
    }

    public boolean modifyTime(LocalDateTime newStartTime, LocalDateTime newEndTime) {
        if ((status == ReservationStatus.PENDING || status == ReservationStatus.CONFIRMED)
                && newStartTime.isBefore(newEndTime)) {

            this.startTime = newStartTime;
            this.endTime = newEndTime;
            notifyObservers();
            return true;
        }
        return false;
    }

    public boolean hasTimeConflict(LocalDateTime newStart, LocalDateTime newEnd) {
        return !(newEnd.isBefore(startTime) || newEnd.isEqual(startTime)
                || newStart.isAfter(endTime) || newStart.isEqual(endTime));
    }

    public boolean isExpired() {
        if (status == ReservationStatus.CONFIRMED &&
                LocalDateTime.now().isAfter(startTime.plusMinutes(15))) {
            this.status = ReservationStatus.EXPIRED;
            notifyObservers();
            return true;
        }
        return status == ReservationStatus.EXPIRED;
    }

    // Observer Methods
    public void notifyObservers() {
        for (UIupdateObserver observer : observers) {
            observer.update(this);
        }
    }

    public void attach(UIupdateObserver observer) {
        observers.add(observer);
    }

    public void detach(UIupdateObserver observer) {
        observers.remove(observer);
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId='" + reservationId + '\'' +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", checkInTime=" + checkInTime +
                ", checkOutTime=" + checkOutTime +
                ", status=" + status +
                '}';
    }
    
    
}