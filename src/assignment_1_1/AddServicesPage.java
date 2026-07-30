package assignment_1_1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;


public class AddServicesPage implements ActionListener{
	private JLabel titleLabel;
    private JFrame frame;

    private JPanel servicePanel;
    private JPanel pricePanel;
    private JPanel descriptionPanel;
    private JPanel titlePanel;
    private JPanel mainPanel;
    private JPanel buttonPanel;
    
    // Buttons for navigation and submission
    private JButton backButton;
    private JButton submitButton;
    
    // Input fields for service details
    private JTextField serviceNameField;
    private JTextField priceField;
    private JTextArea descriptionArea;

    // List to store services and reference to Admin object
    private ArrayList<Service> services;
    private Admin admin;
	
	public AddServicesPage(Admin admin) {
		this.admin = admin;
		
		// Load services from Admin object
		try {
            admin.loadServices();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading services: " + e.getMessage());
            return;
        }
		// Get services list from ADMIN
		services = admin.getServices();
		// Handle null services list
		if (services == null) {
            JOptionPane.showMessageDialog(null, "Services initialization error");
            frame.dispose();
			new AdminPage(admin);
        }
		
		// Initialize main frame and input fields
		frame = new JFrame("Add Services");
		serviceNameField = new JTextField(20);
	    priceField = new JTextField(10);
	    descriptionArea = new JTextArea(4, 20);
		
	    // Create panel for service name input
		servicePanel = new JPanel();
		servicePanel.setLayout(new BorderLayout());
		servicePanel.setBorder(BorderFactory.createTitledBorder("Service Name"));
		servicePanel.add(serviceNameField);
        
		// Create panel for price input
        pricePanel = new JPanel();
        pricePanel.setLayout(new BorderLayout());
        pricePanel.setBorder(BorderFactory.createTitledBorder("Price"));
        pricePanel.add(priceField);
		
        // Create panel for description input with scrollpane
		descriptionPanel = new JPanel();
        descriptionPanel.setLayout(new BorderLayout());
        descriptionPanel.setBorder(BorderFactory.createTitledBorder("Description"));
        descriptionPanel.add(new JScrollPane(descriptionArea), BorderLayout.CENTER);

        // Combine service and price panels into one panel
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(servicePanel, BorderLayout.NORTH);
        panel.add(pricePanel, BorderLayout.SOUTH);
		
        // Combine all input panels into main panel
        mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(panel, BorderLayout.NORTH);
        mainPanel.add(descriptionPanel, BorderLayout.CENTER);
        
        
        // Setup title label and panel
        titleLabel = new JLabel("Add Services");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 27));
        titleLabel.setForeground(new Color(50, 50, 150));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(40, 10, 10, 10));
        titlePanel = new JPanel(new BorderLayout());
        titlePanel.add(titleLabel, BorderLayout.CENTER);
	    
        
        // Button panel setup
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY),
                BorderFactory.createEmptyBorder(10, 0, 10, 0)));

        backButton = new JButton("Back");
        submitButton = new JButton("Submit");

        backButton.setFocusable(false);
        backButton.addActionListener(this);
        buttonPanel.add(backButton);
        submitButton.setFocusable(false);
        submitButton.addActionListener(this);
        buttonPanel.add(submitButton);
        
        // Frame setup
        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(mainPanel, BorderLayout.CENTER);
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
			new AdminServicesPage(admin);
		}
		else if (e.getSource() == submitButton){
			// Get input values and trim whitespace
			String service = serviceNameField.getText().trim();
			String price = priceField.getText().trim();
			String desc = descriptionArea.getText().trim();
			
			// Validate service name
            if (service.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Service name cannot be empty");
                return;
            }
            
            // Check for duplicate service name
            for (Service s : services) {
                if (s.getName().equalsIgnoreCase(service)) {
                    JOptionPane.showMessageDialog(null, "Service name already exists");
                    return;
                }
            }
            
            // Validate price
            if (price.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Price cannot be empty");
                return;
            }
            // Check price format using regex
            if (!price.matches("^-?\\d+(\\.\\d{1,2})?$")) {
                JOptionPane.showMessageDialog(null, "Price must be a valid number (e.g., 10.99)");
                return;
            }
            // Parse and validate price
            double priceValue;
            try {
                priceValue = Double.parseDouble(price);
                if (priceValue < 0) {
                    JOptionPane.showMessageDialog(null, "Price cannot be negative");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid price format");
                return;
            }
			
            
			// Format description
            String description = (desc.isEmpty() ? "RM" + price : "RM" + price + "\n" + desc).replace("\n", "\\n").replace("\r", "");
			
            // Add new service
			Service newService = new Service(service, Double.parseDouble(price), description);
			services.add(newService);
			// Save updated services list
			try {
                admin.editServices(services);
                JOptionPane.showMessageDialog(null, "Service added successfully");
                frame.dispose();
                new AdminServicesPage(admin);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error saving service: " + ex.getMessage());
            }
		

		}
	}
}
