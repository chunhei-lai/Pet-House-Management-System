package assignment_1_1;

public class person {
	// Instance Variable
	protected String username;
	protected String password;
	
	// Getter
	public String getName() {
		return username;
	}
	public String getPassword() {
		return password;
	}
	
	// Setter
	public void setName(String theName) {
		username = theName;
	}
	public void setPassword(String thePassword) {
		password = thePassword;
	}
	
	// constructor with 2 parameters
	public person(String username, String password) {
		this.username = username;
		this.password = password;
	}
	
	// Authentication methods
	public boolean matchUserId(String userId) {
		return this.username.equals(userId);
	}
	public boolean matchPassword(String password) {
		return this.password.equals(password);
	}

}
