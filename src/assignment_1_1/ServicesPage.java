package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class ServicesPage implements ActionListener {
	
	
    private JFrame frame;
    private JLabel titleLabel;
    private JPanel mainPanel; // Main panel for services
    private JPanel buttonPanel; // Panel for buttons
    private JPanel titlePanel; // Panel to hold title label
    private JCheckBox[] checkBoxes; // Array of checkboxes for services
    private JTextArea[] textAreas; // Array of descriptions for each service
    private JButton cancelButton;
    private JButton backButton;
    private JButton resetButton;
    private JButton nextButton;
    
    private ArrayList<Service> ser;
    private Pet pet;
    private User user;
    private Appointment app;
    private ArrayList<String> fullServices; // List of services included in "Full Grooming"

    public ServicesPage(Pet pet,User user) {
    	this.pet = pet;
    	this.user = user;
    	
    	// Full grooming includes the following services
    	fullServices = new ArrayList<String>();
    	fullServices.add("Nail Trim");
    	fullServices.add("Paws Shaving");
		fullServices.add("Sanitary Clipping");
		fullServices.add("Ear Cleaning");
		fullServices.add("Anal Gland Secretion");
		fullServices.add("Teeth Brushing");
		fullServices.add("Full Body Hair Trimming");
		fullServices.add("Styling");
    	
        frame = new JFrame("Services Selection");
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setAlignmentX(Component.LEFT_ALIGNMENT);        
        
        
        // Get services from the pet's appointment
        app = pet.getAppointment();
        ser = app.getServices();
        
        checkBoxes = new JCheckBox[ser.size()];
        textAreas = new JTextArea[ser.size()];
        
        for (int i = 0; i < ser.size(); i++) {
            checkBoxes[i] = new JCheckBox(ser.get(i).getName());
            textAreas[i] = new JTextArea(1, 40); 
            
            // Configure checkbox
            checkBoxes[i].setFocusable(false);
            checkBoxes[i].setPreferredSize(new Dimension(200, 25));
            checkBoxes[i].setFont(new Font("SansSerif", Font.BOLD, 17));
            checkBoxes[i].addActionListener(this);
            
            // Configure text area
            textAreas[i].setBackground(new Color(238, 238, 238));
            textAreas[i].setText(insertNewlines(ser.get(i).getDescription(), 40));
            textAreas[i].setFont(new Font("Monospaced", Font.PLAIN, 14));
            textAreas[i].setFocusable(false);
            textAreas[i].setEditable(false);
            textAreas[i].setLineWrap(true);
            textAreas[i].setWrapStyleWord(true);
            textAreas[i].setSize(365, Short.MAX_VALUE); 
	    	textAreas[i].setPreferredSize(textAreas[i].getPreferredSize()); 
			 
            // Add components to service panel
	    	JPanel servicePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            servicePanel.add(checkBoxes[i]);
            servicePanel.add(textAreas[i]); 
            servicePanel.setPreferredSize(servicePanel.getPreferredSize());
            servicePanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
            
            mainPanel.add(servicePanel);
        }
        
        // Configure button panel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Horizontal gap 20, vertical gap 5
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
                BorderFactory.createEmptyBorder(10, 0, 10, 0)));
        
        cancelButton = new JButton("Cancel");
        backButton = new JButton("Back");
        resetButton = new JButton("Reset");
        nextButton = new JButton("Next");
        
        backButton.setFocusable(false);
        backButton.addActionListener(this);
        buttonPanel.add(backButton);
        
        cancelButton.setFocusable(false);
        cancelButton.addActionListener(this);
        buttonPanel.add(cancelButton);
        
        resetButton.setFocusable(false);
        resetButton.addActionListener(this);
        buttonPanel.add(resetButton);
        
        nextButton.setFocusable(false);
        nextButton.addActionListener(this);
        buttonPanel.add(nextButton);
        
        //Title
        titleLabel = new JLabel("Choose Services");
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
        frame.add(new JScrollPane(mainPanel), BorderLayout.CENTER); 
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 650);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null); // Center window
        frame.setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
    	// if "Full Grooming" is selected, disable related checkboxes
    	 for (int i = 0; i < checkBoxes.length; i++) {
    	        if (checkBoxes[i] == e.getSource()) {
    	            if (ser.get(i).getName().equalsIgnoreCase("Full Grooming")) {
    	                boolean isSelected = checkBoxes[i].isSelected();

    	                for (int j = 0; j < checkBoxes.length; j++) {
    	                    String type = ser.get(j).getName();

    	                    // Only disable checkboxes that are part of Full  
    	                    if (!type.equalsIgnoreCase("Full Grooming") && fullServices.contains(type)) {
    	                        checkBoxes[j].setEnabled(!isSelected);
    	                        if (isSelected) checkBoxes[j].setSelected(false); // optional: uncheck them
    	                    }
    	                }
    	            }
    	        }
    	    }

    	if (e.getSource() == backButton) {
    		frame.dispose();
			new PetSelectPage(user);
        } 
    	if (e.getSource() == cancelButton) {
    		frame.dispose();
			new WelcomePage(user);
        }
    	else if (e.getSource() == resetButton) {
        	for (int i = 0; i < ser.size(); i++)
        		checkBoxes[i].setSelected(false);
        } 
        else if (e.getSource() == nextButton) {
        	boolean isSelect = false;
        	for (int i = 0; i < ser.size(); i++)
        		if (checkBoxes[i].isSelected()) {
        			ser.get(i).setChoosen(true);
        			isSelect = true;
        		}
        	if (isSelect) {
        		frame.dispose();
        		new TimeSlotPage(pet,user);
        	}
        	
        }
    }
    
    // Helper method to insert newlines in text for better formatting
    private String insertNewlines(String text, int lineLength) {
        StringBuilder sb = new StringBuilder();
        String[] words = text.split(" ");
        int currentLineLength = 0;

        for (String word : words) {
            if (currentLineLength + word.length() > lineLength) {
                sb.append('\n');
                currentLineLength = 0;
            } else if (currentLineLength > 0) {
                sb.append(' ');
                currentLineLength += 1;
            }

            sb.append(word);
            currentLineLength += word.length();
        }
        return sb.toString();
    }
}