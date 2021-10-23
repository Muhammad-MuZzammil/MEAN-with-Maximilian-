package com.corrtec.core.configuration.scheduling.scheduler;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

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
import org.springframework.scheduling.support.CronTrigger;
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

import com.corrtec.ProcessSchedulerConfiguration;
import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
//import com.corrtec.springbatch.springBatchService;
import com.corrtec.core.common.auditlog.SetupLogService;

@RestController
@RequestMapping("/processschedule")
public class SchedulerController extends BaseController<ScheduleModel> {
	private ScheduleService schedulerService;
	private ScheduleMapper scheduleMapper;
	private ScheduledJobData scheduledJobData;
	
	java.util.concurrent.ScheduledFuture<?> scheduledJob;
	private Map<Long, ScheduledJobData> scheduledJobs = new HashMap<>();

	@Autowired
	private MessageSource messageSource;
	
	@Autowired
	private SetupLogService setupLogService;

//	@Autowired
//	private springBatchService springBatchService;

	@Autowired
	private ProcessSchedulerConfiguration processSchedulerConfiguration;

	@Autowired
	public SchedulerController(ScheduleService schedulerService, ScheduleMapper scheduleMapper) {
		super(schedulerService);
		this.schedulerService = schedulerService;
		this.scheduleMapper = scheduleMapper;
	}

	@GetMapping(value = "")
	public ResponseEntity<CorrRiskResponse> getAll() {

		Iterable<ScheduleModel> messageTemplModel = schedulerService.getAll();

		List<ScheduleDetailDto> dtoList;

		dtoList = scheduleMapper.scheduleModelToScheduleDetailDtos(messageTemplModel);

		CorrRiskResponse response = new CorrRiskResponse(dtoList, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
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

		List<ScheduleGridDto> gridDtoList = schedulerService.getScheduleGrid();

//		List<ScheduleGridDto> gridDtoList = scheduleMapper.scheduleModelToScheduleGridDtos(scheduleModel);

		Page<ScheduleGridDto> pagedResponse = new PageImpl<>(gridDtoList, pageable, gridDtoList.size());

		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	// getDetail() - It would be used to fetch the details of a single record
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getDetail(@RequestHeader("locale") Locale locale, @PathVariable long id) {
		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
//		setupLogService.getLogTimeGMT();
		ScheduleModel scheduleModel = schedulerService.getDetail(id);

		ScheduleDetailDto scheduleDetailDto = scheduleMapper.scheduleModelToScheduleDetailDto(scheduleModel);

		CorrRiskResponse response = new CorrRiskResponse(scheduleDetailDto, HttpStatus.OK);

		return ResponseEntity.ok(response);

	}

	@PostMapping("")
	public ResponseEntity<CorrRiskResponse> add(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid ScheduleDetailDto scheduleDetailDto, UriComponentsBuilder ucb) {
		ScheduleModel scheduleTemplRetModel = null;
		ScheduleModel scheduleModelobj = scheduleMapper.scheduleDetailDtoToScheduleModel(scheduleDetailDto);

		CronTrigger trigger = new CronTrigger(scheduleModelobj.getCronExpression()); // don't remove this line
//		because it generates error when cron expression is wrong.

		scheduleTemplRetModel = schedulerService.add(scheduleModelobj);

		CorrRiskResponse response;
		if (scheduleTemplRetModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskAdd", null, locale);
			response = new CorrRiskResponse(scheduleTemplRetModel.getSysSeq(), HttpStatus.CREATED, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

//	@PostMapping("/checkFunc")
//	public void add(@RequestHeader("locale") Locale locale,@RequestParam("scheduleSysSeq") long scheduleSysSeq, @RequestParam("processSysSeq") long processSysSeq) {
//		
////		springBatchService.executeJob(processSysSeq);
//		processSchedulerConfiguration.executeManually(scheduleSysSeq,processSysSeq);
//
//	}

	@PutMapping("")
	public ResponseEntity<CorrRiskResponse> update(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid ScheduleDetailDto scheduleDetailDto, UriComponentsBuilder ucb) {

		
		ScheduleModel scheduleRetModel = null;
		
		ScheduleModel scheduleModelobj = scheduleMapper.scheduleDetailDtoToScheduleModel(scheduleDetailDto);
		// messagetemplModelobj.setVersionNo(messagetemplModelobj.getVersionNo() + 1);
		
		scheduleRetModel = schedulerService.update(scheduleModelobj.getSysSeq(), scheduleModelobj);
		
		CorrRiskResponse response;
		if (scheduleRetModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskModify", null, locale);
			response = new CorrRiskResponse(scheduleRetModel, HttpStatus.OK, message, false);
		}
		// return new ResponseEntity<BaseModel>(retModel);
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/lookup")
	public ResponseEntity<CorrRiskResponse> getLookupForProcessSchedule(@RequestHeader("locale") Locale locale,
			@RequestBody GridRequestObject gridRequestObject) {

		// Pageable pageable = getPageable(gridRequestObject);

		Pageable pageable = Pageable.unpaged();
//		Long dlType = getLookupParameter(gridRequestObject, "dlType");
//		dlType = Long.parseLong(gridRequestObject.getLookupArgs().get("dlType").toString());

		List<ProcessScheduleLookupDto> processScheduleLookupDto = schedulerService
				.getLookupForProcessSchedule(pageable);

		Page<ProcessScheduleLookupDto> pagedResponse = new PageImpl<>(processScheduleLookupDto, pageable,
				processScheduleLookupDto.size());
		CorrRiskResponse response = new CorrRiskResponse(pagedResponse, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@PutMapping("/{id}/verify")
	public ResponseEntity<CorrRiskResponse> verify(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {
//		setupLogService.getLogTimeGMT();
		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

		ScheduleModel scheduleRetModel = null;
		
		scheduleRetModel = schedulerService.verifySchedule(pUpdateRequest.getSysSeq(), pUpdateRequest.getVersionNo());

		CorrRiskResponse response;
		if (scheduleRetModel == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			String message = messageSource.getMessage("Object.tskVerify", null, locale);
			response = new CorrRiskResponse(scheduleRetModel.getSysSeq(), HttpStatus.OK, message, false);
		}
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CorrRiskResponse> delete(@RequestHeader("locale") Locale locale,
			@RequestParam("sysSeq") long pvlsysSeq, @RequestParam("versionNo") int pviversionNo) {
		
		schedulerService.deleteSchedule(pvlsysSeq);

//		processSchedulerConfiguration.cancelScheduler((Long) pvlsysSeq);

		String message = messageSource.getMessage("Object.tskDelete", null, locale);
		return ResponseEntity.ok(new CorrRiskResponse("", HttpStatus.OK, message, false));
	}

	@PutMapping("/{id}/activate")
	public ResponseEntity<CorrRiskResponse> activate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {
		
		ScheduleModel scheduleRetModel =null;
		
		scheduleRetModel = schedulerService.activateSchedule(pUpdateRequest.getSysSeq(),pUpdateRequest.getVersionNo());
		
		String message = messageSource.getMessage("Object.tskActivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(scheduleRetModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<CorrRiskResponse> deactivate(@RequestHeader("locale") Locale locale,
			@RequestBody @Valid UpdateRequest pUpdateRequest, UriComponentsBuilder ucb) {

		ScheduleModel scheduleRetModel = schedulerService.getDetail(pUpdateRequest.getSysSeq());
//		retModel.setDisabled(GlobalConstants.BYTE_TRUE);

		schedulerService.deactivateSchedule(scheduleRetModel);

		String message = messageSource.getMessage("Object.tskDeactivate", null, locale);
		CorrRiskResponse response = new CorrRiskResponse(scheduleRetModel.getSysSeq(), HttpStatus.OK, message, false);
		return ResponseEntity.ok(response);
	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}

}