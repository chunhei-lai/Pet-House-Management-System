package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.*;


public class AdminPage implements ActionListener{
	
	private JFrame frame;
    private JTextArea[] textAreas;
    private JButton servButton;
    private JButton reviewButton;
    private JButton userButton;
    private JButton logOutButton;
    private JPanel appointmentPanel;
    private JPanel todayAppointmentPanel;
    private JPanel upcomingAppointmentPanel;
    private JPanel pastAppointmentPanel;
    private JPanel buttonPanel;
    private JLabel titleLabel;
	
    private Admin admin;
    private ArrayList<String> lines;
	
	public AdminPage(Admin admin) {
		this.admin = admin;
		// Load user appointments
		try {
			lines = admin.loadUserAppointment();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading appointment history: " + e.getMessage());
            lines = new ArrayList<>();
        }
		
		frame = new JFrame("Welcome " + admin.getName());
		// Configure main appointment panel with vertical layout
        appointmentPanel = new JPanel();
		appointmentPanel.setLayout(new BoxLayout(appointmentPanel, BoxLayout.Y_AXIS));
		appointmentPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		// Configure panel for today's appointments
		todayAppointmentPanel = new JPanel();
		todayAppointmentPanel.setLayout(new BoxLayout(todayAppointmentPanel, BoxLayout.Y_AXIS));
		todayAppointmentPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
		todayAppointmentPanel.setBorder(BorderFactory.createTitledBorder("Today Appointment"));
		
		// Configure panel for upcoming appointments
		upcomingAppointmentPanel = new JPanel();
		upcomingAppointmentPanel.setLayout(new BoxLayout(upcomingAppointmentPanel, BoxLayout.Y_AXIS));
		upcomingAppointmentPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
		upcomingAppointmentPanel.setBorder(BorderFactory.createTitledBorder("Upcoming Appointment"));
		
		// Configure panel for past appointments
		pastAppointmentPanel = new JPanel();
		pastAppointmentPanel.setLayout(new BoxLayout(pastAppointmentPanel, BoxLayout.Y_AXIS));
		pastAppointmentPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        pastAppointmentPanel.setBorder(BorderFactory.createTitledBorder("Past Appointment"));
		
        // Display appointments or "No appointments" message
        if (lines.isEmpty()) {
	    	textAreas = new JTextArea[1];
	    	
	    	// Configure text area style
	    	textAreas[0] = new JTextArea(1, 40); 
	        textAreas[0].setBackground(new Color(238, 238, 238));
	        textAreas[0].setForeground(new Color(50, 50, 50));
	        textAreas[0].setFont(new Font("DialogInput", Font.PLAIN, 14));
	        textAreas[0].setEditable(false);
	        textAreas[0].setLineWrap(true);
	        textAreas[0].setWrapStyleWord(true);
	        textAreas[0].setFocusable(false);
	        textAreas[0].setBorder(BorderFactory.createCompoundBorder(
	                BorderFactory.createEmptyBorder(5, 5, 5, 5),
	                BorderFactory.createLineBorder(Color.LIGHT_GRAY)));
	        textAreas[0].setText("No appointment Found");
	        
	        // Panel to store the message
	        JPanel messagePanel = new JPanel(new BorderLayout());
	        messagePanel.setBackground(Color.WHITE);
	        messagePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
	        messagePanel.add(textAreas[0], BorderLayout.CENTER);
	        upcomingAppointmentPanel.add(messagePanel);
	        System.out.println("No Appointment");
	    }
        else {
        	textAreas = new JTextArea[lines.size()];
        	// Process each appointment
	        for (int i = 0; i < lines.size(); i++) {
	        	String[] parts = lines.get(i).split("#");
	    		String[] loadUser = parts[1].split("\\|");
	            String[] loadPet = parts[2].split("\\|");
	            String[] loadDate = parts[3].split("\\|");
	            String[] loadServ = parts[4].split("\\|");
	            String[] loadTime = parts[5].split("\\|");
	            String[] loadpay = parts[6].split("\\|");
	        	System.out.println(parts[6]);
	        	
	        	// Build appointment details string
                String str = "\rUser Name: " + loadUser[0];
                str += "\n\rPet Name: " + loadPet[1];
                str += "\n\rService: \n";
                for (int i1 = 0; i1 < loadServ.length; i1++) {
                    str += ("  - " + loadServ[i1] + "\n");
                }
                str += "Date: " + loadDate[0];
                str += "\n\rTime Slot: ";
                for (int i2 = 0; i2 < loadTime.length; i2++) {
                    str += (loadTime[0] + "\n");
                }
                str += String.format("\rPrice: RM %-10.2f", Double.parseDouble(loadpay[2]));
                str += "\n(Pay by " + loadpay[3] + ")";
	    				
                // Configure text area for appointment details
	        	textAreas[i] = new JTextArea();
	        	textAreas[i].setBackground(new Color(238, 238, 238));
	            textAreas[i].setText(str);
	            textAreas[i].setFont(new Font("DialogInput", Font.PLAIN, 14));
	            textAreas[i].setFocusable(false);
	            textAreas[i].setEditable(false);
	            textAreas[i].setLineWrap(true);
	            textAreas[i].setWrapStyleWord(true);
	            textAreas[i].setBorder(BorderFactory.createCompoundBorder(
						 BorderFactory.createEmptyBorder(5, 5, 5, 5),
						 BorderFactory.createLineBorder(Color.LIGHT_GRAY)));
	            
	            textAreas[i].setSize(500, Short.MAX_VALUE); 
		    	textAreas[i].setPreferredSize(textAreas[i].getPreferredSize());
				 
		    	// Add text area to panel
		    	JPanel servicePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
	            servicePanel.add(textAreas[i]); 
	            servicePanel.setMaximumSize(servicePanel.getPreferredSize()); 
	            
	            // Categorize appointment by date
	            LocalDate today = LocalDate.now();
	            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	            LocalDate appDate = LocalDate.parse(loadDate[0], formatter);
	            if (appDate.isEqual(today)) {
	            	todayAppointmentPanel.add(servicePanel);
	            }
	            else if (appDate.isAfter(today)) {
	            	upcomingAppointmentPanel.add(servicePanel);
	            }
	            else
	            	pastAppointmentPanel.add(servicePanel);
	        }
        }
        // Add all appointment panels to main panel
        appointmentPanel.add(todayAppointmentPanel);
        appointmentPanel.add(upcomingAppointmentPanel);
        appointmentPanel.add(pastAppointmentPanel);
        
        
        // Configure button panel
		buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Horizontal gap 20, vertical gap 5
		buttonPanel.setBackground(new Color(240, 240, 240));
		buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
                BorderFactory.createEmptyBorder(10, 0, 10, 0)));
		
		servButton = new JButton("Service Edit");
		reviewButton = new JButton("View Review");
        userButton = new JButton("View Users");
        logOutButton = new JButton("Log Out");
		
		servButton.setFocusable(false);
		servButton.addActionListener(this);
        buttonPanel.add(servButton);
        
        userButton.setFocusable(false);
        userButton.addActionListener(this);
        buttonPanel.add(userButton);
        
        reviewButton.setFocusable(false);
        reviewButton.addActionListener(this);
        buttonPanel.add(reviewButton);
        
        // Title setup
        titleLabel = new JLabel("Welcome " + admin.getName());
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 27));
        titleLabel.setForeground(new Color(50, 50, 150));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(200, 200, 220)),
                BorderFactory.createEmptyBorder(15, 0, 15, 0)));
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(240, 240, 255));
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        
        logOutButton.setFocusable(false);
        logOutButton.addActionListener(this);
        titlePanel.add(logOutButton, BorderLayout.EAST);
        
        
        // Frame setup
        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(new JScrollPane(appointmentPanel), BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 650);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
		
        // Display reminder for today's bookings
        ArrayList<String> booking = admin.loadUserAppointment();
        int bookingNum = admin.upcomingBooking(booking);
        if (!(bookingNum == 0)) {
        	JOptionPane.showMessageDialog(null,
        			"Friendly reminder: \nYou have "+ bookingNum + " appointments today." ,
                    "Booking Reminder",
                    JOptionPane.INFORMATION_MESSAGE);
        }
        
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == servButton) {
			frame.dispose();
			new AdminServicesPage(admin);
		}
		if (e.getSource() == userButton) {
			frame.dispose();
			new AdminViewUser(admin);
		}
		if (e.getSource() == reviewButton) {
			frame.dispose();
			new AdminViewReview(admin);
		}
		if (e.getSource() == logOutButton) {
			int confirm = JOptionPane.showConfirmDialog(frame, "Are you sure you want to log out?",
                    "Confirm Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                frame.dispose();
                new UserLoginPage();
            }
		}
		
	}

}
