export class TransactionAmendGuarantor {
  prntTransactionAmdSysSeq: number;
  trxAmdGuarSysSeq: number;
  amendmentMode: number;
  amendmentModeAmount: number;
  amendmentModeAmountCv: number;

  guarExpDate: Date;

  guarAmount: number;

  guarAmountCv: number;

  ccyRate: number;

  guarPcnt: number;

  prevEffGuarAmt: number;

  prevEffGuarAmtCv: number;

  guarPaidAmount: number;

  guarPaidAmountCv: number;

  effGuarAmount: number;

  effGuarAmountCv: number;

  guarInformation: string;

  ccySysSeq: number;
  ccyName: string;

  cpBranchName: string;

  guarCpSysSeq: number; // map
  guarCpCode: string;
  guarCpName: string;

  custSysSeq: number; //map
  custCode: string;
  custName: string;

  dcrSysSeq: number; //map
  dcrCode: string;
  dcrName: string;

  icrSysSeq: number; //map
  icrCode: string;
  icrName: string;

  icr2SysSeq: number; //map
  icr2Code: string;
  icr2Name: string;

  pcpSysSeq: number; //map
  pcpCode: string;
  pcpName: string;

  //  The Counter Party Tier Name needs NOT TO BE fetched from the repository
  //  Unless there is a special need, there is no need for the CBTier Name in the
  //  Dto
  //  No need for "code field" for CBTier and Customer Group data

  //map all

  cpCbtierSysSeq: number;
  custCbtierSysSeq: number;
  dcrCbtierSysSeq: number;
  icrCbtierSysSeq: number;
  icr2CbtierSysSeq: number;
  pcpCbtierSysSeq: number;

  // ----
  cpCustGrpSysSeq: number; //map
  cpCustGrpName: string;

  cpIsLclRisk: number; //map

  custCustGrpSysSeq: number; //map
  custCustGrpName: string;

  custIsLclRisk: number; //map

  dcrCustGrpSysSeq: number; //map
  dcrCustGrpName: string;

  dcrIsLclRisk: number; //map

  icrCustGrpSysSeq: number; //map
  icrCustGrpName: string;

  icrIsLclRisk: number; //map

  icr2CustGrpSysSeq: number; //map
  icr2CustGrpName: string;

  icr2IsLclRisk: number; //map

  pcpCustGrpSysSeq: number; //map
  pcpCustGrpName: string;

  pcpIsLclRisk: number; //map
}
