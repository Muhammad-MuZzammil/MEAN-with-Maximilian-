class ApprovalDetailDto {
  dealSysSeq: number;

  // first approver
  firstApprDate: Date;
  firstApprUserSysSeq: number;
  firstApprUsername: string;

  // second approver
  secndApprDate: Date;
  secndApprUserSysSeq: number;
  secndApprUsername: string;
}
