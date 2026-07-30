package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class UserReviewPage implements ActionListener {
	
	private JLabel titleLabel;
	private JFrame frame;
	
	private JPanel titlePanel;
	private JPanel ratingPanel;
	private JPanel commentPanel;
	
	private JPanel buttonPanel;
	private JButton backButton;
	private JButton submitButton;
	
	private JButton[] starButton;
	private JButton oneStarButton;
	private JButton twoStarButton;
	private JButton threeStarButton;
	private JButton fourStarButton;
	private JButton fiveStarButton;
	
	private JTextArea commentArea;
	
	private int stars;
	private User user;
	
	public UserReviewPage(User user) {
		this.user =  user;
		stars = 0;
		frame = new JFrame("Rate Our Service");
		
		commentArea = new JTextArea(4, 20);
		commentArea.setFont(new Font("SansSerif", Font.BOLD, 17));
		
		commentPanel = new JPanel();
        commentPanel.setLayout(new BorderLayout());
        commentPanel.setBorder(BorderFactory.createTitledBorder("Your Comment"));
        commentPanel.add(new JScrollPane(commentArea), BorderLayout.CENTER);
		
        //Title
        titleLabel = new JLabel("🌟 Rate Our Service 🌟");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 27));
        titleLabel.setForeground(new Color(50, 50, 150));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setVerticalAlignment(JLabel.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(40, 10, 10, 10));
        // Create a container panel for the title to ensure proper background
        titlePanel = new JPanel(new BorderLayout());
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        
		 // Configure rating button panel
		ratingPanel = new JPanel();
		ratingPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 1));
		ratingPanel.setBackground(new Color(240, 240, 240));
		ratingPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 10));
		
	    oneStarButton = new JButton("☆");
	    twoStarButton = new JButton("☆");
	    threeStarButton = new JButton("☆");
	    fourStarButton = new JButton("☆");
	    fiveStarButton = new JButton("☆");
	    
	    starButton = new JButton[5];
	    starButton[0] = oneStarButton;
	    starButton[1] = twoStarButton;
	    starButton[2] = threeStarButton;
	    starButton[3] = fourStarButton;
	    starButton[4] = fiveStarButton;
	    
	    for (JButton starButton : starButton) {
	    	starButton.setFont(new Font("SansSerif", Font.PLAIN, 32));
	    	starButton.setForeground(Color.GRAY);
	    	starButton.setFocusable(false);
	    	starButton.addActionListener(this);
	    	starButton.setContentAreaFilled(false);
	    	starButton.setFocusPainted(false);
	    	starButton.setBorderPainted(false);
	    	ratingPanel.add(starButton);
	    }
	    titlePanel.add(ratingPanel,BorderLayout.SOUTH);
	    
	    // Configure button panel
	    buttonPanel = new JPanel();
	    buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Horizontal gap 20, vertical gap 5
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
        
        // Frame settings
        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(commentPanel, BorderLayout.CENTER);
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
			new RatingPage(user);
			
		}
		if (e.getSource() == submitButton){
			if (stars == 0) {
				JOptionPane.showMessageDialog(null, "Please select a star rating.");
			}
			else {
				System.out.print(commentArea.getText().trim());
				System.out.print(commentArea.getText().trim().replace("\n", "\\n"));
				String comment = commentArea.getText().trim().replace("\n", "\\n").replace("\r", "");
				Rating rate = new Rating(stars, comment);
				rate.saveRating();
		        JOptionPane.showMessageDialog(null, "Thanks for your review!");
		        frame.dispose();
		        new WelcomePage(user);
			}
		}
		
		
		if (e.getSource() == oneStarButton) {
			stars = 1;
			for (int i = 0; i < 5; i++) {
				if (i < stars) {
		            starButton[i].setText("★");
		            starButton[i].setForeground(new Color(255, 204, 0)); // Gold
		        } else {
		            starButton[i].setText("☆");
		            starButton[i].setForeground(Color.GRAY);
		        }
	        }
		}
		if (e.getSource() == twoStarButton) {
			stars = 2;
			for (int i = 0; i < 5; i++) {
				if (i < stars) {
		            starButton[i].setText("★");
		            starButton[i].setForeground(new Color(255, 204, 0)); // Gold
		        } else {
		            starButton[i].setText("☆");
		            starButton[i].setForeground(Color.GRAY);
		        }
	        }
		}
		if (e.getSource() == threeStarButton) {
			stars = 3;
			for (int i = 0; i < 5; i++) {
				if (i < stars) {
		            starButton[i].setText("★");
		            starButton[i].setForeground(new Color(255, 204, 0)); // Gold
		        } else {
		            starButton[i].setText("☆");
		            starButton[i].setForeground(Color.GRAY);
		        }
	        }
		}
		if (e.getSource() == fourStarButton) {
			stars = 4;
			for (int i = 0; i < 5; i++) {
				if (i < stars) {
		            starButton[i].setText("★");
		            starButton[i].setForeground(new Color(255, 204, 0)); // Gold
		        } else {
		            starButton[i].setText("☆");
		            starButton[i].setForeground(Color.GRAY);
		        }
	        }
		}
		if (e.getSource() == fiveStarButton) {
			stars = 5;
			for (int i = 0; i < 5; i++) {
				if (i < stars) {
		            starButton[i].setText("★");
		            starButton[i].setForeground(new Color(255, 204, 0)); // Gold
		        } else {
		            starButton[i].setText("☆");
		            starButton[i].setForeground(Color.GRAY);
		        }
	        }
		}
	}
}