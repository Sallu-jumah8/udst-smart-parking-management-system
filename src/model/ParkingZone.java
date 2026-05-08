package model;

import java.util.ArrayList;
import java.util.List;

public class ParkingZone {
    private String zoneId;
    private String location;
    private int capacity;
    private ArrayList<ParkingSpace> spaces;
    
    public ParkingZone() {}
    
    public ParkingZone(String zoneId, String location, int capacity) {
        this.zoneId = zoneId;
        this.location = location;
        this.capacity = capacity;
        this.spaces = new ArrayList<>();
    }
    
   
 // Adds a parking space only if it belongs to this zone and capacity is not exceeded
    public boolean addParkingSpace(ParkingSpace space) {
        if (space == null) {
            return false;
        }

        if (!space.getZoneId().equals(this.zoneId)) {
            return false;
        }

        if (spaces.size() >= capacity) {
            return false;
        }

        spaces.add(space);
        return true;
    }
    // returns available spaces in this zone
   public List<ParkingSpace> getAvailableSpaces() {
    List<ParkingSpace> availableSpaces = new ArrayList<>();

    for (ParkingSpace space : spaces) {
        if (space.isAvailable()) {
            availableSpaces.add(space);
        }
    }

    return availableSpaces;
}
 // returns the number of available spaces
  public int getAvailableSpacesCount() {
        return getAvailableSpaces().size();
    }

public String getZoneId() {
	return zoneId;
}

public void setZoneId(String zoneId) {
	this.zoneId = zoneId;
}

public String getLocation() {
	return location;
}

public void setLocation(String location) {
	this.location = location;
}

public int getCapacity() {
	return capacity;
}

public void setCapacity(int capacity) {
	this.capacity = capacity;
}

public ArrayList<ParkingSpace> getSpaces() {
	return spaces;
}

public void setSpaces(ArrayList<ParkingSpace> spaces) {
	this.spaces = spaces;
}

@Override
public String toString() {
	return "ParkingZone [zoneId=" + zoneId + ", location=" + location + ", capacity=" + capacity + ", spaces=" + spaces
			+ "]";
}




}

