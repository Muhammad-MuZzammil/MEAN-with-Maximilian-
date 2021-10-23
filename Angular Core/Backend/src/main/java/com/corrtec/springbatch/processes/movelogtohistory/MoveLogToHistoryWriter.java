package com.corrtec.springbatch.processes.movelogtohistory;

import java.io.File;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import com.corrtec.springbatch.BaseItemWriter;

public class MoveLogToHistoryWriter implements BaseItemWriter<File> {

	@Override
	public void write(List<? extends File> items) throws Exception {
//		for (Iterator<? extends File> iterator = items.iterator(); iterator.hasNext();) {
//			File file = (File) iterator.next();
//			System.out.println(file.getName() + "completed writing");
//		}
		
		//processAppLogger.info("MOVE TO HISTORY COMPLETED: " + new Date()) ;
		
	}

}
