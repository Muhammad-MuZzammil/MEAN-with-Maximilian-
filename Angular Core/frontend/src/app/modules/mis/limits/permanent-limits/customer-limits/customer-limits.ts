export class CustomerLimitsDetail {
  ctrySysSeq;
  ctryName;

  ctryNameForDisplay = new Array();

  userSysSeqName: string; // = "USR_SYS_SEQ"
  userSysSeqValue: number; // = 12345
  userSysSeqOptions: string; // "SW"

  siteSysSeqName: string; // = "USR_SYS_SEQ"
  siteSysSeqValue: number; // = 12345
  siteSysSeqOptions: string; // "SW"

  statusName: string; // = "USR_SYS_SEQ"
  statusValue: number; // = 12345

  reportType: string;
  reportOutput: string;
  fileName: string;
}
