package com.corrtec.corrrisk.common.routines;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RoutineContext {

	Map<String, Routine> routines;

	@Autowired
	public RoutineContext(Map<String, Routine> routines) {
		this.routines = routines;

	}

	public RoutineResultDto executeRoutine(Long routineSysSeq) {

		return routines.get(String.valueOf(routineSysSeq)).executeRoutine();
	}

}
