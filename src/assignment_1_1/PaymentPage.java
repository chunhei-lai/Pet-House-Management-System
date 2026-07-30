package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class PaymentPage implements ActionListener{
	
	private Appointment app;
	private Pet pet;
	private User user;
	private ArrayList<Service> ser;
	
	
	private JFrame frame;
	private JLabel titleLabel;
	private JPanel titlePanel;
	
	private JPanel buttonPanel;
	
	private JPanel tPanel; // Invoice title panel
    private JPanel totalPanel; // Invoice total price panel
    private JPanel receiptPanel; // Panel for invoice-related components
    private JPanel voucherPanel; // Voucher input panel
    private JPanel methodPanel; // Payment method selection panel
    private JPanel combinePanel; // Combines voucher and payment method panels
    private JPanel centerPanel; // Main center panel for receipt and inputs
	
	private JButton cancelButton;
	private JButton backButton;
	private JButton payButton;
	private JButton ok; // Voucher code submission button
    private JTextField voucherField; // Voucher code input
    private JLabel voucherMessageLabel; // Voucher status message
    private JLabel methodLabel; // Payment method label
	
    private JTextArea[] textAreas; // Text areas for service details
    private JTextArea receiptTitle; // Invoice title text area
    private JTextArea totalPrice;
    private JLabel voucherLabel;
	
	private JComboBox<String> paymentComboBox;
	
	public PaymentPage(Pet pet, User user) {
		this.pet = pet;
		this.user = user;
		app = pet.getAppointment();
		ser = app.getServices();
		// Compute initial cost
		double Price = app.getPayment().computeCost(app.getServices());
		app.getPayment().setCost(Price);
		
		
		frame = new JFrame("Payment");
		textAreas = new JTextArea[ser.size()];
		
		// Configure receipt panel for invoice
		receiptPanel = new JPanel();
		receiptPanel.setLayout(new BoxLayout(receiptPanel, BoxLayout.Y_AXIS));
		receiptPanel.setBackground(new Color(238, 238, 238));
		receiptPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
		receiptPanel.setBorder(BorderFactory.createCompoundBorder(
		        BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
		        BorderFactory.createEmptyBorder(5, 10, 5, 10)));
		
		// Configure invoice title
		receiptTitle = new JTextArea(1,55);
		receiptTitle.setBackground(new Color(238, 238, 238));
		receiptTitle.setFont(new Font("Monospaced", Font.PLAIN, 14));
		receiptTitle.setEditable(false);
		receiptTitle.setLineWrap(true);
		receiptTitle.setWrapStyleWord(true);
		receiptTitle.setText(String.format("%-45s %10s", "SERVICE", "PRICE") + 
                "\n----------------------------------------------------------");
		receiptTitle.setSize(510, Short.MAX_VALUE);
		receiptTitle.setPreferredSize(receiptTitle.getPreferredSize());

		tPanel = new JPanel(new BorderLayout());
		tPanel.setBackground(new Color(238, 238, 238));
		tPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
		tPanel.add(receiptTitle, BorderLayout.CENTER);
		tPanel.setMaximumSize(tPanel.getPreferredSize());
		receiptPanel.add(tPanel);
		
		// Add services
		for (int i = 0; i < ser.size(); i++) {
            textAreas[i] = new JTextArea();
         
            // Configure text area
            textAreas[i].setBackground(new Color(238, 238, 238));
            textAreas[i].setFont(new Font("Monospaced", Font.PLAIN, 14));
            textAreas[i].setFocusable(false);
            textAreas[i].setEditable(false);
            textAreas[i].setLineWrap(true);
            textAreas[i].setWrapStyleWord(true);
            String str = String.format("%-45s RM%10.2f", 
                    ser.get(i).getName(), 
                    (double)ser.get(i).getPrice());
            textAreas[i].setText(str);
            
	    	textAreas[i].setSize(510, Short.MAX_VALUE);
	    	textAreas[i].setPreferredSize(textAreas[i].getPreferredSize());

            
            // Add components to service panel
            if (ser.get(i).getChoosen()) {
                JPanel itemPanel = new JPanel();
                itemPanel.setBackground(new Color(238, 238, 238));
                itemPanel.add(textAreas[i]);
                itemPanel.setMaximumSize(itemPanel.getPreferredSize());
                receiptPanel.add(itemPanel);
            }
        }
		
		// Configure total price
		totalPrice = new JTextArea(1,55);
		totalPrice.setBackground(new Color(238, 238, 238));
		totalPrice.setFont(new Font("Monospaced", Font.PLAIN, 14));
		totalPrice.setEditable(false);
		totalPrice.setLineWrap(true);
		totalPrice.setWrapStyleWord(true);
		String totalLine = String.format("%-45s RM%10.2f", "TOTAL", Price);
	    totalPrice.setText("----------------------------------------------------------\n" + totalLine);
	    totalPrice.setSize(510, Short.MAX_VALUE);
	    totalPrice.setPreferredSize(totalPrice.getPreferredSize());

	    totalPanel = new JPanel(new BorderLayout());
	    totalPanel.setBackground(new Color(238, 238, 238));
	    totalPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
	    totalPanel.add(totalPrice, BorderLayout.CENTER);
	    totalPanel.setMaximumSize(totalPanel.getPreferredSize());
	    receiptPanel.add(totalPanel);
	    
	    // Configure voucher input panel
        voucherPanel = new JPanel();
        voucherPanel.setLayout(null);
        voucherPanel.setPreferredSize(new Dimension(0,50));
        voucherPanel.setBackground(new Color(240, 240, 240));
        voucherPanel.add(Box.createVerticalGlue());
        
        voucherLabel = new JLabel("Voucher: ");
        voucherLabel.setFont(new Font(null, Font.BOLD,17));
        voucherLabel.setBounds(20,13,180,25);
        
        voucherField = new JTextField();
        voucherField.setBounds(105, 15, 200, 25);
        
        ok = new JButton("OK");
        ok.setFocusable(false);
        ok.addActionListener(this);
        ok.setBounds(305,15,60,24);
        
        voucherMessageLabel = new JLabel();
        voucherMessageLabel.setBounds(400,8,200,35);
        voucherMessageLabel.setFont(new Font(null, Font.BOLD,17));
        voucherMessageLabel.setForeground(Color.red);
        
        voucherPanel.add(voucherLabel);
        voucherPanel.add(voucherField);
        voucherPanel.add(ok);
        voucherPanel.add(voucherMessageLabel);
        
        // Configure payment method selection
        methodLabel = new JLabel("Choose Payment Method:");
        methodLabel.setFont(new Font(null,Font.BOLD, 17));
        
        String[] paymentMethods = {"Credit Card", "PayPal", "Digital E-Wallet"};
        paymentComboBox = new JComboBox<>();
        for (String method : paymentMethods) {
        	paymentComboBox.addItem(method);
        }
        paymentComboBox.setFont(new Font(null,Font.BOLD, 16));
        paymentComboBox.setFocusable(false);
        paymentComboBox.addActionListener(this);
        
        methodPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		methodPanel.add(methodLabel);
		methodPanel.add(paymentComboBox);
		methodPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 10));
        
		// Combine voucher and payment method panels
		combinePanel = new JPanel(new BorderLayout());
		combinePanel.add(methodPanel,BorderLayout.NORTH);
		combinePanel.add(voucherPanel,BorderLayout.SOUTH);
		combinePanel.setBorder(BorderFactory.createCompoundBorder(
		        BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
		        BorderFactory.createEmptyBorder(5, 10, 5, 10)));
		
		// Combine receipt and input panels
        centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(new  JScrollPane(receiptPanel),BorderLayout.NORTH);
        centerPanel.add(combinePanel,BorderLayout.SOUTH);
        
        // Configure button panel
	    buttonPanel = new JPanel();
	    buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Horizontal gap 20, vertical gap 5
	    buttonPanel.setBackground(new Color(240, 240, 240));
	    buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
                BorderFactory.createEmptyBorder(10, 0, 10, 0)));
        
	    backButton = new JButton("Back");
	    payButton = new JButton("Pay");
	    cancelButton  = new JButton("Cancel");
	    
        backButton.setFocusable(false);
        backButton.addActionListener(this);
        buttonPanel.add(backButton);
        
        cancelButton.setFocusable(false);
        cancelButton.addActionListener(this);
        buttonPanel.add(cancelButton);
        
        
        payButton.setFocusable(false);
        payButton.addActionListener(this);
        buttonPanel.add(payButton);

		//Title
        titleLabel = new JLabel("Payment");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 27));
        titleLabel.setForeground(new Color(50, 50, 150));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setVerticalAlignment(JLabel.CENTER);
		// Add padding and border to title
        titleLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(200, 200, 220)), // Bottom border
            BorderFactory.createEmptyBorder(15, 0, 15, 0) // Vertical padding
        ));
        titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(240, 240, 255)); // Light blue-gray background
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        
        
        // Frame settings
        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 650);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null); // Center window
        frame.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		double newPrice;
		if (e.getSource() == cancelButton) {
    		frame.dispose();
			new WelcomePage(user);
        }
		if (e.getSource() == ok) {
			String voucherCode = voucherField.getText().trim();
			if (!voucherCode.isEmpty()) {
				if(pet.getAppointment().getPayment().matchVoucherCode(voucherCode,"ILOVEPET")) {
					
					pet.getAppointment().getPayment().setHasVoucher(true);
					newPrice = pet.getAppointment().getPayment().computeCost(app.getServices());
					pet.getAppointment().getPayment().setFinalPrice(newPrice);
					
					String priceFormated = String.format("RM%10.2f",newPrice);
					voucherMessageLabel.setText(priceFormated + "(-10%)");
				}
				else
					JOptionPane.showMessageDialog(null, "Invalid Code", "Error", JOptionPane.WARNING_MESSAGE);
			}
		}
		else if (e.getSource() == backButton) {
			frame.dispose();
			new TimeSlotPage(pet,user);
        }
    	else if (e.getSource() == payButton) {
    		int confirm = JOptionPane.showConfirmDialog(frame, "Are you comfirm?",
                    "Confirm Payment", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
            	newPrice = pet.getAppointment().getPayment().computeCost(app.getServices());
				pet.getAppointment().getPayment().setFinalPrice(newPrice);
				String payMethod = (String) paymentComboBox.getSelectedItem();
				pet.getAppointment().getPayment().setPaymentMethod(payMethod);
	        	if(new History().saveHistory(pet,user)) {
	        		frame.dispose();
		        	JOptionPane.showMessageDialog(null, "Payment Successful", "Payment Successful", JOptionPane.PLAIN_MESSAGE);
		        	new WelcomePage(user);
	        	}
	        	else {
	        		frame.dispose();
	        		JOptionPane.showMessageDialog(null, "Booking unsuccessful", "Booking unsuccessful", JOptionPane.PLAIN_MESSAGE);
	        		new WelcomePage(user);
	        	}
            }
    	} 
		
	}

}
