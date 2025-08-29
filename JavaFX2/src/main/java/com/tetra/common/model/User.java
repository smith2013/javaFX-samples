package com.tetra.common.model;
public class User {
    private Long id;
    private String username;
    private String email;
    
    // 생성자, getter, setter 생략
    public User(Long id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
    
    // getters and setters
    
}
