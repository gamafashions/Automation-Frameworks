package GaneshPakage;

public class User {
	private int id;
	private String username;
	private String email;
	private Profile profile;
	private String[] roles;
	private boolean is_active;
	private String created_at;
	private String last_login;
	
	public int getId() {
		return id;
	}
	
	public String getUsername() {
		return username;
	}
	
	public String getEmail() {
		return email;
	}
	
	public Profile getProfile() {
		return profile;
	}
	
	public String[] getRoles() {
		return roles;
	}
	
	public boolean getIsActive() {
		return is_active;
	}
	
	public String getCreatedAt() {
		return created_at;
	}
	
	public String getLastLogin() {
		return last_login;
	}
	

}
