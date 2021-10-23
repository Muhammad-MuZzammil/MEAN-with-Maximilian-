package com.corrtec.corrrisk.violations.common;

public enum EnumViolationCheckRoutine {

	AMT_EXCESS(ConstViolationCheckRoutines.AMT_EXCESS), 
	TENOR_EXCESS(ConstViolationCheckRoutines.TENOR_EXCESS),
	STATUS_CHECK(ConstViolationCheckRoutines.STATUS_CHECK),
	RESTRICTIONS_CHECK(ConstViolationCheckRoutines.RESTRICTIONS_CHECK),
	EXPIRY_CHECK(ConstViolationCheckRoutines.EXPIRY_CHECK),
	ISRESTRICTED_CHECK(ConstViolationCheckRoutines.ISRESTRICTED_CHECK),
	UOL_CHECK(ConstViolationCheckRoutines.UOL_CHECK);

	private final String violationCheckRoutinesSysSeq;

	private EnumViolationCheckRoutine(String violationCheckRoutinesSysSeq) {
		this.violationCheckRoutinesSysSeq = violationCheckRoutinesSysSeq;
	}

	public String getViolationCheckRoutinesSysSeq() {
		return violationCheckRoutinesSysSeq;
	}
}
