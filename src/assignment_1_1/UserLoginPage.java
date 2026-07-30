package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class UserLoginPage implements ActionListener {
	
	// Private field declarations
    private JFrame frame;
    private JButton loginButton;
    private JButton resetButton;
    private JButton registerButton;
    private JTextField userIDField;
    private JPasswordField userPasswordField;
    private JLabel title;
    private JLabel userIDLabel;
    private JLabel userPasswordLabel;
    private JLabel messageLabel;
	
	public UserLoginPage() {
		
		// Initialize frame
        frame = new JFrame("Login");
        
        // Initialize buttons
        loginButton = new JButton("Login");
        resetButton = new JButton("Reset");
        registerButton = new JButton("Register");
        
        // Initialize text fields
        userIDField = new JTextField();
        userPasswordField = new JPasswordField();
        
        // Initialize labels
        title = new JLabel("Welcome to Pet House");
        userIDLabel = new JLabel("UserID: ");
        userPasswordLabel = new JLabel("Password: ");
        messageLabel = new JLabel();
		
        // Input labels
        userIDLabel.setBounds(50, 100, 75, 25);
        userPasswordLabel.setBounds(50, 150, 75, 25);
        
        // Message label
        messageLabel.setBounds(100, 350, 250, 35);
        messageLabel.setFont(new Font(null, Font.ITALIC, 15));
        
        // Title Label
        title.setBounds(48, 10, 323, 50);
        title.setFont(new Font(null, Font.BOLD + Font.ITALIC, 30));
        title.setBackground(Color.darkGray);
        
        // Text fields
        userIDField.setBounds(125, 100, 200, 25);
        userPasswordField.setBounds(125, 150, 200, 25);
        
        // Buttons configuration
        resetButton.setBounds(100, 250, 100, 25);
        resetButton.setFocusable(false);
        resetButton.addActionListener(this);
        
        loginButton.setBounds(220, 250, 100, 25);
        loginButton.setFocusable(false);
        loginButton.addActionListener(this);
        
        registerButton.setBounds(160, 300, 100, 25);
        registerButton.setFocusable(false);
        registerButton.addActionListener(this);
        
        loginButton.setBackground(new Color(100, 200, 100)); 
        resetButton.setBackground(new Color(250, 150, 150));
        
        // Set frame properties
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 480);  
        frame.setResizable(false);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        
        // Add all components to frame
        frame.add(userIDLabel);
        frame.add(userPasswordLabel);
        frame.add(messageLabel);
        frame.add(title);
        frame.add(userIDField);
        frame.add(userPasswordField);
        frame.add(loginButton);
        frame.add(resetButton);
        frame.add(registerButton);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == resetButton) {
			userIDField.setText("");
			userPasswordField.setText("");
            messageLabel.setText("");
		}
		if(e.getSource() == registerButton) {
			new UserRegisterPage(); // Open the registration form
			frame.dispose();
		}
		if(e.getSource() == loginButton) {
			String userID = userIDField.getText().trim();
			String password = String.valueOf(userPasswordField.getPassword()).trim();
			
			Admin admin = new Admin(userID, password);
			User user = new User(userID, password);
			User getUser = user.authenticate();
			if (admin.authenticate()) {
				messageLabel.setForeground(Color.green);
		        messageLabel.setText("Login Successful");
		        frame.dispose();
		        new AdminPage(admin);
			}
			else if (getUser != null) {
		        messageLabel.setForeground(Color.green);
		        messageLabel.setText("Login Successful");
		        frame.dispose();
		        new WelcomePage(getUser);
		    } else {
		        messageLabel.setForeground(Color.red);
		        messageLabel.setText("Invalid login, please try again");
		    }
		}
	}
}