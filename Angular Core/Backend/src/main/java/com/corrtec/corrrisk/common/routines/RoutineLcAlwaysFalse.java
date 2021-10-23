package com.corrtec.corrrisk.common.routines;

import org.springframework.stereotype.Component;

@Component(ConstRoutines.LC_ALWAYS_FALSE)
public class RoutineLcAlwaysFalse implements Routine {

	@Override
	public RoutineResultDto executeRoutine() {

		RoutineResultDto routineResultDto = new RoutineResultDto();
		routineResultDto.setIsTrue(false);
		return routineResultDto;
	}
	
}
