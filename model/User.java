package model;

public class User extends Person {
    private int user_id;
    private String email;
    private String password;
    
    public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
    
    public int getUser_id() {
		return user_id;
	}
    
    public String getEmail() {
		return email;
	}
    
    public void setEmail(String email) {
		this.email = email;
	}
    
    public void setPassword(String password) {
		this.password = password;
	}
    
    public void tampilkanUser() {
        System.out.println("User ID: " + user_id);
        System.out.println("Nama: " + getNama());
        System.out.println("Email: " + email);
    }
}