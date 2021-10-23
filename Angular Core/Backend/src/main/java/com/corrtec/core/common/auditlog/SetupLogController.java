/**
 * 
 */
package com.corrtec.core.common.auditlog;

import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.GridRequestObject;

/**
 * This is the REST (API) Controller for the Setup log (Audit log) records.
 * It has methods only to fetch / read data from the audit log repository, no need
 * to implement the methods to write audit log data to the repository  because it would be
 * done by the service level methods of the entity's service methods or through 
 * base service's methods  
 * @author Asad Sheikh
 * @see SetupLogService
 */

@RestController
@RequestMapping("/setuplog")
public class SetupLogController { 

	SetupLogService setupLogService;

	@Autowired
	public SetupLogController(SetupLogService stLogService) {
		this.setupLogService = stLogService;
	}

	/**
	 * This controller method returns the setup log records (i.e. the audit logs) for a particular
	 * setup record item in a descending order.
	 * @author Asad Sheikh
	 * @param gridRequestObject A Grid Request Object (it should contain the tableID and recordID parameter)
	 * of the concerned record.  
	 * @return CorrRisk Response object containing a Dto SetupLogDto (containing all log actions on a setup record)
	 * @see com.corrtec.core.common.CorrRiskResponse
	 * @see SetupLogDto
	 */
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestBody GridRequestObject gridRequestObject) {
		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , gridRequestObject.getSort().getSelector().toString()));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize());
		
		// To disable the paging 
		pageable = Pageable.unpaged();
		
		Page<SetupLogDto> setupLog = setupLogService.getGrid(pageable,
				gridRequestObject.getTableID(), gridRequestObject.getRecordID());

		CorrRiskResponse response = new CorrRiskResponse(setupLog, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}
	

}
