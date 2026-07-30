package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class HistoryPage implements ActionListener{
	
	private User user;
	private ArrayList<String> history;
	
	private JFrame frame;
    private JPanel historyPanel; 
    private JPanel buttonPanel;
    private JPanel messagePanel;
    private JButton backButton;
    private JButton deleteButton;
    private JTextArea[] textAreas;
    private JRadioButton[] radoiButton;
    private JPanel todayAppointmentPanel;
    private JPanel upcomingAppointmentPanel;
    private JPanel pastAppointmentPanel;


	public HistoryPage(User user){
		this.user = user;
		history = user.getHistory().loadAppHistory(user);
		
		frame = new JFrame("Appointment");
        
        // Configure main history panel with vertical layout
        historyPanel = new JPanel();
        historyPanel.setLayout(new BoxLayout(historyPanel, BoxLayout.Y_AXIS));
        historyPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Configure panel for today's appointments
        todayAppointmentPanel = new JPanel();
        todayAppointmentPanel.setLayout(new BoxLayout(todayAppointmentPanel, BoxLayout.Y_AXIS));
        todayAppointmentPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        todayAppointmentPanel.setBorder(BorderFactory.createTitledBorder("Today's Appointment"));
        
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
        
        // Handle case when no history is found
        if (history.isEmpty()) {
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
	      
	        //set text
	        textAreas[0].setText("No History Found");
	        
	        // panel to store the message
	        messagePanel = new JPanel(new BorderLayout());
	        messagePanel.setBackground(Color.WHITE);
	        messagePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
	        messagePanel.add(textAreas[0], BorderLayout.CENTER);
	        historyPanel.add(messagePanel);
	        System.out.println("No Pet");
	    }
        else {
        	textAreas = new JTextArea[history.size()];
        	radoiButton = new JRadioButton[history.size()];
	        ButtonGroup grp = new ButtonGroup();
	        
	        // Process each history entry
	        for (int i = 0; i < history.size(); i++) {
	        	String[] parts = history.get(i).split("#");
	            String[] loadPet = parts[2].split("\\|");
	            String[] loadDate = parts[3].split("\\|");
	            String[] loadServ = parts[4].split("\\|");
	            String[] loadTime = parts[5].split("\\|");
	            String[] loadpay = parts[6].split("\\|");
	        	
	         // Build appointment details string
                String str = "\rPet Name: " + loadPet[1]; // Pet name
                str += "\n\rService: \n";
                for (int i1 = 0; i1 < loadServ.length; i1++) {
                    str += ("  - " + loadServ[i1] + "\n"); // Services
                }
                str += "Date: " + loadDate[0]; // Date
                str += "\n\rTime Slot: ";
                for (int i2 = 0; i2 < loadTime.length; i2++) {
                    str += (loadTime[0] + "\n"); // Time slot
                }
                str += String.format("\rPrice: RM %-10.2f", Double.parseDouble(loadpay[2])); // Price
	    		
                // Configure radio button
	    		radoiButton[i] = new JRadioButton();
	            radoiButton[i].setFocusable(false);
	            radoiButton[i].setFont(new Font("SansSerif", Font.BOLD, 17));
	            grp.add(radoiButton[i]);
		    	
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
				 
		    	
		    	// Categorize appointment by date
	            LocalDate today = LocalDate.now();
	            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	            LocalDate appDate = LocalDate.parse(loadDate[0], formatter);
	            // Create panel for each appointment
	            JPanel servicePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		    	servicePanel.add(radoiButton[i]);
            	servicePanel.add(textAreas[i]); 
	            servicePanel.setMaximumSize(servicePanel.getPreferredSize()); 
	            if (appDate.isEqual(today)) {
	            	todayAppointmentPanel.add(servicePanel);
	            }
	            else if (appDate.isAfter(today)) {
	            	upcomingAppointmentPanel.add(servicePanel);
	            }
	            else {
	            	radoiButton[i].setEnabled(false);// Disable radio button for past appointments
	            	pastAppointmentPanel.add(servicePanel);
	            }
	            	
	           
	        }
        }
        // Add all appointment panels to main history panel
        historyPanel.add(todayAppointmentPanel);
        historyPanel.add(upcomingAppointmentPanel);
        historyPanel.add(pastAppointmentPanel);
        frame.add(new JScrollPane(historyPanel), BorderLayout.CENTER);
        
        // Configure button panel
	    buttonPanel = new JPanel();
	    buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Horizontal gap 20, vertical gap 5
	    buttonPanel.setBackground(new Color(240, 240, 240));
	    buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
                BorderFactory.createEmptyBorder(10, 0, 10, 0)));
        
	    backButton = new JButton("Back");
        backButton.setFocusable(false);
        backButton.addActionListener(this);
        buttonPanel.add(backButton);
        
        deleteButton = new JButton("Cancel Booking");
        deleteButton.setFocusable(false);
        deleteButton.addActionListener(this);
        buttonPanel.add(deleteButton);
        
        // Frame settings
        frame.add(buttonPanel, BorderLayout.SOUTH); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 650);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == backButton) {
			frame.dispose();
			new WelcomePage(user);
		}
		if (e.getSource() == deleteButton) {
			boolean seleted = false; 
			for (int i = 0; i < history.size(); i++) {
            	if (radoiButton[i].isSelected()) {
            		seleted = true;
            		// Confirm deletion
            		int confirm = JOptionPane.showConfirmDialog(frame, "Are you sure you want to delete?","Confirm Delete", JOptionPane.YES_NO_OPTION);
        	        if (confirm == JOptionPane.YES_OPTION) {
						history.remove(i);
						user.getHistory().editHistory(history);
	        			
	        			frame.dispose();
	        			new HistoryPage(user);	// Refresh page
	        			
	        			return;
        	        }
				}
            }
			// Show error if no appointment is selected
			if (!seleted) {
				JOptionPane.showMessageDialog(null, "Select one appointment to CANCEL an appointment", "Error", JOptionPane.INFORMATION_MESSAGE);
			}
		}
	}
}
