//package com.corrtec.core.security.policyprivilege;
//
//import java.util.ArrayList;
//import java.util.Comparator;
//import java.util.List;
//import java.util.Locale;
//import java.util.stream.Collectors;
//
//import javax.validation.Valid;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Sort;
//import org.springframework.data.domain.Sort.Direction;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.util.UriComponentsBuilder;
//
//import com.corrtec.core.base.BaseController;
//import com.corrtec.core.common.CorrRiskResponse;
//import com.corrtec.core.common.EnmSysStatus;
//import com.corrtec.core.common.GridRequestObject;
//import com.corrtec.core.common.UpdateRequest;
//import com.corrtec.core.common.menu.MenuModel;
//import com.corrtec.core.security.groupprivilege.GroupPrivilegeModel;
//import com.corrtec.core.security.groupprivilege.GroupPrivilegeService;
//
///**
// * @author TAB
// *
// */
//
//@RestController
//@RequestMapping("/usergroup/moduleassignment/policypriv")
//public class PolicyPrivilegeController extends BaseController<PolicyPrivilegeModel> {
//
//	private PolicyPrivilegeService policyPrivilegeService;
//	private GroupPrivilegeService groupPrivilegeService;
//	
//	@Autowired
//	public PolicyPrivilegeController(PolicyPrivilegeService moduleAssignmentService, 
//										GroupPrivilegeService groupPrivilegeService) {
//		super(moduleAssignmentService);
//		this.policyPrivilegeService = moduleAssignmentService;
//		this.groupPrivilegeService = groupPrivilegeService;
//		
//	}
//
//	// getAll() - It will always a list of all records in a repository
//	// without any condition / filter. This would be rarely used
//	@GetMapping(value = "")
//	public ResponseEntity<CorrRiskResponse> getAll() {
//		
//		Iterable<PolicyPrivilegeModel> moduleAssignmentModel = policyPrivilegeService.getAll(); //moduleAssignmentService.getModuleAssignment();
//		Iterable<GroupPrivilegeModel> groupPrivilegeModel = groupPrivilegeService.getAll(); 
//		
//		System.out.println(moduleAssignmentModel);
//		//List<UserGroupGridDto> dtoList = userGroupMapper.userGroupModelToUserGroupGridDtos(ugModel);
//		
//		CorrRiskResponse response = new CorrRiskResponse(moduleAssignmentModel, HttpStatus.OK);
//		return ResponseEntity.ok(response);
//		
//	}
//
//
//
//	@PostMapping("")
//	public ResponseEntity<CorrRiskResponse> add(@RequestBody @Valid PolicyPrivilegeModel moduleAssignmentModel, UriComponentsBuilder ucb) {
//
//		//UserGroupModel userGroupModel = userGroupMapper.userGroupDetailDtoToUserGroupModel(userGroupDetailDto);
//				
//		PolicyPrivilegeModel retModuleAssignmentModel = policyPrivilegeService.add(moduleAssignmentModel);
//
//		CorrRiskResponse response;
//		if (retModuleAssignmentModel == null) {
//			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT,"",true );
//		}
//		else {
//			response = new CorrRiskResponse(retModuleAssignmentModel.getSysSeq(),HttpStatus.CREATED );
//		}
//
//		return ResponseEntity.ok(response);
//
//	}
//	
//	
//	
//
//		
//	
//}
//
