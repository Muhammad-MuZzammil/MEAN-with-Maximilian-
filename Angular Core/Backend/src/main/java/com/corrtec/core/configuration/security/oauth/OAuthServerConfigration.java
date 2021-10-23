package com.corrtec.core.configuration.security.oauth;

import java.util.Arrays;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.config.annotation.configurers.ClientDetailsServiceConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configuration.AuthorizationServerConfigurerAdapter;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableAuthorizationServer;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
import org.springframework.security.oauth2.config.annotation.web.configuration.ResourceServerConfigurerAdapter;

import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerEndpointsConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerSecurityConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configurers.ResourceServerSecurityConfigurer;
import org.springframework.security.oauth2.provider.client.ClientCredentialsTokenEndpointFilter;
import org.springframework.security.oauth2.provider.client.ClientDetailsUserDetailsService;
import org.springframework.security.oauth2.provider.error.OAuth2AccessDeniedHandler;
import org.springframework.security.oauth2.provider.token.DefaultTokenServices;
import org.springframework.security.oauth2.provider.token.RemoteTokenServices;
import org.springframework.security.oauth2.provider.token.TokenEnhancer;
import org.springframework.security.oauth2.provider.token.TokenEnhancerChain;
import org.springframework.security.oauth2.provider.token.TokenStore;
import org.springframework.security.oauth2.provider.token.store.InMemoryTokenStore;
import org.springframework.security.oauth2.provider.token.store.JwtAccessTokenConverter;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import com.corrtec.core.configuration.security.SecurityConstants;
import com.corrtec.core.security.user.UserDetailsServiceImpl;

@ConditionalOnProperty(prefix = "corrteccore", name = "securityType", havingValue = "oAuth", matchIfMissing=false)
@Configuration
public class OAuthServerConfigration {
		
	
	private static final String SERVER_RESOURCE_ID = "corrrisk-oauth-server";

	
	/****************** Authorization Server Configurer Adaptor*************************************************************/
	@ConditionalOnProperty(prefix = "corrteccore", name = "securityType", havingValue = "oAuth" , matchIfMissing=false)
	@Configuration
	@EnableAuthorizationServer
	
	protected class AuthServerOAuth2Config extends AuthorizationServerConfigurerAdapter {
		
		
		@Autowired
	    @Qualifier("authenticationManagerBean")
	    private AuthenticationManager authenticationManager;
		
		
		@Autowired
	    UserDetailsServiceImpl userDetailsService;
		
	    @Bean
	    public JwtAccessTokenConverter accessTokenConverter() {
	        JwtAccessTokenConverter converter = new JwtAccessTokenConverter();
	        converter.setSigningKey(SecurityConstants.SECRET);
	        return converter;
	    }
		
	    @Bean
	    public TokenStore tokenStore() {
	        //return new JwtTokenStore(accessTokenConverter());
	    	return new InMemoryTokenStore();
	    }
		
//	    @Override
//	    public void configure(AuthorizationServerEndpointsConfigurer endpoints) throws Exception {
//	        endpoints.tokenStore(tokenStore())
//	                 .accessTokenConverter(accessTokenConverter())
//	                 .authenticationManager(authenticationManager);
//	    }
		
		@Override
	    public void configure(AuthorizationServerEndpointsConfigurer endpoints) throws Exception {
	        TokenEnhancerChain tokenEnhancerChain = new TokenEnhancerChain();
	        tokenEnhancerChain.setTokenEnhancers(Arrays.asList(tokenEnhancer(), accessTokenConverter()));
	        System.out.println("oAuth Area");
	       
	        endpoints.tokenStore(tokenStore())
	                 .authenticationManager(authenticationManager);

	        
//	        endpoints.tokenStore(tokenStore())
//	                 .tokenEnhancer(tokenEnhancerChain)
//	                 .authenticationManager(authenticationManager)
//	                 .userDetailsService(userDetailsService);;
	        
	                
	    }
		
	 
		@Override
	    public void configure(AuthorizationServerSecurityConfigurer security) throws Exception {
	       security.allowFormAuthenticationForClients()
	       		   .tokenKeyAccess("permitAll()")
	       		   .checkTokenAccess("isAuthenticated()");
	    }
	 

	 
	    @Bean
	    public TokenEnhancer tokenEnhancer() {
	        return new CustomTokenEnhancer();
	    }
	    
	    @Bean
	    @Primary
	    public DefaultTokenServices tokenServices() {
	        DefaultTokenServices defaultTokenServices = new DefaultTokenServices();
	        defaultTokenServices.setTokenStore(tokenStore());
	        defaultTokenServices.setSupportRefreshToken(true);
	        return defaultTokenServices;
	    }
	    
	    @Override
	    public void configure(ClientDetailsServiceConfigurer clients) throws Exception {
	       clients.inMemory()
	       		  .withClient(SecurityConstants.CLIENT_ID)
	       		  .secret(SecurityConstants.SECRET)
	       		  .scopes(SecurityConstants.SCOPE_READ, 
	       				  SecurityConstants.SCOPE_WRITE, 
	       				  SecurityConstants.TRUST)
	       		  .authorities("ROLE_ADMIN", "ROLE_CLIENT", "ROLE_TRUSTED_CLIENT")
	       		  .authorizedGrantTypes(SecurityConstants.GRANT_TYPE_PASSWORD, 
					       				SecurityConstants.AUTHORIZATION_CODE, 
					       				SecurityConstants.REFRESH_TOKEN, 
					       				SecurityConstants.IMPLICIT)
	       		  .resourceIds(SERVER_RESOURCE_ID)
	       		  .accessTokenValiditySeconds(SecurityConstants.ACCESS_TOKEN_VALIDITY_SECONDS)
	       		  .refreshTokenValiditySeconds(SecurityConstants.FREFRESH_TOKEN_VALIDITY_SECONDS);
	       		  //.withClientDetails(userDetailsService);

	    }
	    
	    
	}
	
	
	/****************** Resource Server Configurer Adaptor*************************************************************/
	@ConditionalOnProperty(prefix = "corrteccore", name = "securityType", havingValue = "oAuth" , matchIfMissing=false)
	@Configuration
	@EnableResourceServer
	protected class ResourceServerOAuth2Config extends ResourceServerConfigurerAdapter {
		
		@Autowired
		AuthServerOAuth2Config auth;
		
				
		@Override
		public void configure(ResourceServerSecurityConfigurer resources) {
			resources.resourceId(SERVER_RESOURCE_ID).stateless(false);
		}

		@Override
		public void configure(HttpSecurity http) throws Exception {
	        http.
	                anonymous().disable()
	                .authorizeRequests()
	                .antMatchers("/oauth/token").permitAll()
	                .antMatchers("/api/**").authenticated()
	                .and().exceptionHandling().accessDeniedHandler(new OAuth2AccessDeniedHandler());
		}
		
	 
	    /*
	     * Instead of using a TokenStore in our Resource Server, we can use RemoteTokeServices:
	     * Note that:
	     *  *This RemoteTokenService will use CheckTokenEndPoint on Authorization Server to validate AccessToken and obtain Authentication object from it.
	     *  *The can be found at AuthorizationServerBaseURL /oauth/check_token
	     *  *The Authorization Server can use any TokenStore type [JdbcTokenStore, JwtTokenStore, …] – this won’t affect the RemoteTokenService or Resource server.
	     *  
	     * */
	    //@Primary
	    @Bean
	    public RemoteTokenServices tokenService() {
	        RemoteTokenServices tokenService = new RemoteTokenServices();
	        tokenService.setCheckTokenEndpointUrl(
	          "http://localhost:8082/oauth/token");
	        tokenService.setClientId(SecurityConstants.CLIENT_ID);
	        tokenService.setClientSecret(SecurityConstants.SECRET);
	        return tokenService;
	    }
	    
	    
	    
	    /*
	     * This Bean is commit since Auth and Resource server both are same
	     * If Auth and Resource are deployed on different server then
	     * Below commit Beans would be implemented here.
	     * */
	    
//	    @Bean
//	    public TokenStore tokenStore() {
//	        return new JwtTokenStore(accessTokenConverter());
//	    }
	 
//	    @Bean
//	    public JwtAccessTokenConverter accessTokenConverter() {
//	        JwtAccessTokenConverter converter = new JwtAccessTokenConverter();
//	        converter.setSigningKey("123");
//	        return converter;
//	    }
	 
//	    @Bean
//	    @Primary
//	    public DefaultTokenServices tokenServices() {
//	        DefaultTokenServices defaultTokenServices = new DefaultTokenServices();
//	        defaultTokenServices.setTokenStore(tokenStore());
//	        return defaultTokenServices;
//	    }
	}

	
	/****************** Web Security Configurer Adaptor*************************************************************/
	@Configuration
	@EnableWebSecurity
	public class WebSecurityConfig extends WebSecurityConfigurerAdapter {
		
	    @Autowired
	    UserDetailsServiceImpl userDetailsService;
	    
	    @Override
	    public void configure(AuthenticationManagerBuilder authenticationManagerBuilder) throws Exception {
	        authenticationManagerBuilder
	                .userDetailsService(new ClientDetailsUserDetailsService(userDetailsService))
	                .passwordEncoder(passwordEncoder());
	    }
	 
	    @Bean
	    @Override
	    public AuthenticationManager authenticationManagerBean() throws Exception {
	        return super.authenticationManagerBean();
	    }
	 
	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }
	    
	    @Override
	    protected void configure(HttpSecurity http) throws Exception {
	    	
	        http.addFilterAfter(clientCredentialsTokenEndpointFilter(), BasicAuthenticationFilter.class)
	        .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
	        
	             
	       
	    }
	    
	    public ClientCredentialsTokenEndpointFilter clientCredentialsTokenEndpointFilter() throws Exception {
	        ClientCredentialsTokenEndpointFilter tokenEndpointFilter = new ClientCredentialsTokenEndpointFilter();
	        tokenEndpointFilter.setAuthenticationManager(authenticationManagerBean());
	        return tokenEndpointFilter;
	    }

	}
	
	
	
	
}
