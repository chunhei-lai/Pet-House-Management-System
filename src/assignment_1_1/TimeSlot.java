package assignment_1_1;

public class TimeSlot {
	// Instance Variable
	private String timeRange;
	private boolean isAvailable;
	private boolean isChoosen;
	
	// Getter
	public String getTimeRange() {
		return timeRange;
	}
	public boolean getAvailable() {
		return isAvailable;
	}
	public boolean getChoosen() {
		return isChoosen;
	}
	
	// Setter
	public void setTimeRange(String timeRange) {
		this.timeRange = timeRange;
	}
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public void setChoosen(boolean isChoosen) {
		this.isChoosen = isChoosen;
	}
	
	// Constructor
	public TimeSlot(String timeRange, boolean isAvailable) {
		this.timeRange = timeRange;
		this.isAvailable = isAvailable;
		this.isChoosen = false;
	}
	public TimeSlot() {
        this("", false); 
    }
	
}

