package assignment_1_1;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class UserProfilePage implements ActionListener{
	private User user;
	
	private JFrame frame;
	private JPanel glass;
	private JLabel title;
	
	private JButton doneButton;
	
	private JButton passwordButton;
	private JButton emailButton;
	private JButton phoneButton;
	
    private JTextArea userIDField;
    private JTextArea userPasswordField;
    private JTextArea userEmailField;
    private JTextArea userPhoneField;
	
	private JLabel userIDLabel;
	private JLabel userPasswordLabel;
	private JLabel userEmailLabel;
	private JLabel userPhoneLabel;
	
	public UserProfilePage(User user) {
		this.user = user;
		
		
		frame = new JFrame("Profile");
		glass = new JPanel();
		title = new JLabel("User Profile");
		
		doneButton = new JButton("Done");
		
		passwordButton = new JButton("🔧");
		emailButton = new JButton("🔧");
		phoneButton = new JButton("🔧");
		
	    userIDField = new JTextArea();
	    userPasswordField = new JTextArea();
	    userEmailField = new JTextArea();
	    userPhoneField = new JTextArea();
		
		userIDLabel = new JLabel("UserID: ");
		userPasswordLabel = new JLabel("Password: ");
		userEmailLabel = new JLabel("Email: ");
		userPhoneLabel = new JLabel("Phone: ");
		
		
		 // Title Label
        title.setBounds(125, 10, 170, 50);
        title.setFont(new Font(null, Font.BOLD + Font.ITALIC, 30));
        title.setBackground(Color.darkGray);
		
		// input prompt 
		userIDLabel.setBounds(50,100,75,25);
		userPasswordLabel.setBounds(50,150,75,25);
		userEmailLabel.setBounds(50,200,75,25);
		userPhoneLabel.setBounds(50,250,75,25);
		
		// text Area
		userIDField.setBounds(125,100,200,25);
		userIDField.setText(user.getName());
		userIDField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		userIDField.setFocusable(false);
		userIDField.setEditable(false);
		userIDField.setLineWrap(true);
		userIDField.setWrapStyleWord(true);
		
		userPasswordField.setBounds(125,150,200,25);
		userPasswordField.setText(user.getPassword());
		userPasswordField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		userPasswordField.setFocusable(false);
		userPasswordField.setEditable(false);
		userPasswordField.setLineWrap(true);
		userPasswordField.setWrapStyleWord(true);
		
		userEmailField.setBounds(125,200,200,25);
		userEmailField.setText(user.getEmail());
		userEmailField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		userEmailField.setFocusable(false);
		userEmailField.setEditable(false);
		userEmailField.setLineWrap(true);
		userEmailField.setWrapStyleWord(true);
		
		userPhoneField.setBounds(125,250,200,25);
		userPhoneField.setText(user.getPhone());
		userPhoneField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		userPhoneField.setFocusable(false);
		userPhoneField.setEditable(false);
		userPhoneField.setLineWrap(true);
		userPhoneField.setWrapStyleWord(true);
		
		
		// done button
		doneButton.setBounds(160,370,100,25);
		doneButton.setFocusable(false);
		doneButton.addActionListener(this);
		
		//Change / edit button
		passwordButton.setBounds(325,150,50,25);
		passwordButton.setFocusable(false);
		passwordButton.addActionListener(this);
		
		emailButton.setBounds(325,200,50,25);
		emailButton.setFocusable(false);
		emailButton.addActionListener(this);
		
		phoneButton.setBounds(325,250,50,25);
		phoneButton.setFocusable(false);
		phoneButton.addActionListener(this);
		
		// semi-transparent black
		glass.setBackground(new Color(0, 0, 0, 100));
		glass.setOpaque(true);
		
		frame.setGlassPane(glass);
		frame.add(title);
		
		frame.add(userIDLabel);
		frame.add(userPasswordLabel);
		frame.add(userEmailLabel);
		frame.add(userPhoneLabel);
		
		frame.add(userIDField);
		frame.add(userEmailField);
		frame.add(userPhoneField);
		frame.add(userPasswordField);
		
		frame.add(doneButton);
		frame.add(passwordButton);
		frame.add(emailButton);
		frame.add(phoneButton);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(420,500);
		frame.setResizable(false);
		frame.setLayout(null);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
	

	@Override
	public void actionPerformed(ActionEvent e) {
		int index = user.getIndexOfUser();
		
		if(e.getSource() == doneButton) {
			frame.dispose();
			new WelcomePage(user);
		}
		if(e.getSource() == passwordButton) {
			glass.setVisible(true);
			String newPassword = JOptionPane.showInputDialog(null,"Enter Your New Password:","Edit Username",JOptionPane.PLAIN_MESSAGE);
			if (newPassword != null) {
				newPassword = newPassword.trim();
				if (newPassword.isEmpty()) {
					JOptionPane.showMessageDialog(null, "This cannot be empty", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else {
					glass.setVisible(false);
					user.setPassword(newPassword);
					user.updateUserInfo(index);
					userPasswordField.setText(user.getPassword());
				}
			}
			else
				glass.setVisible(false);
		}
		if(e.getSource() == emailButton) {
			glass.setVisible(true);
			String newEmail = JOptionPane.showInputDialog(null,"Enter Your New Email:","Edit Username",JOptionPane.PLAIN_MESSAGE);
			if (newEmail != null) {
				newEmail = newEmail.trim();
				if (newEmail.isEmpty()) {
					JOptionPane.showMessageDialog(null, "This cannot be empty", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else if (!newEmail.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$")) {
					JOptionPane.showMessageDialog(null, "Error format (xxx@xxx.xxx)", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else {
					glass.setVisible(false);
					user.setEmail(newEmail);
					user.updateUserInfo(index);
					userEmailField.setText(user.getEmail());
				}
			}
			else
				glass.setVisible(false);
		}
		if(e.getSource() == phoneButton ) {
			glass.setVisible(true);
			String newPhone = JOptionPane.showInputDialog(null,"Enter Your New Phone:","Edit Username",JOptionPane.PLAIN_MESSAGE);
			
			if (newPhone != null) {
				newPhone = newPhone.trim();
				if (newPhone.isEmpty()) {
					JOptionPane.showMessageDialog(null, "This cannot be empty", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else if (!newPhone.matches("^0(\\d{2})-(\\d{7})$")) {
					JOptionPane.showMessageDialog(null, "Error format (0xx-xxxxxxx)", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else {
					glass.setVisible(false);
					user.setPhone(newPhone);
					user.updateUserInfo(index);
					userPhoneField.setText(user.getPhone());
				}
			}
			else
				glass.setVisible(false);
		}
	}

}
