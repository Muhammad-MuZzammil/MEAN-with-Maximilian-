package com.corrtec.springbatch.processes.movelogtohistory;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Date;

import org.exolab.castor.types.DateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.batch.item.NonTransientResourceException;
import org.springframework.batch.item.ParseException;
import org.springframework.batch.item.UnexpectedInputException;
import org.springframework.beans.factory.annotation.Autowired;

import com.corrtec.core.configuration.params.sysParams.SysParamsModel;
import com.corrtec.core.configuration.params.sysParams.SysParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.springbatch.BaseItemReader;

public class MoveLogToHistoryReader implements BaseItemReader<File> {

	SysParamsModel sysParams;
	List<File> files;
	int index = 0;
	File file;
	@Autowired
	SysParamsService sysParamsService;
//	@Autowired
//	MoveToHistoryService moveToHistoryService;
	
	
	@BeforeStep
    public void before(StepExecution stepExecution) {
		//  try {
		//   		Thread.sleep(20000);
		//   	} catch (InterruptedException e) {
		//   		// TODO Auto-generated catch block
		//   		e.printStackTrace();
		//   	}
		
		processAppLogger.info("Fetching Log files list." ) ;
		
		if(files == null) {
		String pathOfOldLogs="";

					
			pathOfOldLogs =  (sysParamsService.getDetail(1l)).getProcessLogFolder();
		
		try 
		{
			File directoryPath = new File(pathOfOldLogs);
			File filesList[] = directoryPath.listFiles();
			files = new ArrayList<File>();

			for(int i = 0 ;i<filesList.length;i++ ) {
				
				
				if ((filesList[i].getName()).contains("ProcessLog")) {
						files.add((File)filesList[i]);
					}
			}
			
			//processAppLogger.info( files.size()  + " file(s) found." ) ;
			
		}
		catch (Exception e) {
			throw new CorrCustomException("batch.cantfindlogpath", null);
		}
		}
		
	}
	
	@Override
	public File read() throws Exception, UnexpectedInputException, ParseException, NonTransientResourceException {
		
		if(index < files.size()) {
			return files.get(index++);
		}
		return null;
	}
	
}
