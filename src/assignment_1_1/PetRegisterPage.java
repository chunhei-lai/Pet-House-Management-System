package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class PetRegisterPage implements ActionListener {
    private JFrame frame;
    private JButton registerButton;
    private JButton resetButton;
    private JButton backButton;
    
    private JTextField name;
    private JTextField weight;
    private JTextField gender;
    private JTextField breed;
    private JTextField medicalHistory;
    
    private JLabel nameLabel;
    private JLabel weightLabel;
    private JLabel genderLabel;
    private JLabel breedLabel;
    private JLabel medicalHistoryLabel;
    
    private JLabel nameMessageLabel;
    private JLabel weightMessageLabel;
    private JLabel genderMessageLabel;
    private JLabel breedMessageLabel;
    private JLabel medicalMessageLabel;
    
    private JLabel messageLabel;
    
    private User user;
    
    public PetRegisterPage(User user) {
        this.user = user;
        
        frame = new JFrame("Pet Register");
        registerButton = new JButton("Register");
        resetButton = new JButton("Reset");
        backButton = new JButton("Back"); 
        
        name = new JTextField();
        weight = new JTextField();
        gender = new JTextField();
        breed = new JTextField();
        medicalHistory = new JTextField();
        
        nameLabel = new JLabel("Pet Name: ");
        weightLabel = new JLabel("Weight: ");
        genderLabel = new JLabel("Gender: ");
        breedLabel = new JLabel("Breed: ");
        medicalHistoryLabel = new JLabel("Medical History: ");
        
        nameMessageLabel = new JLabel();
        weightMessageLabel = new JLabel();
        genderMessageLabel = new JLabel();
        breedMessageLabel = new JLabel();
        medicalMessageLabel = new JLabel();
        
        messageLabel = new JLabel();
        
        // Input labels
        nameLabel.setBounds(30, 50, 75, 25);
        weightLabel.setBounds(30, 100, 75, 25);
        genderLabel.setBounds(30, 150, 75, 25);
        breedLabel.setBounds(30, 200, 75, 25);
        medicalHistoryLabel.setBounds(30, 250, 100, 25);
        
        // Error message labels
        nameMessageLabel.setBounds(125, 62, 250, 35);
        nameMessageLabel.setFont(new Font(null, Font.ITALIC, 10));
        nameMessageLabel.setForeground(Color.red);
        
        weightMessageLabel.setBounds(125, 112, 250, 35);
        weightMessageLabel.setFont(new Font(null, Font.ITALIC, 10));
        weightMessageLabel.setForeground(Color.red);
        
        genderMessageLabel.setBounds(125, 162, 250, 35);
        genderMessageLabel.setFont(new Font(null, Font.ITALIC, 10));
        genderMessageLabel.setForeground(Color.red);
        
        breedMessageLabel.setBounds(125, 212, 250, 35);
        breedMessageLabel.setFont(new Font(null, Font.ITALIC, 10));
        breedMessageLabel.setForeground(Color.red);
        
        medicalMessageLabel.setBounds(125, 262, 250, 35);
        medicalMessageLabel.setFont(new Font(null, Font.ITALIC, 10));
        medicalMessageLabel.setForeground(Color.red);
        
        messageLabel.setBounds(125, 400, 250, 35);
        messageLabel.setFont(new Font(null, Font.ITALIC, 25));
        
        // Text fields
        name.setBounds(125, 50, 200, 25);
        weight.setBounds(125, 100, 200, 25);
        gender.setBounds(125, 150, 200, 25);
        breed.setBounds(125, 200, 200, 25);
        medicalHistory.setBounds(125, 250, 200, 25);
        
        // Buttons
        registerButton.setBounds(100, 320, 100, 25); 
        registerButton.setFocusable(false);
        registerButton.addActionListener(this);
        
        resetButton.setBounds(220, 320, 100, 25); 
        resetButton.setFocusable(false);
        resetButton.addActionListener(this);
        
        backButton.setBounds(160, 370, 100, 25); 
        backButton.setFocusable(false);
        backButton.addActionListener(this);
        
        registerButton.setBackground(new Color(100, 200, 100)); // green
        resetButton.setBackground(new Color(250, 150, 150)); // red/pink
        
        // Add components to frame
        frame.add(nameLabel);
        frame.add(weightLabel);
        frame.add(genderLabel);
        frame.add(breedLabel);
        frame.add(medicalHistoryLabel);
        
        frame.add(nameMessageLabel);
        frame.add(weightMessageLabel);
        frame.add(genderMessageLabel);
        frame.add(breedMessageLabel);
        frame.add(medicalMessageLabel);
        
        frame.add(messageLabel);
        frame.add(name);
        frame.add(weight);
        frame.add(gender);
        frame.add(breed);
        frame.add(medicalHistory);
        
        frame.add(registerButton);
        frame.add(resetButton);
        frame.add(backButton);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 500);  
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null); 
        frame.setVisible(true);
    }

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == resetButton) {
			name.setText("");
			weight.setText("");
			gender.setText("");
			breed.setText("");
			medicalHistory.setText("");
		}
		if (e.getSource() == backButton) {
		    frame.dispose();
		    new PetDisplayPage(user); 
		}
		if(e.getSource() == registerButton) {
			nameMessageLabel.setText("");
			weightMessageLabel.setText("");
			genderMessageLabel.setText("");
			breedMessageLabel.setText("");
			medicalMessageLabel.setText("");
			
			String petName = name.getText().trim();
			String petWeight = weight.getText().trim();
			String petGender = gender.getText().trim();
			String petBreed = breed.getText().trim();
			String petMedical = medicalHistory.getText().trim();
			
			boolean name = false;
			boolean weight = false;
			boolean gender = false;
			boolean breed = false;
			boolean medicalHistory = false;
			
			// error message for USERID
			if (petName.isEmpty()) 
				nameMessageLabel.setText("This cannot be empty");
			else 
				name = true;
			
			// error message for PASSWORD
			if (petWeight.isEmpty()) 
				weightMessageLabel.setText("This cannot be empty");
			else if (!petWeight.matches("-?\\d+(\\.\\d+)?"))
				weightMessageLabel.setText("This must have decimal");
			else
				weight = true;
			
			if (petGender.isEmpty()) 
				genderMessageLabel.setText("This cannot be empty");
			else if (!petGender.matches("male|female"))
				genderMessageLabel.setText("Please type 'male' or 'female'");
			else 
				gender = true;
			
			if (petBreed.isEmpty()) 
				breedMessageLabel.setText("This cannot be empty");
			else 
				breed = true;
			
			if (petMedical.isEmpty()) 
				medicalMessageLabel.setText("This cannot be empty");
			else 
				medicalHistory = true;
			
			// NO ERROR & go to welcome page
			if (name == true && weight == true && gender == true && breed == true && medicalHistory == true) {
				Pet pet = new Pet(petName, Double.parseDouble(petWeight), petGender, petBreed, petMedical);
				int petID = pet.generatePetID();
				pet.setPetId(Integer.toString(petID));
				if(!user.saveUserPet(Integer.toString(petID))) {
					messageLabel.setForeground(Color.green);
					messageLabel.setText("Register Unsuccessful");
				}
				if(pet.saveToFile()) {
					messageLabel.setForeground(Color.green);
					messageLabel.setText("Register Successful");
					System.out.print("Register Successful");
					frame.dispose();
					new PetDisplayPage(user);
				}
				else {
					messageLabel.setForeground(Color.green);
					messageLabel.setText("Register Unsuccessful");
				}
			}
		}
		
	}

}
