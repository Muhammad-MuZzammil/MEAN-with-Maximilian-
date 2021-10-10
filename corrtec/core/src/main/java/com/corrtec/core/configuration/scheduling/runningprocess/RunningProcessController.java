package com.corrtec.core.configuration.scheduling.runningprocess;

import java.util.List;
import java.util.Locale;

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
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduleModel;

@RestController
@RequestMapping("/runningprocess")
public class RunningProcessController extends BaseController<ScheduleModel> {
	
	private RunningProcessService runningProcessService;
	
	@Autowired
	private MessageSource messageSource;

	@Autowired
	public RunningProcessController(RunningProcessService runningProcessService) {
		super(runningProcessService);
		this.runningProcessService = runningProcessService;
	}

	
	
	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getRunningProcessGrid(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject, EnmSysTable enmSysTable, EnmSysTask enmSysTask) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// To disable the paging
		pageable = Pageable.unpaged();

		List<RunningProcessGridDto> gridDtoList = runningProcessService.getRunningProcessData();

		Page<RunningProcessGridDto> pagedResponse = new PageImpl<>(gridDtoList, pageable, gridDtoList.size());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}
	
	@PostMapping("/stopprocess")
	public ResponseEntity<CorrRiskResponse> stopProcessForcefully(@RequestHeader("locale") Locale locale,
			@Nullable @RequestParam("scheduleSysSeq") Long scheduleSysSeq, @RequestParam("processSysSeq") long processSysSeq ) {
		
		runningProcessService.stopProcess(scheduleSysSeq);
		
		
		CorrRiskResponse response;
		String message = messageSource.getMessage("Object.tskStopped", null, locale);
		response = new CorrRiskResponse(scheduleSysSeq, HttpStatus.CREATED, message, false);
		
		return ResponseEntity.ok(response);

	}
	
	
	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
	
}