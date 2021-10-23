package com.corrtec.core.configuration.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;

import com.corrtec.core.common.metaobjects.systabletask.SysTableTaskModel;
 
public class TokenResponse {
	private String accessToken;
	private String refreshToken;
	private String type = "Bearer";
	private String username;
	private List<SysTableTaskModel> sysTableTaskModels;
	
	//private Collection<? extends GrantedAuthority> authorities;
 


 
	public String getRefreshToken() {
		return refreshToken;
	}

	public TokenResponse(String accessToken, String refreshToken, String username,
			List<SysTableTaskModel> sysTableTaskModels) {
		super();
		this.accessToken = accessToken;
		this.refreshToken = refreshToken;
		this.username = username;
		this.sysTableTaskModels = sysTableTaskModels;
	}

	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}

	public String getAccessToken() {
		return accessToken;
	}
 
	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}
 
	public String getTokenType() {
		return type;
	}
 
	public void setTokenType(String tokenType) {
		this.type = tokenType;
	}
 
	public String getUsername() {
		return username;
	}
 
	public void setUsername(String username) {
		this.username = username;
	}

	public List<SysTableTaskModel> getSysTableTaskModels() {
		return sysTableTaskModels;
	}

	public void setSysTableTaskModels(List<SysTableTaskModel> sysTableTaskModels) {
		this.sysTableTaskModels = sysTableTaskModels;
	}

	
	/*
	 * public Collection<? extends GrantedAuthority> getAuthorities() { return
	 * authorities; }
	 */
}
