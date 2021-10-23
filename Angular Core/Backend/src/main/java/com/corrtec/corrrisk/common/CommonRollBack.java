package com.corrtec.corrrisk.common;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.corrtec.corrrisk.common.dealappstatus.DealAppStatusModel;
import com.corrtec.corrrisk.common.dealappstatus.DealAppStatusService;
import com.corrtec.corrrisk.common.translog.TransLogDto;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.partbought.PartBoughtOptimizedDetailDto;

@Service
public class CommonRollBack {
	
	
	private TransLogService transLogger;
	private DealAppStatusService appStatusService;
	
	
	@Autowired
	public CommonRollBack(TransLogService transLogger, DealAppStatusService appStatusService) {
		
		this.transLogger = transLogger;
		this.appStatusService = appStatusService;
	}



	public Long[] rollBackWork(long pvlTrxSysSeq, long secStatus) {
		List<TransLogDto> logs = transLogger.findLogForTransByRecordID(pvlTrxSysSeq);
		
		//Long rollbackto = decideRollBackTo(logs);
		List<DealAppStatusModel> appStatuses = appStatusService.findLogForTransByStatus(secStatus);
//		Long rollbackto = decideRollBackToAppStatus(logs,appStatuses);
		//
		System.out.println("YAHAN TK AGYA --" + "get App Statuses"  );
		
		Long rollbackto = -1L;
		Long changeStatus = -1L;
		Long callWF = -1L;
		List<Long> statuses = new ArrayList<>();
		for (Iterator iterator = appStatuses.iterator(); iterator.hasNext();) {
			DealAppStatusModel model = (DealAppStatusModel) iterator.next();
			statuses.add(model.appSecStatus);
			System.out.println("secStatus " + model.appSecStatus);
		}
		
		for (int i = 0; i < logs.size(); i++) {
			if( statuses.contains( logs.get(i).getLogRecStatusID())) {
				rollbackto = logs.get(i).getLogRecStatusID();
				int index = statuses.indexOf(rollbackto);
				changeStatus = appStatuses.get(index).changeLstActnStatus;
				callWF = appStatuses.get(index).callRollBack;
				break;
			}
		}
		Long[] values = {rollbackto,changeStatus,callWF};
		return values;
	}

}
