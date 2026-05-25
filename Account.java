package it.uf.museo;

public class Account {
    private final String username;
    private final String email;
    private String password;

    public Account(String username, String email, String password) {
        if (username == null || username.isBlank()) throw new IllegalArgumentException("username vuoto");
        if (email == null || email.isBlank()) throw new IllegalArgumentException("email vuota");
        if (password == null || password.isBlank()) throw new IllegalArgumentException("password vuota");
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public String getUsername() {
    	return username;
    	}
    
    public String getEmail() {
    	return email;
    	}
    
    public String getPassword() {
    	return password;
    	}
    
    public void setPassword(String nuovaPassword) {
        if (nuovaPassword == null || nuovaPassword.isBlank()) throw new IllegalArgumentException("password vuota");
        this.password = nuovaPassword;
    }
}
