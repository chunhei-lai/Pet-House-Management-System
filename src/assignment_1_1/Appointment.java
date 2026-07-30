package assignment_1_1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Appointment {
	// Constant
	private final String SERVICES_FILE = "services.txt";
	// Instance Variable
	private ArrayList<Service> serv;
	private ArrayList<TimeSlot> timeSlot;
	private Payment payment;
	private Date date;
	
	// Getter
	public ArrayList<Service> getServices(){
		return serv;
	}
	public ArrayList<TimeSlot> getTimeSlot(){
		return timeSlot;
	}
	public Payment getPayment() {
		return payment;
	}
	public Date getDate() {
		return date;
	}
	
	// SETTER
	public void setServices(ArrayList<Service> serv){
		this.serv = serv;
	}
	public void setTimeSlot(ArrayList<TimeSlot> timeSlot) {
		this.timeSlot = timeSlot;
	}
	public void setPayment(Payment payment) {
		this.payment = payment;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	
	// Constructor
	public Appointment() {
		//create service array and load services
		serv = new ArrayList<Service>();
		loadServices();
		//create time slot array
		timeSlot = new ArrayList<TimeSlot>();
		
		//create PAYMENT 
		payment = new Payment();
		
		//create DATE
		date = new Date();
	}
	
	// Load services from services.txt file 
	public void loadServices() {
		serv.clear();
		File serviceFile = new File(SERVICES_FILE);

        try (Scanner inputFile = new Scanner(serviceFile)) {
            while (inputFile.hasNextLine()) {
            	
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 3) continue;
                
            	Service services = new Service(parts[0],Double.parseDouble(parts[1]),parts[2].replace("\\n", "\n"));
            	serv.add(services);
            }
        } catch (FileNotFoundException e) {
        	System.err.println("Pet file not found: " + e.getMessage());
        }
	}
}