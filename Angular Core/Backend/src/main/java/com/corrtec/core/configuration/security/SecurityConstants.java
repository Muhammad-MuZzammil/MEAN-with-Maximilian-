package com.corrtec.core.configuration.security;


public class SecurityConstants {
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";
    public static final String SIGN_UP_URL = "/login";
    
    
    public static final String CLIENT_ID = "corrrisk-client";
    public static final String SECRET = "SecretKeyToGenJWTs";
    public static final String GRANT_TYPE_PASSWORD = "password";
    public static final String AUTHORIZATION_CODE = "authorization_code";
    public static final String REFRESH_TOKEN = "refresh_token";
    public static final String IMPLICIT = "implicit";
    public static final String SCOPE_READ = "read";
    public static final String SCOPE_WRITE = "write";
    public static final String TRUST = "trust";
    public static final int ACCESS_TOKEN_VALIDITY_SECONDS =  1 * (60*60); // 1 hour
    public static final int FREFRESH_TOKEN_VALIDITY_SECONDS = 3 * (60*60); // 3 hours
    
}
