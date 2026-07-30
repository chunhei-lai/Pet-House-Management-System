package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class UserRegisterPage implements ActionListener{
	
	private JFrame frame;
	private JLabel title;
	
	private JButton registerButton;
	private JButton resetButton;
	private JButton backButton;
	
	private JTextField userIDField;
	private JTextField userPasswordField;
	private JTextField userEmailField;
	private JTextField userPhoneField;
	
	private JLabel userIDLabel;
	private JLabel userPasswordLabel;
	private JLabel userEmailLabel;
	private JLabel userPhoneLabel;
	
	private JLabel idMessageLabel;
	private JLabel passwordMessageLabel;
	private JLabel emailMessageLabel;
	private JLabel phoneMessageLabel;
	
	private JLabel messageLabel;
	
	public UserRegisterPage(){
		
		frame = new JFrame("User Register");
		title = new JLabel("Registration");
		
		registerButton = new JButton("Register");
		resetButton = new JButton("Reset");
		backButton = new JButton("Back");  
		
		userIDField = new JTextField();
		userPasswordField = new JTextField();
		userEmailField = new JTextField();
		userPhoneField = new JTextField();
		
		userIDLabel = new JLabel("UserID: ");
		userPasswordLabel = new JLabel("Password: ");
		userEmailLabel = new JLabel("Email: ");
		userPhoneLabel = new JLabel("Phone: ");
		
		idMessageLabel = new JLabel();
		passwordMessageLabel = new JLabel();
		emailMessageLabel = new JLabel();
		phoneMessageLabel = new JLabel();
		
		messageLabel = new JLabel();
		
		
		// input prompt 
		userIDLabel.setBounds(50,100,75,25);
		userPasswordLabel.setBounds(50,150,75,25);
		userEmailLabel.setBounds(50,200,75,25);
		userPhoneLabel.setBounds(50,250,75,25);
		
		//error message notification
		idMessageLabel.setBounds(125,112,250,35);
		idMessageLabel.setFont(new Font(null, Font.ITALIC,10));
		idMessageLabel.setForeground(Color.red);
		
		passwordMessageLabel.setBounds(125,162,250,35);
		passwordMessageLabel.setFont(new Font(null, Font.ITALIC,10));
		passwordMessageLabel.setForeground(Color.red);
		
		emailMessageLabel.setBounds(125,212,250,35);
		emailMessageLabel.setFont(new Font(null, Font.ITALIC,10));
		emailMessageLabel.setForeground(Color.red);
		
		phoneMessageLabel.setBounds(125,262,250,35);
		phoneMessageLabel.setFont(new Font(null, Font.ITALIC,10));
		phoneMessageLabel.setForeground(Color.red);
		
		messageLabel.setBounds(100,350,250,35);
		messageLabel.setFont(new Font(null, Font.ITALIC,25));
		
		// Title Label
        title.setBounds(120, 10, 180, 50);
        title.setFont(new Font(null, Font.BOLD + Font.ITALIC, 30));
        title.setBackground(Color.darkGray);
		
		// text field
		userIDField.setBounds(125,100,200,25);
		userPasswordField.setBounds(125,150,200,25);
		userEmailField.setBounds(125,200,200,25);
		userPhoneField.setBounds(125,250,200,25);
		
		//button
		resetButton.setBounds(100,320,100,25);
		resetButton.setFocusable(false);
		resetButton.addActionListener(this);
		
		registerButton.setBounds(220,320,100,25);
		registerButton.setFocusable(false);
		registerButton.addActionListener(this);
		
		backButton.setBounds(160, 370, 100, 25); 
        backButton.setFocusable(false);
        backButton.addActionListener(this);
        
        resetButton.setBackground(new Color(250, 150, 150));
        registerButton.setBackground(new Color(100, 200, 100));
		
        // Add all item to frame
		frame.add(userIDLabel);
		frame.add(userPasswordLabel);
		frame.add(userEmailLabel);
		frame.add(userPhoneLabel);
		
		frame.add(idMessageLabel);
		frame.add(passwordMessageLabel);
		frame.add(emailMessageLabel);
		frame.add(phoneMessageLabel);
		
		frame.add(messageLabel);
		frame.add(title);
		
		frame.add(userIDField);
		frame.add(userEmailField);
		frame.add(userPhoneField);
		frame.add(userPasswordField);
		
		frame.add(registerButton);
		frame.add(resetButton);
		frame.add(backButton);  
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(420,500);
		frame.setResizable(false);
		frame.setLayout(null);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource() == resetButton) {
			// Clear all fields on reset
			userIDField.setText("");
			userPasswordField.setText("");
			userEmailField.setText("");
			userPhoneField.setText("");
		}
		if (e.getSource() == backButton) {
            frame.dispose();
            new UserLoginPage();
		}
		if(e.getSource() == registerButton) {
			idMessageLabel.setText("");
			passwordMessageLabel.setText("");
			emailMessageLabel.setText("");
			phoneMessageLabel.setText("");
			String userID = userIDField.getText().trim();
			String userPassword = userPasswordField.getText().trim();
			String userEmail = userEmailField.getText().trim();
			String userPhone = userPhoneField.getText().trim();
			
			// Validation flags
			boolean id = false;
			boolean password = false;
			boolean email = false;
			boolean phone = false;
			
			// USERID validation
			User dupliUser = new User(userID);
			if (userID.isEmpty()) 
				idMessageLabel.setText("This cannot be empty");
			else if (dupliUser.duplicateName())
				idMessageLabel.setText("Someone used it. Try Another one?");
			else 
				id = true;
			
			// PASSWORD validation
			if (userPassword.isEmpty()) 
				passwordMessageLabel.setText("This cannot be empty");
			else
				password = true;
			
			// EMAIL validation
			if (userEmail.isEmpty()) 
				emailMessageLabel.setText("This cannot be empty");
			else if (!userEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$"))
				emailMessageLabel.setText("Error format (xxx@xxx.xxx)");
			else 
				email = true;
			
			// PHONE validation
			if (userPhone.isEmpty()) 
				phoneMessageLabel.setText("This cannot be empty");
			else if (!userPhone.matches("^0(\\d{2})-(\\d{7})$"))
				phoneMessageLabel.setText("Error format (0xx-xxxxxxx)");
			else 
				phone = true;
			
			// NO ERROR & go to welcome page
			if (id == true && password == true && email == true && phone == true) {
				User newUser = new User(userID, userPassword, userEmail, userPhone);
				
				if(newUser.userRegister()) {
					messageLabel.setForeground(Color.green);
					messageLabel.setText("Register Successful");
					
					frame.dispose();
					new WelcomePage(newUser);
				}
				else {
					messageLabel.setForeground(Color.green);
					messageLabel.setText("Register Unsuccessful");
					
					frame.dispose();
					new UserRegisterPage();
				}
			}
		}
	}
}

