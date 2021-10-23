package com.corrtec.core.security.user;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
/********************** Required to implement security of oAuth2 ***********************/
import org.springframework.security.oauth2.provider.ClientDetails;
import org.springframework.security.oauth2.provider.ClientDetailsService;
import org.springframework.stereotype.Service;

import com.corrtec.core.security.groupprivilege.GroupPrivilegeModel;
import com.corrtec.core.security.groupprivilege.GroupPrivilegeService;

@Service
public class UserDetailsServiceImpl implements UserDetailsService, ClientDetailsService {

	
    @Autowired
    private UserService userService;
    
    @Autowired
    private GroupPrivilegeService groupPrivilegeService;

    /********************** Required to implement 'ClientDetailsService' for oAuth2 ***********************/
    @Override
	public ClientDetails loadClientByClientId(String userId) {
		UserModel user = userService.findByUsername(userId);

		if (user == null) {

	        throw new UsernameNotFoundException(userId);
	    }

		List<GroupPrivilegeModel> userGroupPrivileges = groupPrivilegeService.getAllGroupPrivilegesForUser(user.getSysSeq());
	    return (ClientDetails) UserPrinciple.build(user, userGroupPrivileges);
	}
    

    @Override
    public UserDetails loadUserByUsername(String userId) {
    	System.out.println("findByUsername() starts");
    	UserModel user = userService.findByUsername(userId);
    	System.out.println("findByUsername() ends");
        if (user == null) {
            throw new UsernameNotFoundException(userId);
        }

        System.out.println("getAllGroupPrivilegesForUser() starts");
        List<GroupPrivilegeModel> userGroupPrivileges = groupPrivilegeService.getAllGroupPrivilegesForUser(user.getSysSeq());
        System.out.println("getAllGroupPrivilegesForUser() ends");
        return UserPrinciple.build(user, userGroupPrivileges);
    }



}

