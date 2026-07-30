package assignment_1_1;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Date {
	//Instance Variable
	private LocalDate date;
	
	// getter
	public LocalDate getDate() {
		return date;
	}
	
	// setter
	public void setDate(LocalDate date) {
		this.date = date;
	}
	
	// Constructor 
	public Date(LocalDate date) {
		this.date = date;
	}
	// Default constructor using current date
	public Date() {
		this(LocalDate.now());
	}
	
	// Get available time slots for the date
	public ArrayList<TimeSlot> getAvailableTimeSlots() {
		String[] TIME_SLOTS = {
		        "10:00am - 11:30am",
		        "11:30am - 1:00pm",
		        "2:00pm - 3:30pm",
		        "3:30pm - 5:00pm",
		        "5:00pm - 6:30pm",
		        "6:30pm - 8:00pm"
		    };
		ArrayList<TimeSlot> availableSlots = new ArrayList<TimeSlot>();
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        
        // Process each time slot
        for (String slot : TIME_SLOTS) {
        	String startTimeStr = slot.split(" - ")[0];
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h:mma");
            LocalTime slotStartTime = LocalTime.parse(startTimeStr.toUpperCase(), formatter);
            boolean isAvailable = true;
            
            // If selected date is today, check if time slot has passed
            if (date.equals(today) && now.isAfter(slotStartTime))
                isAvailable = false;
            availableSlots.add(new TimeSlot(slot , isAvailable));
        }
        return availableSlots;
    }
	
	// Convert date to string format (yyyy-MM-dd)
	@Override
    public String toString() {
        return date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }
}