package assignment_1_1;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class User extends person{
	// Constants
	private final String USER_FILE = "user.txt";
	private final String USER_PET_FILE = "userPet.txt";
	private final String PET_FILE = "pet.txt";
	private final String ADMIN_ID = "admin123"; // Admin user ID
	
	// Instance Variable
	private String email;
	private String phone;
	private ArrayList<Pet> pet;
	private History history;
	
	// Getter
	public String getEmail() {
		return email;
	}
	public String getPhone() {
		return phone;
	}
	public ArrayList<Pet> getPet(){
		return pet;
	}
	public History getHistory() {
		return history;
	}
	
	// Setter
	public void setEmail(String theEmail) {
		email = theEmail;
	}
	public void setPhone(String thePhone) {
		phone = thePhone;
	}
	public void setPet(ArrayList<Pet> pet) {
		this.pet = pet;
	}
	public void setHistory(History history) {
		this.history = history;
	}
	
	// constructor with 4 parameters
	public User(String newusername, String newpassword, String newemail, String newphone) {
		super(newusername, newpassword);
		email = newemail;
		phone = newphone;
		this.pet = new ArrayList<>();
		this.history = new History();		
	}
	
	// constructor with 2 parameters
	public User(String username, String password) {
		this(username, password, null, null);
	}
	// constructor with 1 parameters
	public User(String username) {
		this(username, null, null, null);
	}
	
	
	// =========== User Account Methods ==========
	// Search duplicate user name (true - duplicate)
	public boolean duplicateName() {
		if (matchUserId(ADMIN_ID)) return true;
		
		File userFile = new File(USER_FILE);
        
        try (Scanner inputFile = new Scanner(userFile)) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 4) continue;
                
                if (matchUserId(parts[0])) 
                	return true;
            }
        }
        catch (FileNotFoundException e) {
        	System.err.println("User file not found: " + e.getMessage());
        	return false;
        }
        return false;
	}
	
	// Authenticates user against stored credentials
	// return User object if authenticated,otherwise null 
	public User authenticate(){
		File userFile = new File(USER_FILE);

        // Try to read the file
        try (Scanner inputFile = new Scanner(userFile)) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 4) continue;
                
                if (matchUserId(parts[0]) && matchPassword(parts[1]))
                	return new User(parts[0], parts[1], parts[2], parts[3]);
            }
        }
        catch (FileNotFoundException e) {
        	System.err.println("User file not found: " + e.getMessage());
        }
        return null;
	}
	
	// Registers a new user by saving to file
	public boolean userRegister(){
		try {
			PrintWriter pw = new PrintWriter(new FileWriter(USER_FILE,true));
			pw.println(this.getName() + "|" + this.getPassword() + "|" + this.getEmail() + "|" + this.getPhone());
			pw.close();
			return true;
		} catch (IOException e) {
			System.err.println("Error registering user: " + e.getMessage());
			return false;
		}
	}
	
	// Gets the line index of this user in the user file (use for modify user detail)
	public int getIndexOfUser() {
		File userFile = new File(USER_FILE);
		int index = 0;

        // Try to read the file
        try (Scanner inputFile = new Scanner(userFile)) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 4) continue;
                
                if (matchUserId(parts[0]) && matchPassword(parts[1])) return index;
                else index += 1;
            }
        }
        catch (FileNotFoundException e) {
        	System.err.println("User file not found: " + e.getMessage());
        }
        return index--;
	}
	
	// Update new user detail to user.txt (using index of user above)
	public void updateUserInfo(int indexOfUser) {
		ArrayList<String> lines = new ArrayList<>();
		File userFile = new File(USER_FILE);

        // Try to read the user.txt to String Array
        try (Scanner inputFile = new Scanner(userFile)) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 4) continue;
                
                lines.add(line);
            }
        }
        catch (FileNotFoundException e) {
        	System.err.println("User file not found: " + e.getMessage());
        }
        
        // change the specific line in the string array
        if (indexOfUser >= 0 && indexOfUser < lines.size())
            lines.set(indexOfUser, this.getName() + "|" + this.getPassword() + "|" + this.getEmail() + "|" + this.getPhone());
        else System.out.println("Invalid line number!");
        
        // Rewrite the user.txt (using the modified string array)
        try (PrintWriter pw = new PrintWriter(USER_FILE)) {
			for (String l : lines)
                pw.println(l);
			pw.close();
		} catch (IOException e) {
			System.err.println("Error rewriting user: " + e.getMessage());
		}
	}
	
	
	
	// --------------- Pet-Related Methods ---------------
	
	// save user name & petId to userPet.txt (use to read pet that belong to User)
	public boolean saveUserPet(String petId) {
		try {
			PrintWriter pw = new PrintWriter(new FileWriter(USER_PET_FILE,true));
			pw.println(this.getName() + "|" + petId);
			pw.close();
			return true;
		} catch (IOException e) {
			return false;
		}
	}
	
	
	// Loads all pets belonging to this user
	public void loadUserPets() {
		pet.clear();
		ArrayList<String> petIds = getUserPetID();
		
		File petFile = new File(PET_FILE);

        try (Scanner inputFile = new Scanner(petFile)) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 6) continue;
                
                if (petIds.contains(parts[0])) {
                	Pet pets = new Pet(parts[1],Double.parseDouble(parts[2]),parts[3],parts[4],parts[5]);
                	pets.setPetId(parts[0]);
                	pet.add(pets);
                }
            }
        } catch (FileNotFoundException e) {
        	System.err.println("Pet file not found: " + e.getMessage());
        }
	}
	

	// Gets list of pet IDs belonging to this user
	public ArrayList<String> getUserPetID() {
		ArrayList<String> petID = new ArrayList<String>();
		
        // Try to read the file
        try (Scanner inputFile = new Scanner(new File(USER_PET_FILE))) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 2) continue;
                
                if (super.getName().equals(parts[0]))
                	petID.add(parts[1]);
            }
        } catch (FileNotFoundException e) {
        	System.err.println("User pet file not found: " + e.getMessage());
        }
        return petID;
	}
	
	// =============  used for pet update ======================
	// load the ALL pet to the user's PET LIST
	public void loadAllUserPets() {
		pet.clear();
		
		File petFile = new File(PET_FILE);

        // Try to read the file
        try (Scanner inputFile = new Scanner(petFile)) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 6) continue;
                
            	Pet pets = new Pet(parts[1],Double.parseDouble(parts[2]),parts[3],parts[4],parts[5]);
            	pets.setPetId(parts[0]);
            	pet.add(pets);
                
            }
        } catch (FileNotFoundException e) {
        	System.err.println("Pet file not found: " + e.getMessage());
        }
	}
	
	// Updates the pets list and saves to pet.txt.
	public void editPets(ArrayList<Pet> pets) {
		setPet(pets);
		writePets();
	}
	
	// Write PET to file 
	public void writePets(){
		try {
			PrintWriter pw = new PrintWriter(PET_FILE);
			for (Pet pets : pet) {
				pw.println(pets.getPetId() + "|" + pets.getPetName() + "|" + pets.getWeight() + "|" + pets.getGender() + "|" + pets.getBreed() + "|" + pets.getMedicalHistory());
			}
			pw.close();
		} catch (IOException e) {
			System.err.println("Error registering user: " + e.getMessage());
		}
	}
	
	
}
