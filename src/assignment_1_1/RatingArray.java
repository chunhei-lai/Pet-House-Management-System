package assignment_1_1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class RatingArray {
	
private static final String REVIEW_FILE = "review.txt";
	
	// Instance Variable
	private ArrayList<Rating> ratings;
	// Getter
	public ArrayList<Rating> getRatingsArray(){
		return ratings;
	}
	// Setter
	public void setRatingsArray(ArrayList<Rating> ratings) {
		this.ratings = ratings;
	}
	// Constructor
	public RatingArray() {
		ratings = new ArrayList<Rating>();
	}
	
	// Load all ratings from the file
    public void loadRatings() {
    	File userFile = new File(REVIEW_FILE);
        ArrayList<Rating> rating = new ArrayList<Rating>();
        
        try (Scanner inputFile = new Scanner(userFile)) {
        	while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine().trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length != 2) continue;
                
                rating.add(fromFileString(line));
            }
        } catch (FileNotFoundException e) {
        	System.err.println("Error reading ratings: " + e.getMessage());
        }
        setRatingsArray(rating);
    }
    public Rating fromFileString(String line) {
        String[] parts = line.split("\\|", 2);
        int stars = Integer.parseInt(parts[0]);
        String comment = parts.length > 1 ? parts[1] : "";
        System.out.print(comment);
        return new Rating(stars, comment.replace("\\n", "\n"));
    }
    
	// compute overall
	public double computeAverageRating() {
        if (ratings.isEmpty())
            return 0.0;
        double total = 0;
        for (Rating r : ratings) 
            total += r.getStars();
        return total / ratings.size();
    }
    
	// Method to get stars as string (e.g., ★★★☆☆)
    public String getStarString(double average) {
    	int stars = (int) Math.round(average);
        String str = new String();
        for (int i = 0; i < stars; i++) {
            str += "★";
        }
        for (int i = stars; i < 5; i++) {
            str += "☆";
        }
        return str;
    }
}
