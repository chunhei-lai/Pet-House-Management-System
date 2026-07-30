package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class AdminViewUser implements ActionListener{
	private JFrame frame;
    private JLabel titleLabel;
    private JPanel userPanel; // Main panel for pet display
    private JPanel buttonPanel; // Panel for buttons
    private JPanel messagePanel;
    private JPanel titlePanel;
    private JTextArea[] textAreas;
    private JCheckBox[] checkBoxes;
    private JButton backButton;
    private JButton deleteButton;
    
    private ArrayList<User> users;
    private Admin admin;
    
    public AdminViewUser(Admin admin) {
    	this.admin = admin;
    	
    	// Load users from Admin object
    	try {
            admin.loadUsers();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading services: " + e.getMessage());
            frame.dispose();
			new AdminPage(admin);
        }
	    users = admin.getUsers(); // Get users list
	    
	    // Configure user panel with vertical layout
	    userPanel = new JPanel();
	    userPanel.setLayout(new BoxLayout(userPanel, BoxLayout.Y_AXIS));
	    userPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
	    
	    // Handle case when no users are found
	    if (users.isEmpty()) {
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
	        textAreas[0].setText("No User Found");
	        
	        // panel to store the message
	        messagePanel = new JPanel(new BorderLayout());
	        messagePanel.setBackground(Color.WHITE);
	        messagePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
	        messagePanel.add(textAreas[0], BorderLayout.CENTER);
	        userPanel.add(messagePanel);
	        System.out.println("No User");
	    }
	    else {
	    	textAreas = new JTextArea[users.size()];
	    	checkBoxes = new JCheckBox[users.size()];
	    	
	    	// Create text areas and checkboxes for each user
		    for (int i = 0; i < users.size(); i++) {
		    	checkBoxes[i] = new JCheckBox();
		    	// Configure checkbox
	            checkBoxes[i].setFocusable(false);
	            checkBoxes[i].addActionListener(this);
		    	
	            // Configure text area style
		    	textAreas[i] = new JTextArea(1, 40);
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
		    	    "NAME: " + users.get(i).getName() +
		    	    "\nPASSWORD: " + users.get(i).getPassword() +
		    	    "\nEMAIL: " + users.get(i).getEmail() +
		    	    "\nPHONE: " + users.get(i).getPhone()
		    	);
		    	textAreas[i].setSize(500, Short.MAX_VALUE);
		    	textAreas[i].setPreferredSize(textAreas[i].getPreferredSize()); 

		    	// Create a card-like panel for each pet
		    	JPanel petCard = new JPanel();
		    	petCard.setBackground(new Color(238, 238, 238));
		    	petCard.setBorder(BorderFactory.createEmptyBorder(5, 5, 15, 5));
		    	petCard.add(checkBoxes[i]);
		    	petCard.add(textAreas[i]);
		    	petCard.setMaximumSize(petCard.getPreferredSize());

		    	userPanel.add(petCard); 
	            }
		    System.out.print("display User");
	    }
		    
	    // Configure button panel
	    buttonPanel = new JPanel();
	    buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Horizontal gap 20, vertical gap 5
	    buttonPanel.setBackground(new Color(240, 240, 240));
	    buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
                BorderFactory.createEmptyBorder(10, 0, 10, 0)));
        
	    backButton = new JButton("Back");
	    deleteButton = new JButton("Delete");
	    
        backButton.setFocusable(false);
        backButton.addActionListener(this);
        buttonPanel.add(backButton);
        
        deleteButton.setFocusable(false);
        deleteButton.addActionListener(this);
        buttonPanel.add(deleteButton);

        //Title
        titleLabel = new JLabel("All User");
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
        frame = new JFrame("Users Display");
        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(new JScrollPane(userPanel), BorderLayout.CENTER); 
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
    		new AdminPage(admin);
        } 
    	else if (e.getSource() == deleteButton) {
    		boolean isSelect = false;
        	for (int i = 0; i < users.size(); i++)
        		if (checkBoxes[i].isSelected()) {
        			// Confirm deletion
        			int confirm = JOptionPane.showConfirmDialog(frame, "Are you comfirm?",
                            "Confirm Payment", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
	        			users.remove(i);
	        			isSelect = true;
                    }
        		}
        	if (isSelect) {
        		admin.editUsers(users);
        		frame.dispose();
        		new AdminViewUser(admin);
        	}
        }
	}

}
