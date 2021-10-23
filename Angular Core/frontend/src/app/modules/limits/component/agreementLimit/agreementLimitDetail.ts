export class AgreementDetail {
  sysSeq: number;
  agreementCode: string;
  agreementName: string;
  status: number;
  statusDescr: string;
  versionNo: number;
  prodType: number;
  createDate: Date;
  effectiveDate: Date;
  agreementPriority: number;
  agreementCcy: number;
  agreementCcyCode: string;
  minExposureCcyRate: number;
  agreementAmount: number;
  reviewDate: Date;
  agreementPriorityNo: number;
  agreementCcyRate: number;
  dealUpTenor: number;
  dealUpTenorType: string;
  minExposureAmt: number;
  minExposureCcy: number;
  minExposureCcyCode: string;
  minExposureAmtCV: number;
  bankSharePcnt: number;
  feeBasis: number;

  agreementAmountCV: number;
  expiryDate: Date;

  invstrShare: number;
  appFeeBPS: number;
  brockCode: string;

  brockBank: number;
  brockLocation: string;
  brockEmail: string;
  brockAddrss: string;
  brockPhone: string;

  notifyInvestorNoOfDays: number;
  genNoteAfterNoOfDays: number;

  adminComments: string;
  genRestrictions: string;
  excepRestrictions: string;

  brockComments: string;
  dealAgreement: number;

  globalInternalAmountCV: number;
  globalInternalAmount: number;
}
