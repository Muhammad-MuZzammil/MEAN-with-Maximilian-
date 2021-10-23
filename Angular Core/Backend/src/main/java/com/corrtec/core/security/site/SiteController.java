/**
 * 
 */
package com.corrtec.core.security.site;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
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
import org.springframework.data.util.Streamable;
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
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.counterpartytype.CounterPartyTypeModel;
import com.corrtec.core.setup.country.CountryDetailDto;
import com.corrtec.core.setup.country.CountryGridDto;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.cu.CUModel;
import com.corrtec.core.setup.lgd.LGDLookupDto;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * @author Natesh Kumar
 *
 */

@RestController
@RequestMapping("/site")
public class SiteController extends BaseController<SiteModel> {

	@Autowired
	private MessageSource messageSource;

	private SiteService siteService;
	private SiteMapper siteMapper;
	
	@Autowired
	public SiteController(SiteService siteService, SiteMapper siteMapper) {
		super(siteService);
		this.siteService = siteService;
		this.siteMapper = siteMapper;
	}

	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {
	
		Iterable<SiteModel> site = siteService.getAll();
		List<SiteGridDto> dtoList;

		dtoList = siteMapper.siteModelToSiteGridDtos(site);
	//	dtoList= convertSiteModelToSiteGridDto(site);
		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	
	// For filter params, we need to secure data in PostMapping
		// ToDo: Need to change it to @PostMapping later
		@PostMapping(value = "/lookup")
		public ResponseEntity<CorrRiskResponse> getLookup(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
			
			Pageable pageable;
			if (gridRequestObject.getSort() != null)
				pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
			else
				pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

			// To disable the paging 
			pageable = Pageable.unpaged();
			
			Page<SiteModel> site =  (Page<SiteModel>) siteService.getLookupExclude(AppConstant.getLookupstatuses()	, pageable);
			
//			List<SiteLookupDto> dtoList = siteMapper.siteModelToSiteLookupDtos(site);
			List<SiteLookupDto> dtoList = convertSiteModelToSiteLookupDto(site);
			Page<SiteLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, site.getTotalElements());	
			
			CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
			return ResponseEntity.ok(response);
				
		}
		
		@PostMapping(value = "/lookupFromCBLimitShare")
		public ResponseEntity<CorrRiskResponse> getLookupFromCBLimitShare(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
			
			Pageable pageable;
			if (gridRequestObject.getSort() != null)
				pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
			else
				pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

			// To disable the paging 
			pageable = Pageable.unpaged();
			
			Long legalEntitySysSeq = null;
			Long cuSysSeq = null;

			if (gridRequestObject.getLookupArgs() != null)
				if (((gridRequestObject.getLookupArgs().get("legalEntitySysSeq")) == null)) {
					throw new CorrCustomException("mod.limit.cblimit.cblookup.legalengitysysseq.missing", null);
				}

			if (gridRequestObject.getLookupArgs() != null)
				if (((gridRequestObject.getLookupArgs().get("cuSysSeq")) == null)) {
					throw new CorrCustomException("mod.limit.cblimit.cblookup.legalengitysysseq.missing", null);
				}

			
			legalEntitySysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("legalEntitySysSeq").toString());
			cuSysSeq = Long.parseLong(gridRequestObject.getLookupArgs().get("cuSysSeq").toString());

			
			Page<SiteLookupFromLimitShareDto> sites =  siteService.getLookupFromLimitShare(cuSysSeq, legalEntitySysSeq, Arrays.asList(30L), pageable);
			
			CorrRiskResponse response = new CorrRiskResponse(sites, HttpStatus.OK);
			return ResponseEntity.ok(response);
				
		}

		@PostMapping(value = "/lookupFromCtryLimitShare")
		public ResponseEntity<CorrRiskResponse> getLookupFromCtryLimitShare(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
			
			Pageable pageable;
			pageable = Pageable.unpaged();
			
			Long legalEntitySysSeq = getLookupParameter(gridRequestObject, "legalEntitySysSeq");
			Long cuSysSeq = getLookupParameter(gridRequestObject, "cuSysSeq");
			
			Page<SiteLookupFromLimitShareDto> sites =  siteService.getLookupFromLimitShare(cuSysSeq, legalEntitySysSeq, Arrays.asList(30L), pageable);
			
			CorrRiskResponse response = new CorrRiskResponse(sites, HttpStatus.OK);
			return ResponseEntity.ok(response);
				
		}

		
		List<SiteLookupDto> convertSiteModelToSiteLookupDto(Page<SiteModel> site)
		{
			List<SiteLookupDto> dtoList = siteMapper.siteModelToSiteLookupDtos(site);
			
			
			
			for (SiteModel s:site) {
			
				//Optional <CUModel> siteCU =  s.getCountry().getCtrycus().stream().filter(x -> x.getCu().getLeSysSeq()==s.getLeSysSeq()).map(y -> y.getCu()).findFirst();
				Optional <CUModel> siteCU =  s.getCountry().getCtrycus().stream().filter(x -> x.getCu().getLeSysSeq().equals(s.getLeSysSeq())).map(y -> y.getCu()).findFirst();
				
				if (siteCU.isPresent()) {
					for (int i=0; i< dtoList.size();i++) {
					if (dtoList.get(i).getSysSeq()==s.getSysSeq()) {
						
						dtoList.get(i).setCuCode(siteCU.get().getCuCode());
						dtoList.get(i).setCuName(siteCU.get().getCuName());
					}
					}
				}
			
			}
		
			return dtoList; 				
		}
		

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize());
		
		// To disable the paging 
		pageable = Pageable.unpaged();
		
		Page<SiteModel> site = siteService.getGrid(pageable);

		List<SiteGridDto> dtoList = siteMapper.siteModelToSiteGridDtos(site);
	//	List<SiteGridDto> dtoList = convertSiteModelToSiteGridDto(site);
		Page<SiteGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, site.getTotalElements());
		
		
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK );		
		return ResponseEntity.ok(response);
		
		
	}
	
	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public  ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		
		SiteModel model = siteService.getDetail(id);
		SiteDetailDto siteDetailDto = ConvertSiteModelToDto(model);
	
		CorrRiskResponse response = new CorrRiskResponse(siteDetailDto, HttpStatus.OK );
		
		return ResponseEntity.ok(response);				
	}

	
	private  SiteDetailDto ConvertSiteModelToDto (SiteModel siteModel) {
		
		SiteDetailDto siteDetaildto;
		siteDetaildto = siteMapper.siteModelToSiteDetailDto(siteModel);
		
		if (siteModel.getSiteActAs().equals("HO")) {
			siteDetaildto.setSiteActAsN(1);
		}
		else {
			siteDetaildto.setSiteActAsN(0);
		}
		
		//Optional <CUModel> siteCU =  siteModel.getCountry().getCtrycus().stream().filter(x -> x.getCu().getLeSysSeq()==siteModel.getLeSysSeq()).map(y -> y.getCu()).findFirst();
		Optional <CUModel> siteCU =  siteModel.getCountry().getCtrycus().stream().filter(x -> x.getCu().getLeSysSeq().equals(siteModel.getLeSysSeq())).map(y -> y.getCu()).findFirst();
		
		if (siteCU.isPresent()) {
			siteDetaildto.setCuCode(siteCU.get().getCuCode());
			siteDetaildto.setCuName(siteCU.get().getCuName());
		}
		return  siteDetaildto;
	}
	
		
	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid SiteDetailDto siteDetailDto, UriComponentsBuilder ucb) {

		SiteModel retModel = null;
		SiteModel siteModel= siteMapper.siteDetailDtoToSiteModel(siteDetailDto);

		retModel = (SiteModel) siteService.add(siteModel);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT,"",true );
		}
		else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);		}
	
		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid SiteDetailDto siteDetailDto, UriComponentsBuilder ucb) {

		SiteModel retModel = null;
		  SiteModel model= siteMapper.siteDetailDtoToSiteModel(siteDetailDto);

		retModel = (SiteModel) siteService.update(model.getSysSeq(), model);
		
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT,"",true );
		}
		else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {
		
		siteService.delete(pvlsysSeq,pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));	}
	
	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		SiteModel retModel = null;
		retModel = (SiteModel) siteService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Activate,
				EnmSysStatus.Verified);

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

		SiteModel retModel = null;
		retModel = (SiteModel) siteService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.Deactivate,
				EnmSysStatus.Deactivated);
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

		SiteModel retModel = null;
		retModel = (SiteModel) siteService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.VERIFY,
				EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);
		}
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
