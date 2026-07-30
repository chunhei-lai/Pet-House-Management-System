package assignment_1_1;

public class Service {
	// Instance
	private String name;
	private double price;
	private String description;
	private boolean choosen;
	
	// Getter
	public String getName() {
		return name;
	}
	public double getPrice() {
		return price;
	}
	public String getDescription() {
		return description;
	}
	public boolean getChoosen() {
		return choosen;
	}
	
	// Setter
	public void setName(String name) {
		this.name = name;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public void setChoosen(boolean choosen) {
		this.choosen = choosen;
	}
	
	// Constructor
	public Service(String name,double price, String description) {
		this.name = name;
		this.price = price;
		this.description = description;
		this.choosen = false;
	}

}