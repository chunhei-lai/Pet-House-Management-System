package assignment_1_1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;

public class History {
	private static final String USER_HISTORY_FILE = "userHistory.txt";
	
	// Instance Variable
	private ArrayList<Pet> petHistory;
	private String historyId;
	
	// getter
	public ArrayList<Pet> getPetArray(){
		return petHistory;
	}
	public String getHistoryId() {
		return historyId;
	}
	
	// Setter
	public void setPetArray(ArrayList<Pet> pet) {
		this.petHistory = pet;
	}
	public void setHistoryId(String historyId) {
		this.historyId = historyId;
	}
	
	// Constructor 
	public History() {
		petHistory = new ArrayList<Pet>();
		setHistoryId(Integer.toString(generateHistoryID()));
	}
	
	/*
    Formats a history entry as a string for userHistory.txt.
    Parameters:
        pet - The pet associated with the appointment.
        user - The user associated with the appointment.
    Returns:
        The formatted string.
     */
	public String toFileString(Pet pet, User user) {
		if (pet == null || user == null || pet.getAppointment() == null) {
            return "";
        }

		Appointment app = pet.getAppointment();
		ArrayList<Service> serv = app.getServices();
		ArrayList<TimeSlot> timeSlot = app.getTimeSlot();
		Payment pay = app.getPayment();
		String date = app.getDate().toString();
		
		// Format: HistoryId#User#Pet#Date#Services#TimeSlot#Payment
		String str = getHistoryId() + "#"	// 0: History ID	
				+ user.getName() + "|" 		// 1: User details
				+ user.getPassword() + "|"			
				+ user.getEmail() + "|"	
				+ user.getPhone() + "#" 		
				+ pet.getPetId() + "|" 		// 2: Pet details
				+ pet.getPetName() + "|"  		
				+ pet.getWeight() + "|"  			
				+ pet.getGender() + "|"  			
				+ pet.getBreed() + "|" 
				+ pet.getMedicalHistory() + "#"
				+ date + "#"; 		// 3: Date
				
		//4: Services
		String serStr = new String();
		for (int i = 0; i < serv.size(); i++) 
			if(serv.get(i).getChoosen()) {
				if (serStr.length() > 0) {
					serStr += "|";
		        }
				serStr += (serv.get(i).getName());		
			}
		str += (serStr + "#");
		
		
		//5: Time Slots
		String slotStr = new String();
		for (int i = 0; i < timeSlot.size(); i++) 
			if(timeSlot.get(i).getChoosen()) {
				if (slotStr.length() > 0) {
					slotStr += "|";
		        }
				slotStr += (timeSlot.get(i).getTimeRange() + "|");	
			}
		str += slotStr;
		str += "#";
		
		//6: Payment
		str += (pay.getCost() + "|");
		str += (pay.getHasVoucher() + "|");
		str += (pay.getFinalPrice() + "|"); 		
		str += (pay.getPaymentMethod()); 
        return str;
    }
	
	// Find the nearest upcoming booking
	public String upcomingBooking(ArrayList<String> bookings) {
		
		LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        String nearestUpcomingBook = null;
        long minDays = Long.MAX_VALUE;

        for (String booking : bookings) {
            String[] parts = booking.split("#");
            String[] loadDate = parts[3].split("\\|");

            LocalDate bookingDate = LocalDate.parse(loadDate[0], formatter);
            long daysBetween = ChronoUnit.DAYS.between(today, bookingDate);

            // Update nearest booking if date is in the future and closer
            if (daysBetween >= 0 && daysBetween < minDays) {
                minDays = daysBetween;
                nearestUpcomingBook = booking;
            }
        }
        return nearestUpcomingBook;
	}
	
	
    // Saves a history entry to userHistory.txt.
	public boolean saveHistory(Pet pet, User user) {
		try {
			PrintWriter pw = new PrintWriter(new FileWriter(USER_HISTORY_FILE,true));
			pw.println(toFileString(pet, user));
			pw.close();
			return true;
		} catch (IOException e) {
			System.err.println("Error open history file: " + e.getMessage());
			return false;
		}
	}
	
	// Loads appointment history for a specific user from userHistory.txt.
	public ArrayList<String> loadAppHistory(User user) {
		File userFile = new File(USER_HISTORY_FILE);
		ArrayList<String> appointmentLines = new ArrayList<String>();

        try (Scanner inputFile = new Scanner(userFile)) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("#");
                if (parts.length != 7) continue;
                String[] userDetails = parts[1].split("\\|");
                if (userDetails.length < 3 || !user.getName().equals(userDetails[0])) {
                    continue;
                }
                appointmentLines.add(line);
            }
        }
        catch (FileNotFoundException e) {
        	System.err.println("User history file not found: " + e.getMessage());
        }
        return appointmentLines;
	}
	
	// Update history by rewriting userHistory.txt
	public void editHistory(ArrayList<String> line) {
		writeHistory(line);
	}
	
	// Write history lines to userHistory.txt
	private void writeHistory(ArrayList<String> lines){
		try {
			PrintWriter pw = new PrintWriter(USER_HISTORY_FILE);
			for (String line : lines) {
				pw.println(line);
			}
			pw.close();
		} catch (IOException e) {
			System.err.println("Error registering user: " + e.getMessage());
		}
	}
	
	// Generates a unique history ID by finding the maximum ID in userHistory.txt.
	public int generateHistoryID() {
		File userHistoryFile = new File(USER_HISTORY_FILE);
        int total = 0;
        
        if (!userHistoryFile.exists())
        	return 0;

        try (Scanner inputFile = new Scanner(userHistoryFile)) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("#");
                if (parts.length != 7) continue;
                String[] id = parts[0].split("\\|");
                if (Integer.parseInt(id[0]) >= total) {
                    total = Integer.parseInt(id[0]) + 1;
                }
            }
        } catch (FileNotFoundException e) {
        	System.err.println("User Appointment file not found: " + e.getMessage());
        }
        return total;
	}
}