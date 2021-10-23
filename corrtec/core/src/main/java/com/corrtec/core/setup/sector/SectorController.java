/**
 * 
 */
package com.corrtec.core.setup.sector;

import java.util.List;
import java.util.Locale;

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
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.security.site.SiteGridDto;
import com.corrtec.core.security.site.SiteModel;
import com.corrtec.core.setup.applicant.ApplicantLookupDto;
import com.corrtec.core.setup.applicant.ApplicantModel;
import com.corrtec.core.setup.riskratingtier.RiskRatingTierModel;

/**
 * @author asad
 *
 */

@RestController
@RequestMapping("/sector")
public class SectorController extends BaseController<SectorModel> {

	@Autowired
	private MessageSource messageSource;

	private SectorService sectorService;
	private SectorMapper sectorMapper;

	@Autowired
	public SectorController(SectorService sectorService, SectorMapper sectorMapper) {
		super(sectorService);
		this.sectorService = sectorService;
		this.sectorMapper = sectorMapper;
	}

	// getAll() - It will always a list of all records in a repository
	// without any condition / filter. This would be rarely used
	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<SectorModel> sector = sectorService.getAll();

		List<SectorGridDto> sctrList = sectorMapper.sectorModelToSectorGridDtos(sector);

		CorrRiskResponse response = new CorrRiskResponse(sctrList, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	// For filter params, we need to secure data in PostMapping
	// ToDo: Need to change it to @PostMapping later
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

		Page<SectorModel> sector = sectorService.getGrid(pageable);

		List<SectorGridDto> dtoList = sectorMapper.sectorModelToSectorGridDtos(sector);
		// List<SiteGridDto> dtoList = convertSiteModelToSiteGridDto(site);
		Page<SectorGridDto> pagedResponse = new PageImpl<>(dtoList, pageable, sector.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {

		SectorModel ccy = sectorService.getDetail(id);
		CorrRiskResponse response = new CorrRiskResponse(ccy, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	/**
	 * Lookup added for Sector, requirement in Transaction.
	 */
	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getlookup(@RequestHeader("locale") Locale locale, @RequestBody GridRequestObject gridRequestObject) {
		Pageable pageable;

		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		Page<SectorModel> sectors = (Page<SectorModel>) sectorService.getLookupExclude(AppConstant.getLookupstatuses(),
				pageable);

		List<SectorLookupDto> dtoList = sectorMapper.sectorModelToSectorLookupDtos(sectors);
		Page<SectorLookupDto> pagedResponse = new PageImpl<>(dtoList, pageable, sectors.getTotalElements());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		System.out.println("lookup data" + response);
		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale, @RequestBody @Valid SectorModel model, UriComponentsBuilder ucb) {

		SectorModel retModel = null;

		retModel = (SectorModel) sectorService.add(model);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.CREATED, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale, @RequestBody @Valid SectorModel model, UriComponentsBuilder ucb) {

		SectorModel retModel = null;

		retModel = (SectorModel) sectorService.update(model.getSysSeq(), model);

		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale, @RequestParam("sysSeq") long pvlsysSeq,
			@RequestParam("versionNo") int pviversionNo) {

		sectorService.delete(pvlsysSeq, pviversionNo);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale, @RequestBody @Valid UpdateRequest pUpdateRequest,
			UriComponentsBuilder ucb) {

		SectorModel retModel = null;
		retModel = (SectorModel) sectorService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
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

		SectorModel retModel = null;
		retModel = (SectorModel) sectorService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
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

		SectorModel retModel = null;
		retModel = (SectorModel) sectorService.updateStatus(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo(),
				EnmSysTask.VERIFY, EnmSysStatus.Verified);
		CorrRiskResponse response;
		if (retModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(retModel.getSysSeq(), HttpStatus.OK, message, false);		}
		return ResponseEntity.ok(response);
	}

	public String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;

		if (FieldCheck.equals("statusDescr"))
			return "statusModel.statusDescr";
		else
			return FieldCheck;
	}

}
