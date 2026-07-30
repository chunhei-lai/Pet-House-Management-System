package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class PetDisplayPage implements ActionListener{
	
	private JFrame frame;
    private JLabel titleLabel;
    private JPanel petPanel; // Main panel for pet display
    private JPanel buttonPanel; // Panel for buttons
    private JPanel messagePanel; // Panel for no pets message
    private JPanel titlePanel;
    private JTextArea[] textAreas; // Text areas for pet details
    private JRadioButton[] radoiButton; // Radio buttons for selecting pets
    private JButton backButton;
    private JButton addPetButton;
    private JButton editPetButton;
    
    private ArrayList<Pet> userPets;
    private User user;
    
    public PetDisplayPage(User user) {
    	this.user = user;
    	
    	// Load user's pets
        user.loadUserPets();
        userPets = user.getPet();
        
        // Configure pet panel with vertical layout
	    petPanel = new JPanel();
	    petPanel.setLayout(new BoxLayout(petPanel, BoxLayout.Y_AXIS));
	    petPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
	    
	    // Handle case when no pets are found
	    if (userPets.isEmpty()) {
	    	textAreas = new JTextArea[1];
	    	
	    	// Configure text area style
	    	textAreas[0] = new JTextArea(1, 40); 
	        textAreas[0].setBackground(new Color(238, 238, 238));
	        textAreas[0].setForeground(new Color(50, 50, 50));
	        textAreas[0].setFont(new Font("Monospaced", Font.PLAIN, 14));
	        textAreas[0].setEditable(false);
	        textAreas[0].setLineWrap(true);
	        textAreas[0].setWrapStyleWord(true);
	        textAreas[0].setFocusable(false);
	        textAreas[0].setBorder(BorderFactory.createCompoundBorder(
	                BorderFactory.createEmptyBorder(5, 5, 5, 5),
	                BorderFactory.createLineBorder(Color.LIGHT_GRAY)));
	      
	        //set text
	        textAreas[0].setText("No Pet Found");
	        
	        // panel to store the message
	        messagePanel = new JPanel(new BorderLayout());
	        messagePanel.setBackground(Color.WHITE);
	        messagePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
	        messagePanel.add(textAreas[0], BorderLayout.CENTER);
	        petPanel.add(messagePanel);
	        System.out.println("No Pet");
	    }
	    else {
	    	textAreas = new JTextArea[userPets.size()];
	    	radoiButton = new JRadioButton[userPets.size()];
	        ButtonGroup grp = new ButtonGroup();
	        
	        // Create text areas and radio buttons for each pe
		    for (int i = 0; i < userPets.size(); i++) {
		    	radoiButton[i] = new JRadioButton();
	            radoiButton[i].setFocusable(false);
	            radoiButton[i].setFont(new Font("SansSerif", Font.BOLD, 17));
	            grp.add(radoiButton[i]);
		    	
		    	// Configure text area style
		    	textAreas[i] = new JTextArea();
		    	textAreas[i].setBackground(new Color(238, 238, 238));
		    	textAreas[i].setForeground(new Color(50, 50, 50));
		    	textAreas[i].setFont(new Font("SansSerif", Font.BOLD, 14));
		    	textAreas[i].setFocusable(false);
		    	textAreas[i].setEditable(false);
		    	textAreas[i].setLineWrap(true);
		    	textAreas[i].setWrapStyleWord(true);
		    	textAreas[i].setBorder(BorderFactory.createCompoundBorder(
		    	    BorderFactory.createEmptyBorder(5, 5, 5, 5),
		    	    BorderFactory.createLineBorder(Color.LIGHT_GRAY)
		    	));
		    	textAreas[i].setText(
		    	    "NAME: " + userPets.get(i).getPetName() +
		    	    "\nWEIGHT: " + userPets.get(i).getWeight() +
		    	    "\nGENDER: " + userPets.get(i).getGender() +
		    	    "\nBREED: " + userPets.get(i).getBreed() +
		    	    "\nMEDICAL HISTORY: " + userPets.get(i).getMedicalHistory()
		    	);
		    	textAreas[i].setSize(500, Short.MAX_VALUE);
		    	textAreas[i].setPreferredSize(textAreas[i].getPreferredSize()); 

		    	// Create a card-like panel for each pet
		    	JPanel petCard = new JPanel();
		    	petCard.setBackground(new Color(238, 238, 238));
		    	petCard.setBorder(BorderFactory.createEmptyBorder(5, 5, 15, 5));
		    	petCard.add(radoiButton[i]);
		    	petCard.add(textAreas[i]);
		    	petCard.setMaximumSize(petCard.getPreferredSize());

		    	petPanel.add(petCard); 
	            }
		    System.out.print("display pet");
	    	
	    }
	    
	    // Configure button panel
	    buttonPanel = new JPanel();
	    buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Horizontal gap 20, vertical gap 5
	    buttonPanel.setBackground(new Color(240, 240, 240));
	    buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
                BorderFactory.createEmptyBorder(10, 0, 10, 0)));
        
	    backButton = new JButton("Back");
	    addPetButton = new JButton("Add Pet");
	    editPetButton = new JButton("Edit Detail");
	    
        backButton.setFocusable(false);
        backButton.addActionListener(this);
        buttonPanel.add(backButton);
        
        addPetButton.setFocusable(false);
        addPetButton.addActionListener(this);
        buttonPanel.add(addPetButton);
        
        editPetButton.setFocusable(false);
        editPetButton.addActionListener(this);
        buttonPanel.add(editPetButton);

        
        //Title
        titleLabel = new JLabel("Your Pet(s)");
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
        frame = new JFrame("Pets Display");
        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(new JScrollPane(petPanel), BorderLayout.CENTER); 
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 650);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null); // Center window
        frame.setVisible(true);
        
    }

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == backButton) {
			frame.dispose();
			new WelcomePage(user);
        } 
    	else if (e.getSource() == addPetButton) {
        	frame.dispose();
        	new PetRegisterPage(user);
        }
    	else if (e.getSource() == editPetButton) {
    		for (int i = 0; i < userPets.size(); i++) {
        		if (radoiButton[i].isSelected()) {
        			frame.dispose();
        			new PetProfilePage(userPets.get(i).getPetId(),user);	
        			break;
        		}
        	}
        }
	}
}