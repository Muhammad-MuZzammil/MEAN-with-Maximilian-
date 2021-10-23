package com.corrtec.core.common;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class AuthorizeUserAspect {

	//@Value("${spring.profiles.active:Unknown}")
	//static String activeProfile;

	/*
	 * @Autowired private static Environment env;
	 */
	
	//@Autowired
	//private static Environment environment;
	
	@Before("methodsAnnotatedWithCustomAnnotation()")
	public void processMethodsAnnotatedWithCustomAnnotation(JoinPoint joinPoint) {
		MethodSignature signature = (MethodSignature) joinPoint.getSignature();
		Method method = signature.getMethod();
		AuthorizeUser customAnnotation = method.getAnnotation(AuthorizeUser.class);
		authorizeUser(customAnnotation.table(), customAnnotation.task());

	}

	@Pointcut("@annotation(com.corrtec.core.common.AuthorizeUser)")
	private void methodsAnnotatedWithCustomAnnotation() {

	}

	public static void authorizeUser(EnmSysTable enmSysTable, EnmSysTask enmSysTask, boolean isTestProfile) {

		if(isTestProfile) {
			return;
		}
		
		if(enmSysTable == EnmSysTable.NONE) {
			return;
		}

		String userPrivilege = enmSysTable.getTableID() + "_" + enmSysTask.getTaskID();
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		Collection<? extends GrantedAuthority> privileges = authentication.getAuthorities();

		for (GrantedAuthority privilege : privileges) {
			if (userPrivilege.equals(privilege.getAuthority())) {
				return;
			}
		}

		throw new AccessDeniedException("");

	}

	public static void authorizeUser(EnmSysTable enmSysTable, EnmSysTask enmSysTask) {

		
		if(enmSysTable == EnmSysTable.NONE) {
			return;
		}

		String userPrivilege = enmSysTable.getTableID() + "_" + enmSysTask.getTaskID();
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		Collection<? extends GrantedAuthority> privileges = authentication.getAuthorities();

		for (GrantedAuthority privilege : privileges) {
			if (userPrivilege.equals(privilege.getAuthority())) {
				return;
			}
		}

		throw new AccessDeniedException("");

	}

}