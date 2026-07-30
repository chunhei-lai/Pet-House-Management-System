package assignment_1_1;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Rating {
	
private static final String REVIEW_FILE = "review.txt";
	
	// Instance Variable
	private int stars; // valid values: 1 to 5
	private String comment;
	
	// Getter
    public int getStars() {
        return stars;
    }
    public String getComment() {
    	return comment;
    }
    
    // Setter with validation
    public void setStars(int stars) {
        if ((stars < 1 || stars > 5) && stars != -1) 
            throw new IllegalArgumentException("Rating must be between 1 and 5 stars.");
        this.stars = stars;
    }
    public void setComment(String comment) {
    	this.comment = comment;
    }
    
    // Constructor
    public Rating(int stars,String comment) {
        setStars(stars);
        this.comment = comment;
    }
    
    // save to file
    public String toFileString() {
        return stars + "|" + comment;
    }
    public void saveRating() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(REVIEW_FILE,true))) {
            pw.println(toFileString());
			pw.close();
        } catch (IOException e) {
            System.out.println("Error saving rating: " + e.getMessage());
        }
    }
}

