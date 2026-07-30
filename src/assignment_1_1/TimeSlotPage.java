package assignment_1_1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.util.*;

public class TimeSlotPage implements ActionListener{
	private Appointment app;
	private Pet pet;
	private User user;
	
	private JFrame frame;
	private JLabel titleLabel;
    private JPanel selectionPanel;
    private JPanel titlePanel;
    private JPanel centerPanel;
    private JPanel buttonPanel;
    
    private JPanel datePanel;
    private JLabel dateLabel;
    
    private JRadioButton[] radoiButton;// Radio buttons for timeslot options
    private JButton cancelButton;
    private JButton backButton;
    private JButton nextButton;
    private ArrayList<TimeSlot> timeSlot;
    
    
    private JComboBox<LocalDate> dateComboBox; // Dropdown for date selection
    
    public TimeSlotPage(Pet pet,User user) {
    	this.user = user;
    	this.pet = pet;
    	this.app = pet.getAppointment();
    	
    	
    	frame = new JFrame("TimeSlot Selection");
    	
    	// Dropdown Date Setup
    	dateLabel = new JLabel("Choose a date:");
    	dateLabel.setFont(new Font(null,Font.BOLD, 17));
        dateComboBox = new JComboBox<>();
        LocalDate today = LocalDate.now();
        for (int i = 0; i < 14; i++) { // Next 14 days
            dateComboBox.addItem(today.plusDays(i));
        }
        dateComboBox.setFont(new Font(null,Font.BOLD, 17));
        dateComboBox.addActionListener(this);
        datePanel = new JPanel();
        datePanel.add(dateLabel);
        datePanel.add(dateComboBox);
        // Time Slot Options
    	selectionPanel = new JPanel();
        selectionPanel.setBorder(BorderFactory.createEmptyBorder(40, 10, 20, 10));
        
        
        app.setTimeSlot(app.getDate().getAvailableTimeSlots());
        timeSlot = app.getTimeSlot();
        
        radoiButton = new JRadioButton[timeSlot.size()];
        ButtonGroup grp = new ButtonGroup();
        
        for (int i = 0; i < timeSlot.size(); i++) {
            JPanel servicePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        	
            radoiButton[i] = new JRadioButton(timeSlot.get(i).getTimeRange());
            radoiButton[i].setFocusable(false);
            radoiButton[i].setPreferredSize(new Dimension(200, 25));
            radoiButton[i].setFont(new Font("SansSerif", Font.BOLD, 17));
            
            // Disable unavailable slots
            if (!timeSlot.get(i).getAvailable())
            	radoiButton[i].setEnabled(false);
            
            grp.add(radoiButton[i]);
            servicePanel.add(radoiButton[i]);
            
            selectionPanel.add(servicePanel);
            selectionPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 250, 5));
        }
        
        // Combine Dropdown Date + Slots
        centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(datePanel, BorderLayout.NORTH);
        centerPanel.add(selectionPanel, BorderLayout.CENTER);
        
        // Configure button panel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Horizontal gap 20, vertical gap 5
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
                BorderFactory.createEmptyBorder(10, 0, 10, 0)));
        
        cancelButton = new JButton("Cancel");
        backButton = new JButton("Back");
        nextButton = new JButton("Next");
        
        cancelButton.setFocusable(false);
        cancelButton.addActionListener(this);
        buttonPanel.add(cancelButton);
        
    	backButton.setFocusable(false);
        backButton.addActionListener(this);
        buttonPanel.add(backButton);
        
        cancelButton.setFocusable(false);
        cancelButton.addActionListener(this);
        buttonPanel.add(cancelButton);
        
        nextButton.setFocusable(false);
        nextButton.addActionListener(this);
        buttonPanel.add(nextButton);
        
        //Title
        titleLabel = new JLabel("Choose Your Time Slot");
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
        
        // Frame settings
        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER); 
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 650);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null); // Center window
        frame.setVisible(true);
    }

	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource() == dateComboBox) {
			LocalDate selectedDate = (LocalDate) dateComboBox.getSelectedItem();
			app.getDate().setDate(selectedDate);
			app.setTimeSlot(app.getDate().getAvailableTimeSlots());
			timeSlot = app.getTimeSlot();
			
			// Update buttons based on new availability
			for (int i = 0; i < timeSlot.size(); i++) {
				if (!timeSlot.get(i).getAvailable()) 
	            	radoiButton[i].setEnabled(false);
				else
					radoiButton[i].setEnabled(true);
			}
			
		}
		if (e.getSource() == backButton) {
			frame.dispose();
			new ServicesPage(pet,user);
        } 
		if (e.getSource() == cancelButton) {
    		frame.dispose();
			new WelcomePage(user);
        }
        else if (e.getSource() == nextButton) {
        	for (int i = 0; i < timeSlot.size(); i++) {
        		if (radoiButton[i].isSelected()) {
        			timeSlot.get(i).setChoosen(true);
        			frame.dispose();
        			new PaymentPage(pet,user);	
        			break;
        		}
        	}
        	
        }
	}
}