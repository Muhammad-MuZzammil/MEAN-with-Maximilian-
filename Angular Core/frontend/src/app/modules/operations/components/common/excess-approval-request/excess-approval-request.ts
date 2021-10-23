export class ExcessApprovalRequest {
  sysSeq: number;
  dlTypeSysSeq: number;
  trxAmdSysSeq: number;
  trxSysSeq: number;
  trxPbSysSeq: number;
  trxDistSysSeq: number;
  trxPbAmdSysSeq: number;
  commentText: string;
  status: number;
  rqstDate: Date;
  ExcessFor: number;
  ExcessRqstType: number;
  balAmount: number;
  balAmountCv: number;
  dealTypeCode: string;
  dealTypeName: string;

  systemRefNo: string;
  incidentialDealIndicator: string;

  //commentDto

  commentType: number;
  commentUserSysSeq: number;
  commentUserName: string;
  parentDealType: string;
  parentDealStatus: number;
  parentDealStatusDescr: string;
  parentDealSysSeq: number;
  commentStatus: string;
  commentTimeStamp: Date;
  siteCode: string;
  childDealType: string;
  childDealStatus: number;
  childDealStatusDescr: string;
  childDealSysSeq: number;
}
