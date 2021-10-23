package com.corrtec.corrrisk.common.routines;

import org.springframework.stereotype.Component;

@Component(ConstRoutines.LC_ALWAYS_TRUE)
public class RoutineLcAlwaysTrue implements Routine {

	@Override
	public RoutineResultDto executeRoutine() {

		RoutineResultDto routineResultDto = new RoutineResultDto();
		routineResultDto.setIsTrue(true);
		return routineResultDto;
	}

}
