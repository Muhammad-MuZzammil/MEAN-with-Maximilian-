export class Schedule {
  sysSeq: number;
  processSysSeq: number;
  processCode: string;
  processName: string;
  scheduleCode: string;
  scheduleName: string;
  cronExpression: string;
  readableCron: string;
  lastExecution: Date;
  nextExecution: Date;
  versionNo: number;
  status: number;
  statusDescr: string;
  isQueued: number;
  isExecuting: number;
  isManual: number;
  mode: string;
  processStatus: string;
  isActionBased: number;
}
