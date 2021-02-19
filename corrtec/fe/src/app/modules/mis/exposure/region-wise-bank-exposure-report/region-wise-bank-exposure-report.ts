export class RegionWiseBankExposureReport {
  // GROUP_ID: number;
  // GROUP_ID_OPTIONS: string;

  userSysSeqName: string; // = "USR_SYS_SEQ"
  userSysSeqValue: number; // = 12345
  userSysSeqOptions: string; // "SW"

  siteSysSeqName: string; // = "USR_SYS_SEQ"
  siteSysSeqValue: number; // = 12345
  siteSysSeqOptions: string; // "SW"

  dateName: string; // = "USR_SYS_SEQ"
  dateValue: number; // = 12345
  dateOptions: string; // "SW"

  statusName: string; // = "USR_SYS_SEQ"
  statusValue: number; // = 12345

  reportType: string;
  lmtType: string;
  lmtMode: string;
  reportOutput: string;
  fileName: string;
}
