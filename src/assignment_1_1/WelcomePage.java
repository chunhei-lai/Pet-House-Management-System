package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import javax.swing.*;

public class WelcomePage implements ActionListener{
	
	private static final String SERVICES_FILE = "services.txt";
	
	private JFrame frame;
	private JTextArea welcomeText;
	private JPanel titlePanel;
	
	private JButton bookButton;
	private JButton petButton;
	private JButton userButton;
	private JButton historyButton;
	private JButton logOutButton;
	private JButton reviewButton;
	
	private JPanel wordPanel;
	private JPanel buttonPanel;
	private JLabel titleLabel;
	
	User user;
	
	public WelcomePage(User user){
		this.user = user;
		
		frame = new JFrame("Welcome "+ user.getName());
		
		bookButton = new JButton("Book Now");
		petButton = new JButton("Pet Details");
		userButton = new JButton("Profile");
		historyButton = new JButton("View Appointment");
		logOutButton = new JButton("Log Out");
		reviewButton = new JButton("Rate");
		
		// Load and format service descriptions from file
		File serFile = new File(SERVICES_FILE);
		String lines = "Our Services: \n\n";
		int count = 1;
		try (Scanner inputFile = new Scanner(serFile)) {
            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 3) continue;
                String description = parts[2].replace("\\n", "\n");
                
                lines += (count+ ": " + parts[0] + "\nPrice: " + description + "\n\n") ;
                count++;
            }
        }
        catch (FileNotFoundException e) {
        	System.err.println("User history file not found: " + e.getMessage());
        }
		
		// Configure text area to display services
		welcomeText = new JTextArea(lines);
		welcomeText.setBackground(new Color(238, 238, 238));
		welcomeText.setForeground(new Color(50, 50, 50));
		welcomeText.setFont(new Font("Dialog", Font.PLAIN,18));
		welcomeText.setEditable(false);
		welcomeText.setLineWrap(true);
		welcomeText.setWrapStyleWord(true);
		welcomeText.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
		
		wordPanel = new JPanel(new BorderLayout());
		wordPanel.add(new JScrollPane(welcomeText), BorderLayout.CENTER);
		
		 // Configure button panel
		buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Horizontal gap 20, vertical gap 5
		buttonPanel.setBackground(new Color(240, 240, 240));
		buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
                BorderFactory.createEmptyBorder(10, 0, 10, 0)));
		
        petButton.setFocusable(false);
        petButton.addActionListener(this);
        buttonPanel.add(petButton);
        
        userButton.setFocusable(false);
        userButton.addActionListener(this);
        buttonPanel.add(userButton);
        
        bookButton.setFont(new Font(null, Font.BOLD, 20));
        bookButton.setFocusable(false);
        bookButton.addActionListener(this);
        buttonPanel.add(bookButton);
        
        historyButton.setFocusable(false);
        historyButton.addActionListener(this);
        buttonPanel.add(historyButton);
        
        reviewButton.setFocusable(false);
        reviewButton.addActionListener(this);
        buttonPanel.add(reviewButton);
        
        logOutButton.setFocusable(false);
        logOutButton.addActionListener(this);
        
        
        //Title
        titleLabel = new JLabel("Welcome "+ user.getName());
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 27));
        titleLabel.setForeground(new Color(50, 50, 150));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setVerticalAlignment(JLabel.CENTER);
		titleLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(200, 200, 220)), // Bottom border
            BorderFactory.createEmptyBorder(15, 0, 15, 0) // Vertical padding
        ));
        titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(240, 240, 255)); // Light blue-gray background
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        titlePanel.add(logOutButton, BorderLayout.EAST);
        
        // Frame settings
        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(wordPanel, BorderLayout.CENTER); 
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 650);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null); // Center window
        frame.setVisible(true);
        
        // Display upcoming appointment notification if available
        ArrayList<String> booking = user.getHistory().loadAppHistory(user);
        String nearestUpcomingBook = user.getHistory().upcomingBooking(booking);
        if (!(nearestUpcomingBook == null)) {
        	String[] parts = nearestUpcomingBook.split("#");
            String[] loadDate = parts[3].split("\\|");
            String[] loadTimeSlot = parts[5].split("\\|");
        	JOptionPane.showMessageDialog(null,
        			"Friendly reminder: \nYour nearset pet’s appointment is on ["+ loadDate[0] + "] at [" + loadTimeSlot[0] + "].See you soon!",
                    "Booking Reminder",
                    JOptionPane.INFORMATION_MESSAGE);
        }
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == logOutButton) {
			int confirm = JOptionPane.showConfirmDialog(frame, "Are you sure you want to log out?",
                    "Confirm Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                frame.dispose();
                new UserLoginPage();
            }
		}
		if (e.getSource() == reviewButton) {
			frame.dispose();
			new RatingPage(user);
		}
		if(e.getSource() == historyButton) {
			frame.dispose();
			new HistoryPage(user);
		}
		if(e.getSource() == petButton) {
			frame.dispose();
			new PetDisplayPage(user);
		}
		else if (e.getSource() == bookButton) {
			frame.dispose();
			new PetSelectPage(user);
		}
		else if (e.getSource() == userButton) {
			frame.dispose();
			new UserProfilePage(user);
			
		}
			
		
	}

}
