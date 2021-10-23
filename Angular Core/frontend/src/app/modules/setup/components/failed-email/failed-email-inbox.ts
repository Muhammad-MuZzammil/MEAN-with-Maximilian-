export interface FailedEmailInbox {
  sysSeq: number;

  msgTemplateSysSeq: number;

  dateStamp: Date;

  dealInfo: string;

  smtpErrorMsg: string;
}
