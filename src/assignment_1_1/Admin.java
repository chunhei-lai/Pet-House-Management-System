package assignment_1_1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Admin extends person{
	// Constants
    private static final String SERVICES_FILE = "services.txt";
    private static final String USER_FILE = "user.txt";
    private static final String USER_HISTORY_FILE = "userHistory.txt";
    private static final String ADMIN_ID = "admin123";
    private static final String ADMIN_PASSWORD = "00000000";

    // Instance
    private ArrayList<Service> services;
    private ArrayList<User> users;

    // Getters
    public ArrayList<Service> getServices() {
        return services;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    // Setters
    public void setServices(ArrayList<Service> services) {
        this.services = services;
    }

    public void setUsers(ArrayList<User> users) {
        this.users = users;
    }

    // Constructor
    public Admin(String username, String password) {
        super(username, password);
        this.services = new ArrayList<>();
        this.users = new ArrayList<>();
    }
    
	
    /*
	Authenticates the admin using hardcoded credentials.
	return true if credentials match, false otherwise.
	*/
    public boolean authenticate() {
        return matchUserId(ADMIN_ID) && matchPassword(ADMIN_PASSWORD);
    }
	
	
	// Loads services from services.txt file 
	public void loadServices() throws FileNotFoundException {
		services.clear();
        File serviceFile = new File(SERVICES_FILE);

        try (Scanner inputFile = new Scanner(serviceFile)) {
            while (inputFile.hasNextLine()) {
            	
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue; // Skip empty lines
                
                String[] parts = line.split("\\|"); // Split line by delimiter
                if (parts.length != 3) continue; // Skip invalid lines
                try {
                    double price = Double.parseDouble(parts[1]);
                    String description = parts[2].replace("\\n", "\n");
                    services.add(new Service(parts[0], price, description));
                } catch (NumberFormatException e) {
                    System.err.println("Invalid price format in service: " + line);
                }
            }
        } catch (FileNotFoundException e) {
        	System.err.println("Service file not found: " + e.getMessage());
        	throw e;
        }
	}
	
	// Updates the services list and saves to services.txt.
	public void editServices(ArrayList<Service> services) {
		setServices(services);
		writeServices();
	}
	
	// Writes services to services.txt, formatting descriptions
	public void writeServices(){
		try {
			PrintWriter writer = new PrintWriter(SERVICES_FILE);
			for (Service service : services) {
				String description = service.getDescription().replace("\n", "\\n").replace("\r", "");
				writer.println(service.getName() + "|" + service.getPrice() + "|" + description);
			}
			writer.close();
		} catch (IOException e) {
			System.err.println("Error registering user: " + e.getMessage());
		}
	}
	
	// Loads users from user.txt file
	public void loadUsers() throws FileNotFoundException {
		users.clear();
		File userFile = new File(USER_FILE);

        try (Scanner inputFile = new Scanner(userFile)) {
            while (inputFile.hasNextLine()) {
            	
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 4) continue;
                
            	users.add(new User(parts[0], parts[1], parts[2], parts[3]));
            }
        } catch (FileNotFoundException e) {
        	System.err.println("Service file not found: " + e.getMessage());
        	throw e;
        }
	}
	
	// Updates the users list and saves to user.txt.
	public void editUsers(ArrayList<User> users) {
		setUsers(users);
		writeUsers();
	}
	
	// Write USER to file 
	public void writeUsers(){
		try {
			PrintWriter pw = new PrintWriter(USER_FILE);
			for (User user : users) {
				pw.println(user.getName() + "|" + user.getPassword() + "|" + user.getEmail() + "|" + user.getPhone());
			}
			pw.close();
		} catch (IOException e) {
			System.err.println("Error registering user: " + e.getMessage());
		}
	}
	
	/**
    Loads and sorts user appointment history from userHistory.txt.
    return List of UserHistory objects, sorted by date.
    */
	public ArrayList<String> loadUserAppointment() {
		File userFile = new File(USER_HISTORY_FILE);
		ArrayList<String> lines = new ArrayList<String>();

        try (Scanner inputFile = new Scanner(userFile)) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("#");
                if (parts.length != 7) continue;
                lines.add(line);
            }
            // Sort appointments by date
            lines.sort(Comparator.comparing(s -> {
                String[] parts = s.split("#");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                return LocalDate.parse(parts[3].split("\\|")[0], formatter);
            }));
        }
        catch (FileNotFoundException e) {
        	System.err.println("User history file not found: " + e.getMessage());
        }
        
        return lines;
	}
	
	// Counts bookings for the current date
	public int upcomingBooking(ArrayList<String> bookings) {
		LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        int count = 0;
        for (String booking : bookings) {
            String[] parts = booking.split("#");
            String[] loadDate = parts[3].split("\\|");
            LocalDate bookingDate = LocalDate.parse(loadDate[0], formatter);
            if (bookingDate.equals(today)) {
                count++;
            }
        }
        return count;
	}
}