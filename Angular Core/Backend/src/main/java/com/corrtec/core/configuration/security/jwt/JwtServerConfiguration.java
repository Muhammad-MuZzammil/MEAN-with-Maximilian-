package com.corrtec.core.configuration.security.jwt;

import java.io.IOException;
import java.util.Collections;
import java.util.Date;
import java.util.UUID;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import com.corrtec.core.security.user.UserDetailsServiceImpl;
import com.corrtec.core.security.user.UserPrinciple;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.configuration.security.SecurityConstants;
import com.corrtec.core.exception.CorrCustomException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;

@ConditionalOnProperty(prefix = "corrteccore", name = "securityType", havingValue = "jwt", matchIfMissing=true)
@Configuration
public class JwtServerConfiguration {
	
	private static final Logger logger = LoggerFactory.getLogger(JwtServerConfiguration.class);
	
	/*******MAIN - JWT TOKEN FILTER extends ONCEPERREQUESTFILTER ***/
	@ConditionalOnProperty(prefix = "corrteccore", name = "securityType", havingValue = "jwt", matchIfMissing=true)
	public class JwtAuthTokenFilter extends OncePerRequestFilter {
	 
		@Autowired
		private JwtProvider tokenProvider;
	 
		@Autowired
		private UserDetailsServiceImpl userDetailsService;
	 
		//private static final Logger logger = LoggerFactory.getLogger(JwtAuthTokenFilter.class);
	 
		@Override
		protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
				throws ServletException, IOException {
			try {
				String ipAddress = getClientIP(request);
				System.out.println("TEST INFO");
				//request.getSession().setAttribute("Secret", "Dont Tell To Anyone");
				
				logger.info("TEST CALL: doFilterInternal");
				logger.error("URL = " + request.getRequestURL());
				String jwt = getJwt(request);
												
				if (jwt != null && tokenProvider.validateJwtToken(jwt, ipAddress)) {
					String username = tokenProvider.getUserNameFromJwtToken(jwt, ipAddress);
	 
					UserDetails userDetails = userDetailsService.loadUserByUsername(username);
					UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
							userDetails, null, userDetails.getAuthorities());
					authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	 
					SecurityContextHolder.getContext().setAuthentication(authentication);
				}
			} 
			catch (ExpiredJwtException e) {
				response.sendError(401,"Session Expired. Please re-login.");
				return;
			}
			catch (Exception e) {
				logger.error("Can NOT set user authentication -> Message: {}", e);
				throw e;
			}
	 
			filterChain.doFilter(request, response);
		}
	 
		private String getJwt(HttpServletRequest request) {
			String authHeader = request.getHeader("Authorization");
	 
			if (authHeader != null && authHeader.startsWith("Bearer ")) {
				return authHeader.replace("Bearer ", "");
			}
	 
			return null;
		}
		
		private String getClientIP(HttpServletRequest request) {
		    String xfHeader = request.getHeader("X-Forwarded-For");
		    if (xfHeader == null){
		        return request.getRemoteAddr();
		    }
		    return xfHeader.split(",")[0];
		}
	}
	
	
	/***************** JWT AUTHENTICATION ENTRY POINT **********/
	@Component
	public class JwtAuthEntryPoint implements AuthenticationEntryPoint {
	 
	    //private static final Logger logger = LoggerFactory.getLogger(JwtAuthEntryPoint.class);
	    
	    @Override
	    public void commence(HttpServletRequest request,
	                         HttpServletResponse response,
	                         AuthenticationException e) 
	                        		 throws IOException, ServletException {
	    	
	        logger.error("Unauthorized error. Message - {}", e.getMessage());
	        response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Error -> Unauthorized");
	    }
	}
	
	
	/***************** JWT PROVIDER CLASS **********************/
	@Component
	public class JwtProvider {
	 
	    // private static final Logger logger = LoggerFactory.getLogger(JwtProvider.class);
	 
	    public String generateJwtToken(Authentication authentication, String ipAddress) {
	 
	        UserPrinciple userPrincipal = (UserPrinciple) authentication.getPrincipal();
	        System.out.println("aaaaaaaaaaaaaaaa"+SecurityConstants.SECRET + ipAddress);
	        return Jwts.builder()
			                .setSubject((userPrincipal.getUsername()))
			                .setIssuedAt(new Date())
			                .setExpiration(new Date((new Date()).getTime() + SecurityConstants.ACCESS_TOKEN_VALIDITY_SECONDS *1000))
			                .signWith(SignatureAlgorithm.HS512, SecurityConstants.SECRET + ipAddress)
			                .compact();
	        
	        
	    }
	    
	    public String generateRefreshToken(Authentication authentication, String ipAddress) {
//	        if (StringUtils.isBlank(userContext.getUsername())) {
//	            throw new IllegalArgumentException("Cannot create JWT Token without username");
//	        }
	    	
	    	UserPrinciple userPrincipal = (UserPrinciple) authentication.getPrincipal();

	        //Claims claims = Jwts.claims().setSubject(userPrincipal.getUsername());
	        //claims.put("scopes", Arrays.asList(Scopes.REFRESH_TOKEN.authority()));

	        return Jwts.builder()
	        		.setSubject((userPrincipal.getUsername()))
	        		//.setIssuer(settings.getTokenIssuer())
	        		.setId(UUID.randomUUID().toString())
	        		.setIssuedAt(new Date())
	        		.setExpiration(new Date((new Date()).getTime() + SecurityConstants.FREFRESH_TOKEN_VALIDITY_SECONDS *1000))
	          .signWith(SignatureAlgorithm.HS512, SecurityConstants.SECRET + ipAddress )
	        .compact();

	        
	    }
	    
	    public boolean validateJwtToken(String authToken, String ipAddress) {
	        try {
	            Jwts.parser().setSigningKey(SecurityConstants.SECRET+ipAddress).parseClaimsJws(authToken);
	            
	            return true;
	        } catch (SignatureException e) {
	            logger.error("Invalid JWT signature -> Message: {} ", e);
	        } catch (MalformedJwtException e) {
	            logger.error("Invalid JWT token -> Message: {}", e);
	        } catch (ExpiredJwtException e) {
	            logger.error("Expired JWT token -> Message: {}", e);
	            throw e;
	        } catch (UnsupportedJwtException e) {
	            logger.error("Unsupported JWT token -> Message: {}", e);
	        } catch (IllegalArgumentException e) {
	            logger.error("JWT claims string is empty -> Message: {}", e);
	        }
	        
	        return false;
	    }
	    
	    public String getUserNameFromJwtToken(String token, String ipAddress) {
	        return Jwts.parser()
				                .setSigningKey(SecurityConstants.SECRET+ipAddress)
				                .parseClaimsJws(token)
				                .getBody().getSubject();
	    }
	}
		
	
	/****************** Web Security Configurer Adapter*************************************************************/
	@Configuration
	@EnableWebSecurity
	public class WebSecurityConfig extends WebSecurityConfigurerAdapter {
		
	    @Autowired
	    UserDetailsServiceImpl userDetailsService;
	 
	    @SuppressWarnings("unused")
		@Autowired(required = false)
	    private JwtServerConfiguration.JwtAuthEntryPoint unauthorizedHandler;
	 
	    
	    @Bean
	    @ConditionalOnProperty(prefix = "corrteccore", name = "securityType", havingValue = "jwt")
	    public JwtServerConfiguration.JwtAuthTokenFilter jwtAuthTokenFilter() {
	        return (new JwtServerConfiguration()).new JwtAuthTokenFilter();
	    }
	    
	  

	    
	    @Override
	    public void configure(AuthenticationManagerBuilder authenticationManagerBuilder) throws Exception {
	        authenticationManagerBuilder
	                .userDetailsService(userDetailsService)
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
	    
	    @Bean
	    public FilterRegistrationBean corrApiCorsFilter() {
	        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	        CorsConfiguration config = new CorsConfiguration();
	        config.setAllowCredentials(true);
	        // config.setAllowedOrigins(Arrays.asList("http://localhost:3000", "http://localhost:4200", "http://ct44:4200"));
	        config.setAllowedOrigins(Collections.singletonList("*"));
	        config.setAllowedMethods(Collections.singletonList("*"));
	        config.setAllowedHeaders(Collections.singletonList("*"));
	        source.registerCorsConfiguration("/**", config);
	        FilterRegistrationBean bean = new FilterRegistrationBean(new CorsFilter(source));
	        bean.setOrder(Ordered.HIGHEST_PRECEDENCE);
	        return bean;
	    }
	    
	    @Override
	    protected void configure(HttpSecurity http) throws Exception {
	    	System.out.println("TEST CALL: configureconfigure");
	        http.cors().and().csrf().disable().
	                authorizeRequests()
	                .antMatchers("/h2-console").permitAll()
	                .antMatchers("/**").permitAll() //Dev only setting (for by-passing authentication) 
	                .antMatchers("/auth/**").permitAll()
	                .antMatchers("/oauth/token/").permitAll()
	                .anyRequest().authenticated()
	                // .and().exceptionHandling().authenticationEntryPoint(unauthorizedHandler)
	        		.and().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
	        
	               http.addFilterBefore(jwtAuthTokenFilter(), UsernamePasswordAuthenticationFilter.class);
	       
	    }
	}

}
