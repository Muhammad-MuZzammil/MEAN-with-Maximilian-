export interface PaymentEffectsLookup {
  sysSeq: Number;

  paymentSysSeq: Number;

  trxSysSeq: Number;

  partBoughtSysSeq: Number;

  collSysSeq: Number;

  guarSysSeq: Number;

  distSysSeq: Number;

  dealSysSeq: Number;

  dealContractRefNo: String;

  dealTypeSysSeq: Number;

  beforePaymentExpAmt: Number;

  beforePaymentExpAmtCV: Number;

  reduceByAmt: Number;

  reduceByAmtCV: Number;

  afterPaymentExpAmt: Number;

  afterPaymentExpAmtCV: Number;

  parentDealSysSeq: Number;

  dealBalanceAmt: Number;

  dealBalanceAmtCV: Number;

  paymentAmt: Number;

  paymentAmtCV: Number;

  afterDealBalanceAmt: Number;

  afterDealBalanceAmtCV: Number;
}
