export interface Routine {
  sysSeq: number;
  autoApprovalRuleSysSeq: number;
  wfLimitCheckRoutineSysSeq: number;
  wfLimitCheckRoutineModel: {
    sysSeq: number;
    lcRoutineCode: string;
    lcRoutineDescr: string;
    isOwnsIsReportFlag: number;
  };
}
