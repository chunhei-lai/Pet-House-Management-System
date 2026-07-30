package assignment_1_1;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class RatingPage implements ActionListener{
	
	private JFrame frame;
	private JPanel titlePanel;
	private JLabel titleLabel;
	private JLabel averageStarLabel;
	private JLabel avarageRateLabel;
	private JPanel buttonPanel;
	private JButton backButton;
	private JButton reviewButton;
	private JPanel commentPanel;
	private JTextArea[] commentArea;
	
	private RatingArray ratings;
	private ArrayList<Rating> ratingsArray;
	private String averageStarString;
	private double averagerating;
	private User user;
	
	public RatingPage(User user) {
		this.user = user;
		
		ratings = new RatingArray();
		ratings.loadRatings();
		ratingsArray = ratings.getRatingsArray();
		averagerating = ratings.computeAverageRating();
		averageStarString = ratings.getStarString(averagerating);
		
		frame = new JFrame("Review");
		
		titleLabel = new JLabel("🌟 Average Rating 🌟");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 27));
        titleLabel.setForeground(new Color(50, 50, 150));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setVerticalAlignment(JLabel.CENTER);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(40, 10, 20, 10)); // top, left, bottom, right

        avarageRateLabel = new JLabel(String.format("%.2f", averagerating) );
        avarageRateLabel.setFont(new Font("SansSerif", Font.BOLD,70));
        avarageRateLabel.setForeground(new Color(50, 50, 150));
        avarageRateLabel.setHorizontalAlignment(JLabel.CENTER);
        avarageRateLabel.setVerticalAlignment(JLabel.CENTER);
        avarageRateLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10)); // top, left, bottom, right
        
        averageStarLabel = new JLabel(averageStarString);
        averageStarLabel.setFont(new Font("SansSerif", Font.PLAIN, 40));
        averageStarLabel.setHorizontalAlignment(JLabel.CENTER);
        averageStarLabel.setVerticalAlignment(JLabel.CENTER);
        averageStarLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 10));
        
        
        titlePanel = new JPanel(new BorderLayout());
        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(avarageRateLabel, BorderLayout.CENTER);
        titlePanel.add(averageStarLabel, BorderLayout.SOUTH);
        
        commentPanel = new JPanel();
        commentPanel.setLayout(new BoxLayout(commentPanel, BoxLayout.Y_AXIS));
        commentPanel.setBackground(new Color(238, 238, 238));
        commentPanel.setAlignmentX(Component.LEFT_ALIGNMENT); // Important!
        commentPanel.setBorder(BorderFactory.createCompoundBorder(
		        BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
		        BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        
        
        commentArea = new JTextArea[ratingsArray.size()];
        
        for (int i = 0; i < ratingsArray.size(); i++) {
        	
        	//comment
        	String comments = ratingsArray.get(i).getComment();
        	
        	// Configure text area
        	commentArea[i] = new JTextArea();
        	commentArea[i].setBackground(new Color(238, 238, 238));
        	commentArea[i].setFont(new Font("Verdana", Font.PLAIN, 14));
        	commentArea[i].setFocusable(false);
        	commentArea[i].setEditable(false);
        	commentArea[i].setLineWrap(true);
        	commentArea[i].setWrapStyleWord(true);
        	commentArea[i].setText(comments);
        	commentArea[i].setBorder(BorderFactory.createCompoundBorder(
	                BorderFactory.createEmptyBorder(5, 5, 5, 5),
	                BorderFactory.createLineBorder(Color.LIGHT_GRAY)));
            
            // Force the JTextArea to calculate its preferred size
            commentArea[i].setSize(510, Short.MAX_VALUE);  // Width max, height flexible
	    	commentArea[i].setPreferredSize(commentArea[i].getPreferredSize());  // Auto-fit
	    	
	    	JPanel itemPanel = new JPanel();
	    	itemPanel.setBackground(new Color(238, 238, 238));
	    	itemPanel.add(commentArea[i]);
	    	itemPanel.setMaximumSize(itemPanel.getPreferredSize());
	    	commentPanel.add(itemPanel);
        }
        
        // Configure button panel
	    buttonPanel = new JPanel();
	    buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // Horizontal gap 20, vertical gap 5
	    buttonPanel.setBackground(new Color(240, 240, 240));
	    buttonPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY), 
                BorderFactory.createEmptyBorder(10, 0, 10, 0)));
        
	    backButton = new JButton("Back");
	    reviewButton = new JButton("Write A Review");
	    
        backButton.setFocusable(false);
        backButton.addActionListener(this);
        buttonPanel.add(backButton);
        
        reviewButton.setFocusable(false);
        reviewButton.addActionListener(this);
        buttonPanel.add(reviewButton);
        
        //FRAME 
        frame.add(titlePanel, BorderLayout.NORTH);
        frame.add(new JScrollPane(commentPanel), BorderLayout.CENTER); 
        frame.add(buttonPanel, BorderLayout.SOUTH);
        
        // Frame settings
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
			new WelcomePage(user);
		}
		if (e.getSource() == reviewButton) {
			frame.dispose();
			new UserReviewPage(user);
		}
		
	}
	
	

}
