export interface CommentDTO {
  sysSeq: number;
  commentText: string;
  commentType: number;
  commentTimeStamp: Date;
  reserveTimeStamp: string;

  siteCode: string;
  checkReserve: boolean;

  standardCommSysSeq: number;
  standardCommHeader: string;
  standardCommDescr: string;

  commentUserSysSeq: number;
  commentUserName: string;

  parentDealType: string;
  parentDealStatus: number;
  parentDealStatusDescr: string;
  commentStatus: string;
  parentDealSysSeq: number;

  childDealType: string;
  childDealStatus: number;
  childDealStatusDescr: string;
  childDealSysSeq: number;
}
