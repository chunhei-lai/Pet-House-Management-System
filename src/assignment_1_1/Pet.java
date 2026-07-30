package assignment_1_1;

import java.io.*;
import java.util.*;

public class Pet {
	
	// Constants
	private final String PET_FILE = "pet.txt";
	
	// Instance Variable
	private String petId;
	private String petName;
	private double weight;
	private String gender;
	private String breed;
	private String medicalHistory;
	private Appointment appointment;
	
	// Getter
	public String getPetId() {
		return petId;
	}
	public String getPetName() {
		return petName;
	}
	public double getWeight() {
		return weight;
	}
	public String getGender() {
		return gender;
	}
	public String getBreed() {
		return breed;
	}
	public String getMedicalHistory() {
		return medicalHistory;
	}
	public Appointment getAppointment() {
		return appointment;
	}
	
	// Mutator
	public void setPetId(String petId) {
		this.petId = petId;
	}
	public void setPetName(String petName) {
		this.petName = petName;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public void setBreed(String breed) {
		this.breed = breed;
	}
	public void setMedicalHistory(String medicalHistory) {
		this.medicalHistory = medicalHistory;
	}
	public void setAppointment(Appointment appointment) {
		this.appointment = appointment;
	}
	
	// Constructors
	public Pet(String petName, double weight, String gender, String breed, String medicalHistory) {
		this.petId = null;
		this.petName = petName;
		this.weight = weight;
		this.gender = gender;
		this.breed = breed;
		this.medicalHistory = medicalHistory;
		this.appointment = new Appointment();
	}
	
	// Save Pet detail to pet.txt (used for pet register)
	public boolean saveToFile() {
		if (petId == null) 
			return false;
		
		try (PrintWriter writer = new PrintWriter(new FileWriter(PET_FILE, true))) {
			writer.println(petId + "|" + petName + "|" + weight + "|" + gender + "|" + breed + "|" + medicalHistory);
			return true;
		} catch(IOException e) {
			System.err.println("Error saving pet to file: " + e.getMessage());
			return false;
		}
	}
	
	// Generate a unique pet ID based on the total number of registered pets
	public int generatePetID() {
		File petFile = new File(PET_FILE);
        int total = 0;
       
        if (!petFile.exists()) 
        	return 0;

        // Sum up all the pet
        try (Scanner inputFile = new Scanner(petFile)) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 6) continue;
                
                if (Integer.parseInt(parts[0]) >= total) {
                    total = Integer.parseInt(parts[0])+1;
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error reading pet file: " + e.getMessage());
        }
        return total;
	}
}
