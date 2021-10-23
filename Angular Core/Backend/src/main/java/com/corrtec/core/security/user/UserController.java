package com.corrtec.core.security.user;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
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
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.common.metaobjects.systabletask.SysTableTaskModel;
import com.corrtec.core.common.parameterVersion.ParameterVersionService;
import com.corrtec.core.configuration.security.TokenResponse;
import com.corrtec.core.configuration.security.jwt.JwtServerConfiguration;
import com.corrtec.core.security.group.user.GroupUserRepository;
import com.corrtec.core.security.group.user.GroupUserService;
import com.corrtec.core.security.usergroup.UserGroupGridDto;
import com.corrtec.core.security.usergroup.UserGroupModel;
import com.corrtec.core.security.usergroup.UserGroupService;
import com.corrtec.core.setup.country.CountryGridDto;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.lgd.LGDLookupDto;
import com.corrtec.core.setup.lgd.LGDModel;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.enums.EnumSysDealAction;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/user")
public class UserController extends BaseController<UserModel> {

	@Autowired
	private MessageSource messageSource;

	private UserService userService;
	private UserMapper userMapper;
	private UserGroupService userGroupService;
	private GroupUserService groupUserService;
	PasswordEncoder encoder;
	private ParameterVersionService parameterVersionService;


	@Autowired
	public UserController(UserService userService, UserMapper userMapper, UserGroupService userGroupService,
			GroupUserService groupUserService, PasswordEncoder encoder, ParameterVersionService parameterVersionService) {
		super();
		this.userService = userService;
		this.userMapper = userMapper;
		this.userGroupService = userGroupService;
		this.groupUserService = groupUserService;
		this.encoder = encoder;
		this.parameterVersionService = parameterVersionService;
	}

	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<UserModel> user = userService.getAll();
		List<UserGridDto> dtoList;

		dtoList = userMapper.userModelToUserGridDtos(user);
		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
	@SuppressWarnings("unchecked")
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<UserModel> user = userService.getGrid(pageable);

		List<UserGridDto> dtoList = userMapper.userModelToUserGridDtos(user);
		dtoList = dtoList.stream().filter(t-> t.getStatus() != EnmSysStatus.None.getStatusIdInt()).collect(Collectors.toList());
		Page<UserGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, user.getTotalElements());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<UserModel> user = (Page<UserModel>) userService.getLookupExclude(AppConstant.getLookupstatuses(),
				pageable);

		List<UserLookupDto> dtoList = userMapper.luserModelToUserLookupDtos(user);
		Page<UserLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, user.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		UserModel model = userService.getDetail(id);
  
		UserDetailDto userDetailDto = ConvertUserModelToDto(model);
		// userDetailDto = userMapper.userModelToUserDetailDto(model);

		CorrRiskResponse response = new CorrRiskResponse(userDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	
	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{username}/usercustomdetail")
	public ResponseEntity<CorrRiskResponse> getUserCustomDetail(@RequestHeader("locale") Locale locale, @PathVariable String username) {

		System.out.println("getUserCustomDetail starts");
		UserModel model = userService.getUserCustomDetail(username);
  
  
  		//UserDetailDto userDetailDto = ConvertUserModelToDto(model);
		UserDetailDto userDetailDto = userMapper.userModelToUserDetailDto(model);

		userDetailDto.setLeCode(model.getSiteModel().getLeModel().getLeCode());
		userDetailDto.setLeName(  model.getSiteModel().getLeModel().getLeName());
		userDetailDto.setLeSysSeq(model.getSiteModel().getLeModel().getSysSeq());
		System.out.println("getUserCustomDetail ends");
		CorrRiskResponse response = new CorrRiskResponse(userDetailDto, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	private UserDetailDto ConvertUserModelToDto(UserModel userModel) {

		UserDetailDto userDetaildto;
		userDetaildto = userMapper.userModelToUserDetailDto(userModel);

		Optional<CUModel> siteCU = userModel.getSiteModel().getCountry().getCtrycus().stream()
				.filter(x -> x.getCu().getLeSysSeq().equals(userModel.getSiteModel().getLeSysSeq())).map(y -> y.getCu())
				.findFirst();

		System.out.println("*************************************************");
		System.out.println(siteCU);
		System.out.println("*************************************************");

		if (siteCU.isPresent()) {
			userDetaildto.setCuCode(siteCU.get().getCuCode());
			userDetaildto.setCuName(siteCU.get().getCuName());
		}
		return userDetaildto;
	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid UserDetailDto userDetailDto,
			UriComponentsBuilder ucb) {

		UserModel userModel;
		userModel = userMapper.userDetailDtoToUserModel(userDetailDto);

		UserModel retModel = null;
		userService.add(userModel).setPassword(encoder.encode(userModel.getPassword()));
		retModel = userService.add(userModel);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid UserModel model, UriComponentsBuilder ucb) {

		UserModel retModel = null;
		//model.setPassword(encoder.encode(model.getPassword()));
		retModel = (UserModel) userService.update(model.getSysSeq(), model);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}
	
	@PutMapping("/changepin")
	public ResponseEntity<CorrRiskResponse> updatePin(@RequestHeader("locale") Locale locale, @RequestBody @Valid PinChangeDto model, UriComponentsBuilder ucb)
	{
		UserModel retModel = null;
		model.setUsername(GetCurrentUserID());
		retModel = (UserModel) userService.changePin(model.getUsername(), model.getPin(), model.getOldPin());
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/changepassword")
	public ResponseEntity<CorrRiskResponse> updatePassword(@RequestHeader("locale") Locale locale, @RequestBody @Valid PasswordChangeDto model, UriComponentsBuilder ucb)
	{
		UserModel retModel = null;
		model.setUsername(GetCurrentUserID());
		model.setPassword(encoder.encode(model.getPassword()));
		retModel = (UserModel) userService.changePassword(model.getUsername(), model.getPassword(), model.getOldPassword());
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		return ResponseEntity.ok(response);
	}
	
	private String GetCurrentUserID() {

		String currentUserID = "" ;
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();

		if (!(auth instanceof AnonymousAuthenticationToken)) {
			currentUserID = auth.getName(); 

		}
		return currentUserID;

	}
	
	@PutMapping("/validatepin")
	public ResponseEntity<CorrRiskResponse> validatePin(@RequestHeader("locale") Locale locale, @RequestBody @Valid PasswordChangeDto model, UriComponentsBuilder ucb) {

		model.setUsername(GetCurrentUserID());
		boolean isValidPin = false;
		isValidPin =  userService.validatePin(model.getUsername(), model.getPin());
	
		String message = messageSource.getMessage("Object.tskVerify", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(isValidPin, HttpStatus.OK, message, false);		return ResponseEntity.ok(response);

	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @RequestParam("sysSeq") long pvlsysSeq,
			@RequestParam("versionNo") int pviversionNo) {
		System.out.println("Delete");

		userService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		UserModel retModel = null;
		retModel = (UserModel) userService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Activate, EnmSysStatus.Verified);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskActivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		UserModel retModel = null;
		retModel = (UserModel) userService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Deactivate, EnmSysStatus.Deactivated);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}

		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		UserModel retModel = null;
		retModel = (UserModel) userService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.VERIFY, EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		return ResponseEntity.ok(response);
	}

	// =====================User with Group functionality//

	// To fetch all the UserGroup associated with a users.
	@GetMapping(value = "/{id}/usergroup")
	public ResponseEntity<CorrRiskResponse> getUserGroupList(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		Iterable<UserGroupCascadeModel> modelList = userGroupService.getAll(id);
		// List<CountryRegionDto> dtoList;

		List<UserGroupDto> dtoList;

		// dtoList = userMapper.regionModelsToCountryRegionDtos(modelList);
		dtoList = userMapper.usersGroupCascadeModelsToUserGroupCascadeDtos(modelList);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	// Associates a UserGroup with a user.

	// Dissociates a userGroup with a user.

	// ========End=============Associate / DeAssociate functionality//
	@Autowired
	AuthenticationManager authenticationManager;

	// @Autowired
	// UserRepository userRepository;
	//
	// @Autowired
	// RoleRepository roleRepository;


	@Autowired(required = false)
	JwtServerConfiguration.JwtProvider jwtProvider;

	// @PreAuthorize("#oauth2.hasScope('read')")
	@PostMapping("/auth/login")
	public ResponseEntity<?> authenticateUser(@RequestHeader("locale") Locale locale, @Valid @RequestBody LoginCredentials loginRequest,
			HttpServletRequest request, HttpServletResponse response) {

		String ipAddress = getClientIP(request);

		// System.out.println(ipAddress);
		CorrRiskResponse res = new CorrRiskResponse();
		try {
			System.out.println("mypassword = " + loginRequest.getPassword());
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

			SecurityContextHolder.getContext().setAuthentication(authentication);
			String jwt = jwtProvider.generateJwtToken(authentication, ipAddress);
			System.out.println("<> generateJwtToken() called");
			String jwtRefreshToken = jwtProvider.generateRefreshToken(authentication, ipAddress);

			UserDetails userDetails = (UserDetails) authentication.getPrincipal();

			List<SysTableTaskModel> sysTableTaskModel = userService
					.findTableTasksStatusForUser(userDetails.getUsername());

			Cookie cookie = new Cookie("token", jwt);
			cookie.setHttpOnly(true);
			// cookie.setSecure(true);

			response.addCookie(cookie);
			
			int vlduser = 200;
			vlduser = userService.checkExpiryAndStatus(userDetails.getUsername());

			if( vlduser != 200 /*200 means OK*/)
			{
				if(vlduser == 10) /* 10 Means User Expired */
				{
					//System.out.println("USER EXPIRED");
					res.put("corrdata", new TokenResponse(null, null, userDetails.getUsername(), sysTableTaskModel));
					res.put("isErr", true);
					res.put("msg", "Sorry! User Password is expired.");
				}
				else if(vlduser == 20) /* 20 Means User has been  deleted */
					{
					//System.out.println("USER DELETED");
						res.put("corrdata", new TokenResponse(null, null, userDetails.getUsername(), sysTableTaskModel));
						res.put("isErr", true);
						res.put("msg", "Sorry! invalid user id or password.");
						
					}
					else if(vlduser == 30) /* 30 Means User Not verified */
						{
						//System.out.println("USER NOT VERIFIED");
							res.put("corrdata", new TokenResponse(null, null, userDetails.getUsername(), sysTableTaskModel));
							res.put("isErr", true);
							res.put("msg", "Sorry! User is not verfied.");	
						} 
				
				
			}
			else
			{
			res.put("corrdata", new TokenResponse(jwt, jwtRefreshToken, userDetails.getUsername(), sysTableTaskModel));
			res.put("isErr", false);
			res.put("msg", "Token Generated");
			}
		} catch (Exception ex) {
			// System.out.println("******* =================== TAB SHD ==================
			// *********************");
			System.out.println(ex);
		}
if(res.get("isErr").toString().equals("false"))
{
	System.out.println("qqqqq isError False");
	parameterVersionService.getParameterVersion();
}
		return ResponseEntity.ok(res);
	}

	private String getClientIP(HttpServletRequest request) {
		String xfHeader = request.getHeader("X-Forwarded-For");
		if (xfHeader == null) {
			return request.getRemoteAddr();
		}
		return xfHeader.split(",")[0];
	}

	// DisAssociate user with UserGroup
	@PutMapping(value = "/{userSysSeq}/usergroup/{sysSeq}/dissociate")
	public ResponseEntity<CorrRiskResponse> dissociateUserGroup(@RequestHeader("locale") Locale locale, @PathVariable long userSysSeq,
			@PathVariable long sysSeq) {

		groupUserService.disassociateUserGroup(sysSeq, userSysSeq);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	// Associate User with UserGroup
	@PutMapping(value = "/{userSysSeq}/usergroup/{usergroupid}/associate")
	public ResponseEntity<CorrRiskResponse> associateUserGroup(@RequestHeader("locale") Locale locale, @PathVariable long userSysSeq,
			@PathVariable long usergroupid) {

		UserGroupCascadeModel retModel;

		retModel = groupUserService.associateUserGroup(userSysSeq, usergroupid);

		CorrRiskResponse response;

		if (retModel == null) {

			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);

		} else {

			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);

		}

		return ResponseEntity.ok(response);

	}

	// @PostMapping("/signup")
	// public ResponseEntity<?> registerUser(@RequestHeader("locale") Locale locale, @Valid @RequestBody SignUpForm
	// signUpRequest) {
	// if (userRepository.existsByUsername(signUpRequest.getUsername())) {
	// return new ResponseEntity<>(new String("Fail -> Username is already taken!"),
	// HttpStatus.BAD_REQUEST);
	// }
	//
	// if (userRepository.existsByEmail(signUpRequest.getEmail())) {
	// return new ResponseEntity<>(new String("Fail -> Email is already in use!"),
	// HttpStatus.BAD_REQUEST);
	// }
	//
	// // Creating user's account
	// User user = new User(signUpRequest.getName(), signUpRequest.getUsername(),
	// signUpRequest.getEmail(),
	// encoder.encode(signUpRequest.getPassword()));
	//
	// Set<String> strRoles = signUpRequest.getRole();
	// Set<Role> roles = new HashSet<>();
	//
	// strRoles.forEach(role -> {
	// switch (role) {
	// case "admin":
	// Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
	// .orElseThrow(() -> new RuntimeException("Fail! -> Cause: User Role not
	// find."));
	// roles.add(adminRole);
	//
	// break;
	// case "pm":
	// Role pmRole = roleRepository.findByName(RoleName.ROLE_PM)
	// .orElseThrow(() -> new RuntimeException("Fail! -> Cause: User Role not
	// find."));
	// roles.add(pmRole);
	//
	// break;
	// default:
	// Role userRole = roleRepository.findByName(RoleName.ROLE_USER)
	// .orElseThrow(() -> new RuntimeException("Fail! -> Cause: User Role not
	// find."));
	// roles.add(userRole);
	// }
	// });
	//
	// user.setRoles(roles);
	// userRepository.save(user);
	//
	// return new ResponseEntity<>(new String("User registered successfully!"),
	// HttpStatus.OK);
	// }

	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}
	}
