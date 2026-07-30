package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class PetProfilePage implements ActionListener{
	private User user;
    private ArrayList<Pet> userPets;
    private String petId;
    private Pet pet;
    
    private JFrame frame;                       // Main window frame
    private JPanel glass;                       // Glass pane for modal effect
    private JLabel title;                      
    
    private JButton doneButton;                
    
    // Edit buttons for each field
    private JButton nameButton;
    private JButton weightButton;
    private JButton genderButton;
    private JButton breedButton;
    private JButton medicalHistoryButton;
    
    // Text fields for pet information
    private JTextArea petNameField;
    private JTextArea petWeightField;
    private JTextArea petGenderField;
    private JTextArea petBreedField;
    private JTextArea petMedicalHistoryField;
    
    // Labels for pet information fields
    private JLabel petNameLabel;
    private JLabel petWeightLabel;
    private JLabel petGenderLabel;
    private JLabel petBreedLabel;
    private JLabel petMedicalHistoryLabel;
	
	public PetProfilePage(String petId, User user) {
		this.petId = petId;
		// Load user's pets
		user.loadAllUserPets();
		// Get list of user's pets
		this.userPets =user.getPet();
		this.user = user;
		
		// Find the pet with matching ID
		for (int i = 0; i < userPets.size(); i++) {
			if (userPets.get(i).getPetId().equals(this.petId)) {
				this.pet = userPets.get(i);
				break;
			}
		}
		
		// Initialize UI components
        frame = new JFrame("Profile");
        glass = new JPanel();
        title = new JLabel("Pet Profile");
        
        doneButton = new JButton("Done");
        
        // Initialize edit buttons with wrench emoji
        nameButton = new JButton("🔧");
        weightButton = new JButton("🔧");
        genderButton = new JButton("🔧");
        breedButton = new JButton("🔧");
        medicalHistoryButton = new JButton("🔧");
        
        // Initialize text fields
        petNameField = new JTextArea();
        petWeightField = new JTextArea();
        petGenderField = new JTextArea();
        petBreedField = new JTextArea();
        petMedicalHistoryField = new JTextArea();
        
        // Initialize labels
        petNameLabel = new JLabel("Pet Name: ");
        petWeightLabel = new JLabel("Weight: ");
        petGenderLabel = new JLabel("Gender: ");
        petBreedLabel = new JLabel("Breed: ");
        petMedicalHistoryLabel = new JLabel("Medical History: ");
        
        // Set up title label
        title.setBounds(125, 10, 170, 50);
        title.setFont(new Font(null, Font.BOLD + Font.ITALIC, 30));
        title.setBackground(Color.darkGray);
        
        // Set up field labels
        petNameLabel.setBounds(50,100,75,25);
        petWeightLabel.setBounds(50,140,75,25);
        petGenderLabel.setBounds(50,180,75,25);
        petBreedLabel.setBounds(50,220,75,25);
        petMedicalHistoryLabel.setBounds(20,260,100,25);
        
        // Set up pet name field
        petNameField.setBounds(125,100,200,25);
        petNameField.setText(pet.getPetName());
        petNameField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        petNameField.setFocusable(false);
        petNameField.setEditable(false);
        petNameField.setLineWrap(true);
        petNameField.setWrapStyleWord(true);
        
        // Set up weight field
        petWeightField.setBounds(125,140,200,25);
        petWeightField.setText(Double.toString(pet.getWeight()));
        petWeightField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        petWeightField.setFocusable(false);
        petWeightField.setEditable(false);
        petWeightField.setLineWrap(true);
        petWeightField.setWrapStyleWord(true);
        
        // Set up gender field
        petGenderField.setBounds(125,180,200,25);
        petGenderField.setText(pet.getGender());
        petGenderField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        petGenderField.setFocusable(false);
        petGenderField.setEditable(false);
        petGenderField.setLineWrap(true);
        petGenderField.setWrapStyleWord(true);
        
        // Set up breed field
        petBreedField.setBounds(125,220,200,25);
        petBreedField.setText(pet.getBreed());
        petBreedField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        petBreedField.setFocusable(false);
        petBreedField.setEditable(false);
        petBreedField.setLineWrap(true);
        petBreedField.setWrapStyleWord(true);
        
        // Set up medical history field
        petMedicalHistoryField.setBounds(125,260,200,25);
        petMedicalHistoryField.setText(pet.getMedicalHistory());
        petMedicalHistoryField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        petMedicalHistoryField.setFocusable(false);
        petMedicalHistoryField.setEditable(false);
        petMedicalHistoryField.setLineWrap(true);
        petMedicalHistoryField.setWrapStyleWord(true);
        
        // Set up done button
        doneButton.setBounds(160,370,100,25);
        doneButton.setFocusable(false);
        doneButton.addActionListener(this);
        
        // Set up edit buttons
		nameButton.setBounds(325,100,50,25);
		nameButton.setFocusable(false);
		nameButton.addActionListener(this);
		
		weightButton.setBounds(325,140,50,25);
		weightButton.setFocusable(false);
		weightButton.addActionListener(this);
		
		genderButton.setBounds(325,180,50,25);
		genderButton.setFocusable(false);
		genderButton.addActionListener(this);
		
		breedButton.setBounds(325,220,50,25);
		breedButton.setFocusable(false);
		breedButton.addActionListener(this);
		
		medicalHistoryButton.setBounds(325,260,50,25);
		medicalHistoryButton.setFocusable(false);
		medicalHistoryButton.addActionListener(this);
		
		// semi-transparent black
		glass.setBackground(new Color(0, 0, 0, 100));
		glass.setOpaque(true);
		
		frame.setGlassPane(glass);
		frame.add(title);
		
		frame.add(petNameLabel);
		frame.add(petWeightLabel);
		frame.add(petGenderLabel);
		frame.add(petBreedLabel);
		frame.add(petMedicalHistoryLabel);
		
		frame.add(petNameField);
		frame.add(petWeightField);
		frame.add(petGenderField);
		frame.add(petBreedField);
		frame.add(petMedicalHistoryField);
		
		frame.add(doneButton);
		frame.add(nameButton);
		frame.add(weightButton);
		frame.add(genderButton);
		frame.add(breedButton);
		frame.add(medicalHistoryButton);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(420,500);
		frame.setResizable(false);
		frame.setLayout(null);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
	

	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource() == doneButton) {
			user.editPets(userPets);
			frame.dispose();
			new PetDisplayPage(user);
		}
		if(e.getSource() == nameButton) {
			glass.setVisible(true);
			String newName = JOptionPane.showInputDialog(null,"Enter Your New Pet Name:","Edit Pet Name",JOptionPane.PLAIN_MESSAGE);
			glass.setVisible(false);
			if (newName != null) {
				newName = newName.trim();
				if (newName.isEmpty()) {
					JOptionPane.showMessageDialog(null, "This cannot be empty", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else {
					glass.setVisible(false);
					pet.setPetName(newName);
					petNameField.setText(pet.getPetName());
				}
			}
			else
				glass.setVisible(false);
		}
		if(e.getSource() == weightButton) {
			glass.setVisible(true);
			String newWeight = JOptionPane.showInputDialog(null,"Enter Your New Pet Weight:","Edit Weight",JOptionPane.PLAIN_MESSAGE);
			if (newWeight != null) {
				newWeight = newWeight.trim();
				if (newWeight.isEmpty()) {
					JOptionPane.showMessageDialog(null, "This cannot be empty", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else if (!newWeight.matches("-?\\d+(\\.\\d+)?")) {
					JOptionPane.showMessageDialog(null, "This must have decimal", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else {
					glass.setVisible(false);
					pet.setWeight(Double.parseDouble(newWeight));
					petWeightField.setText(Double.toString(pet.getWeight()));
				}
			}
			else
				glass.setVisible(false);
		}
		if(e.getSource() == genderButton) {
			glass.setVisible(true);
			String newGender = JOptionPane.showInputDialog(null,"Enter Your New Pet Gender:","Edit Gender",JOptionPane.PLAIN_MESSAGE);
			if (newGender != null) {
				newGender = newGender.trim();
				if (newGender.isEmpty()) {
					JOptionPane.showMessageDialog(null, "This cannot be empty", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else if (!newGender.matches("male|female")) {
					JOptionPane.showMessageDialog(null, "Please type 'male' or 'female'", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else {
					glass.setVisible(false);
					pet.setGender(newGender);
					petGenderField.setText(pet.getGender());
				}
			}
			else
				glass.setVisible(false);
		}
		if(e.getSource() == breedButton ) {
			glass.setVisible(true);
			String newBreed = JOptionPane.showInputDialog(null,"Enter Your New Pet Breed:","Edit Breed",JOptionPane.PLAIN_MESSAGE);
			
			if (newBreed != null) {
				newBreed = newBreed.trim();
				if (newBreed.isEmpty()) {
					JOptionPane.showMessageDialog(null, "This cannot be empty", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else {
					glass.setVisible(false);
					pet.setBreed(newBreed);
					petBreedField.setText(pet.getBreed());
				}
			}
			else
				glass.setVisible(false);
		}
		if(e.getSource() == medicalHistoryButton ) {
			glass.setVisible(true);
			String newMedicalHistory = JOptionPane.showInputDialog(null,"Enter Your New Pet Breed:","Edit Breed",JOptionPane.PLAIN_MESSAGE);
			
			if (newMedicalHistory != null) {
				newMedicalHistory = newMedicalHistory.trim();
				if (newMedicalHistory.isEmpty()) {
					JOptionPane.showMessageDialog(null, "This cannot be empty", "Error", JOptionPane.INFORMATION_MESSAGE);
					glass.setVisible(false);
				}
				else {
					glass.setVisible(false);
					pet.setMedicalHistory(newMedicalHistory);
					petMedicalHistoryField.setText(pet.getMedicalHistory());
				}
			}
			else
				glass.setVisible(false);
		}
	}

}

