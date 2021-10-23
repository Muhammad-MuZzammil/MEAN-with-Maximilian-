export interface MessageInbox {
  sysSeq: number;

  msgTemplateTodoSysSeq: number;

  msgTemplateEmailSysSeq: number;

  trxSysSeq: number;

  trxPbSysSeq: number;

  trxDistSeq: number;

  trxAmendSysSeq: number;

  trxPbAmendSysSeq: number;

  trxDistAmendSysSeq: number;

  sentOn: Date;

  dealStatus: number;

  msgSubject: string;

  msgDetail: number;

  read: number;
}
