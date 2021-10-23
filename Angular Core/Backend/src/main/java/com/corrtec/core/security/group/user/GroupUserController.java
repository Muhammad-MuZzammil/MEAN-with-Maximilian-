package com.corrtec.core.security.group.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.security.user.UserGroupCascadeModel;

@RestController
@RequestMapping("/groupuser")

public class GroupUserController extends BaseController<UserGroupCascadeModel> {

	private GroupUserService groupUserService;

	@Autowired
	public GroupUserController(GroupUserService groupUserService) {
		super(groupUserService);
		this.groupUserService = groupUserService;
	}

	public  String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;
			
			if(FieldCheck.equals("statusDescr"))			
			return "statusModel.statusDescr";
			else 
			return FieldCheck;
		}
}
