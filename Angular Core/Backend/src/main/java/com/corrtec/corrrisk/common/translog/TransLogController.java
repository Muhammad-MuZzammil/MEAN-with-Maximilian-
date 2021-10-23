/**
 * 
 */
package com.corrtec.corrrisk.common.translog;

import java.util.TimeZone;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.corrrisk.common.ApprovalDetailDto;

/**
 * This is the REST (API) Controller for the log (Audit log) records.
 * It has methods only to fetch / read data from the audit log repository, no need
 * to implement the methods to write audit log data to the repository  because it would be
 * done by the service level methods of the entity's service methods or through 
 * base service's methods  
 * @author Asad Sheikh
 * @see TransLogService
 */

@RestController
@RequestMapping("/translog")
public class TransLogController { 

	TransLogService transLogService;

	@Autowired
	public TransLogController(TransLogService stLogService) {
		this.transLogService = stLogService;
	}

	/**
	 * This controller method returns the log records (i.e. the audit logs) for a particular
	 * operations / transaction's item in a descending order.
	 * @author Asad Sheikh
	 * @param gridRequestObject A Grid Request Object (it should contain the tableID and recordID parameter)
	 * of the concerned record.  
	 * @return CorrRisk Response object containing a Dto TransLogDto (containing all log actions for a record)
	 * @see com.corrtec.core.common.CorrRiskResponse
	 * @see TransLogDto
	 */
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestBody GridRequestObject gridRequestObject) {
		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
		Pageable pageable;
		Page<TransLogDto> transLog = null;
		
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize(), Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC , gridRequestObject.getSort().getSelector().toString()));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(),  gridRequestObject.getSize());
		
		// To disable the paging 
		pageable = Pageable.unpaged();
		
		// For Transaction & Participation Bought calls, call the Transaction specific method
		if (gridRequestObject.getTableID() == EnmSysTable.TRANSACTION.getTableID()
			|| gridRequestObject.getTableID() == EnmSysTable.PARTICIPATION.getTableID() 
			|| gridRequestObject.getTableID() == EnmSysTable.DISTRIBUTION.getTableID() 
			|| gridRequestObject.getTableID() == EnmSysTable.TRANSACTION_AMEND.getTableID() 
			|| gridRequestObject.getTableID() == EnmSysTable.PARTICIPATION_AMEND.getTableID()
			|| gridRequestObject.getTableID() == EnmSysTable.DISTRIBUTION_AMEND.getTableID() ) 
				transLog = transLogService.findLogForTransByRecordID(pageable, gridRequestObject.getRecordID());
		// For all other deal types (i.e. Child deal types, call the explicit method for fetching records
		// pertaining to that child deal
		else
				transLog = transLogService.findLogForChildDealByRecordID(pageable, gridRequestObject.getTableID(), gridRequestObject.getRecordID());

		CorrRiskResponse response = new CorrRiskResponse(transLog, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}
	
	@GetMapping(value = "/approvaldetails/{dealTypeSysSeq}/{id}")
	public ResponseEntity<CorrRiskResponse> getApproverDetails(@Valid @PathVariable int dealTypeSysSeq,
			@Valid @PathVariable long id) {
		
		ApprovalDetailDto approvalDetails = transLogService.fetchApproverDetailsFromLog(dealTypeSysSeq, id);
		
		CorrRiskResponse response = new CorrRiskResponse(approvalDetails, HttpStatus.OK);
		return ResponseEntity.ok(response);
	}

}
