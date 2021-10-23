package com.corrtec.core.security.groupprivilege;




import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.common.menu.MenuModel;
import com.corrtec.core.security.groupprivilege.GroupPrivilegeModel;
import com.corrtec.core.security.groupprivilege.GroupPrivilegeService;
import com.corrtec.core.security.policyprivilege.PolicyPrivilegeModel;
import com.corrtec.core.security.policyprivilege.PolicyPrivilegeService;

/**
 * @author TAB
 *
 */

@RestController
@RequestMapping("/usergroup/{id}/moduleassignment")
public class GroupPrivilegeController extends BaseController<GroupPrivilegeModel> {

	@Autowired
	private MessageSource messageSource;

	
	private GroupPrivilegeService groupPrivilegeService;
	
	@Autowired
	public GroupPrivilegeController(GroupPrivilegeService groupPrivilegeService) {
		super(groupPrivilegeService);
		this.groupPrivilegeService = groupPrivilegeService;
		
	}

	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "/{policySysSeq}")
	public ResponseEntity<CorrRiskResponse> getAll(@RequestHeader("locale") Locale locale, @PathVariable long id, @PathVariable long policySysSeq) {
		
		
		List<GroupPrivilegeDto> groupPrivilegeDto = groupPrivilegeService.getAndSetGroupPrivileges(id, policySysSeq); 
		
		// System.out.println(groupPrivilegeDto);
		//List<UserGroupGridDto> dtoList = userGroupMapper.userGroupModelToUserGroupGridDtos(ugModel);
		
		CorrRiskResponse response = new CorrRiskResponse(groupPrivilegeDto, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
	}



	@PostMapping("/{policySysSeq}")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid List<GroupPrivilegeModel> groupPrivilegeModel, UriComponentsBuilder ucb) {

		//UserGroupModel userGroupModel = userGroupMapper.userGroupDetailDtoToUserGroupModel(userGroupDetailDto);
				
		Iterable<GroupPrivilegeModel> retGroupPrivilegeModel = groupPrivilegeService.add(groupPrivilegeModel);

		CorrRiskResponse response;
		if (retGroupPrivilegeModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT,"",true );
		}
		else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(null, HttpStatus.CREATED, message, false);		}

		return ResponseEntity.ok(response);

	}
	
	
	public  String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;
			
			if(FieldCheck.equals("statusDescr"))			
			return "statusModel.statusDescr";
			else 
			return FieldCheck;
		}

		
	
}

