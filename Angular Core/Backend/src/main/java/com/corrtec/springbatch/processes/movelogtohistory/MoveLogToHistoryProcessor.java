package com.corrtec.springbatch.processes.movelogtohistory;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;

import com.corrtec.core.configuration.params.sysParams.SysParamsService;

public class MoveLogToHistoryProcessor implements ItemProcessor<File,File> {

	@Autowired
	SysParamsService sysParamsService;
	
	public final Logger processAppLogger = LoggerFactory.getLogger("processlog");
	
	//@SuppressWarnings("deprecation")
	@Override
	public File process(File item) throws Exception {
		
		
		if(item.isFile()) {
			
			long lastModified = item.lastModified();

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
			
			Date currentDate = sdf.parse(sdf.format(new Date()));
			Date dateLastModified = sdf.parse(sdf.format(new Date(lastModified)));
			
			long remaining = currentDate.getTime() - dateLastModified.getTime();
			long differenceDays = remaining / (1000*60*60*24);
			
			
			processAppLogger.info( "File name " + item.getName() + " has last modified date : " +  dateLastModified.getTime() + ". Day difference calculated by system is  " + differenceDays +  " and system param value is " + (sysParamsService.getDetail(1l)).getProcessLogMoveToHistoryAfterDays() +" .")  ; 

			
			try
			{
				if(differenceDays >= (sysParamsService.getDetail(1l)).getProcessLogMoveToHistoryAfterDays()) 
				{
					String moveToPath = (sysParamsService.getDetail(1l)).getProcessLogHistoryFolder();
					
					processAppLogger.info( "Moving  file name " + item.getName() + " dated : " +  dateLastModified.getTime() + " to Log history folder.")  ; 
					 
					if(System.getProperty("os.name").toLowerCase().contains("linux"))
					{
						moveToPath = moveToPath + "/" + item.getName();
						File tempFile = new File(moveToPath);
						Files.copy(item.toPath(), tempFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
						
					} 
					else 
						if (System.getProperty("os.name").toLowerCase().contains("windows"))
						{
							moveToPath = moveToPath + "\\" + item.getName();
							File tempFile = new File(moveToPath);
							Files.copy(item.toPath(), tempFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
						}
					
					Files.delete(item.toPath());
					
					processAppLogger.info( "file name " + item.getName() + " moved sucessfully")  ;
					
				}
			}
			catch(Exception e){
				
				processAppLogger.error("Error occurred in processing " + e.getMessage());
			}
			
		}
		return item;
	}

}
