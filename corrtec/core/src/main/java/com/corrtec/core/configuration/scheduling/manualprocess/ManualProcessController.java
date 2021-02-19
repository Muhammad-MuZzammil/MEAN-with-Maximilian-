package com.corrtec.core.configuration.scheduling.manualprocess;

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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.ProcessSchedulerConfiguration;
import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.configuration.process.ProcessModel;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduleModel;
import com.corrtec.core.configuration.scheduling.scheduler.ScheduleService;
import com.corrtec.core.exception.CorrCustomException;

@Validated
@RestController
@RequestMapping("/manualprocess")
public class ManualProcessController extends BaseController<ProcessModel> {

	private ManualProcessService manualProcessService;
	private ManualProcessMapper manualProcessMapper;
	private ProcessSchedulerConfiguration processSchedulerConfiguration;
	private ScheduleService schedulerService;

	

	@Autowired
	private MessageSource messageSource;

	@Autowired
	public ManualProcessController(ManualProcessService manualProcessService, ManualProcessMapper manualProcessMapper,
			ProcessSchedulerConfiguration processSchedulerConfiguration) {
		super(manualProcessService);
		this.manualProcessService = manualProcessService;
		this.manualProcessMapper = manualProcessMapper;
		this.processSchedulerConfiguration=processSchedulerConfiguration;
	}

	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getManualGrid(@RequestHeader("locale") Locale locale,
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

		List<ManualProcessGridDto> gridDtoList = manualProcessService.getManualGridData();

//		List<ManualProcessGridDto> gridDtoList = manualProcessMapper.processModelToManualProcessGridDtos(processModel);

		Page<ManualProcessGridDto> pagedResponse = new PageImpl<>(gridDtoList, pageable, gridDtoList.size());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PostMapping("/executeprocess")
	public ResponseEntity<CorrRiskResponse> executeProcessManually(@RequestHeader("locale") Locale locale,
			@Nullable @RequestParam("scheduleSysSeq") Long scheduleSysSeq, @RequestParam("processSysSeq") Long processSysSeq  ) {

		ScheduleModel isRequested = manualProcessService.isProcessAlreadyRequestedToRun(processSysSeq);
		if(isRequested != null ) {
		
			//  throw new CorrCustomException("manualProcess.cannotStopManualProcess", null);
			 throw new CorrCustomException("manualProcess.alreadyRunning", null);
			
		}
		
		manualProcessService.executeProcessManually(scheduleSysSeq,processSysSeq);

		CorrRiskResponse response;
		String message = messageSource.getMessage("Object.tskExecuted", null, locale);
		response = new CorrRiskResponse(scheduleSysSeq, HttpStatus.CREATED, message, false);
		
		return ResponseEntity.ok(response);

	}
	
	@PostMapping("/stopprocess")
	public ResponseEntity<CorrRiskResponse> stopProcessManually(@RequestHeader("locale") Locale locale,
			@Nullable @RequestParam("scheduleSysSeq") Long scheduleSysSeq, @RequestParam("processSysSeq") long processSysSeq ) {
		
		processSchedulerConfiguration.stopManualProcess(scheduleSysSeq);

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
