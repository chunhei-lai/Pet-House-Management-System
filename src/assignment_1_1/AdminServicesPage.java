package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class AdminServicesPage implements ActionListener{
	private JFrame frame;
	private JLabel titleLabel;
	
	private JButton backButton;
	private JButton addButton;
	private JButton deleteButton;
	private JPanel buttonPanel; // Panel for buttons
	
	private JPanel titlePanel;
	private JPanel servicespanel; // Main panel for services
    private JCheckBox[] checkBoxes;
    private JTextArea[] textAreas;
    
    private ArrayList<Service> ser;
    private Admin admin;
    
	public AdminServicesPage(Admin admin) {
		this.admin = admin;
		// Load services from Admin object
		try {
            admin.loadServices();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading services: " + e.getMessage());
            frame.dispose();
			new AdminPage(admin);
        }
		ser = admin.getServices(); // Get services list
		// Handle null services list
		if (ser == null) {
            JOptionPane.showMessageDialog(null, "Services initialization error");
            frame.dispose();
			new AdminPage(admin);
        }
		
		frame = new JFrame("Services Edit");
		servicespanel = new JPanel();
		checkBoxes = new JCheckBox[ser.size()];
        textAreas = new JTextArea[ser.size()];
        
        // Configure services panel with vertical layout
        servicespanel.setLayout(new BoxLayout(servicespanel, BoxLayout.Y_AXIS));
        servicespanel.setAlignmentX(Component.LEFT_ALIGNMENT); 
        
        // Create checkboxes and text areas for each service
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
            textAreas[i].setText(insertNewlines(ser.get(i).getDescription(), 35));
            textAreas[i].setFont(new Font("Monospaced", Font.PLAIN, 14));
            textAreas[i].setFocusable(false);
            textAreas[i].setEditable(false);
            textAreas[i].setLineWrap(true);
            textAreas[i].setWrapStyleWord(true);
            
            // Force the JTextArea to calculate its preferred size
	    	textAreas[i].setSize(315, Short.MAX_VALUE); 
	    	textAreas[i].setPreferredSize(textAreas[i].getPreferredSize()); 
			 
            // Add components to service panel
	    	JPanel servicePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            servicePanel.add(checkBoxes[i]);
            servicePanel.add(textAreas[i]); 
            servicePanel.setMaximumSize(servicePanel.getPreferredSize()); 
            
            servicespanel.add(servicePanel);
        }
        // Disable first two checkboxes (likely core services)
        checkBoxes[0].setEnabled(false);
        checkBoxes[1].setEnabled(false);
        
        // Configure button panel
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Horizontal gap 20, vertical gap 5
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
                BorderFactory.createEmptyBorder(10, 0, 10, 0)));
        
        backButton = new JButton("Back");
		addButton = new JButton("Add");
		deleteButton = new JButton("Delete");
        
        backButton.setFocusable(false);
        backButton.addActionListener(this);
        buttonPanel.add(backButton);
        
        addButton.setFocusable(false);
        addButton.addActionListener(this);
        buttonPanel.add(addButton);
        
        deleteButton.setFocusable(false);
        deleteButton.addActionListener(this);
        buttonPanel.add(deleteButton);
        
        //Title
        titleLabel = new JLabel("Services Edit");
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
        frame.add(new JScrollPane(servicespanel), BorderLayout.CENTER); 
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
		if (e.getSource() == deleteButton) {
			boolean isSelect = false;
        	for (int i = 0; i < ser.size(); i++)
        		if (checkBoxes[i].isSelected()) {
        			// Confirm deletion
        			int confirm = JOptionPane.showConfirmDialog(frame, "Are you comfirm?",
                            "Confirm Payment", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
	        			ser.remove(i);
	        			isSelect = true;
                    }
        		}
        	// Update services and refresh page if any were deleted
        	if (isSelect) {
        		admin.editServices(ser);
        		frame.dispose();
        		new AdminServicesPage(admin);
        	}
		}
		if (e.getSource() == addButton) {
			frame.dispose();
    		new AddServicesPage(admin);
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
