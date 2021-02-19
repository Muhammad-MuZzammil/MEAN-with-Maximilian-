package com.corrtec.core.security.user;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class LoginCredentials {
	@NotBlank
	@Size( max = 60)
	private String username;

	@NotBlank
	@Size( max = 40)
	private String password;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
