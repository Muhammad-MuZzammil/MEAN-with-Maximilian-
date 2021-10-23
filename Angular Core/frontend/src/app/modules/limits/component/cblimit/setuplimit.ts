export interface SetuplimitFacilityType {
  // lmtTypeSysSeq: number;
  // lmtTypeName: string;
  // lmtTypeCode: string;
  // lmtEntitySysSeq: number;
  // lmtEntityCode: string;
  // // lmtHierarchySysSeq: number;
  // tenor: number;
  // ExpiryDate: Date;
  // cummAlloc: number;
  // cummAllocCV: number;

  // CB_LIMIT_DET_SYS_SEQ	sysSeq		Long
  // CB_LIMIT_UV_SYS_SEQ	sysSeqUV		Long
  // PRNT_CB_LIMIT_DET_SYS_SEQ	prntDETSysSeq		Long
  // LMT_ENTY_SYS_SEQ	lmtEntitySysSeq		Long
  // LMT_KEY	lmtKey		String
  // LMT_NAME	lmtName		String
  // CUMM_ALLOC_AMT	cummAlloc		BigDecimal
  // CUMM_ALLOC_AMT_CV	cummAllocCV		BigDecimal
  // TBD_LOAN_AMT_CV	loanAmtCV		BigDecimal
  // NON_CUMM_ALLOC_AMT	nonCummAlloc		BigDecimal
  // NON_CUMM_ALLOC_AMT_CV	nonCummAllocCV		BigDecimal
  // MTGT_AMT_CV	MtgAmtCv		BigDecimal
  // TBD_BORR_AMT_CV	borrowAmtCV		BigDecimal
  // UTLZ_AMT_CV	utlzAmtCV		BigDecimal
  // BLK_AMT_CV	blkAmtCV		BigDecimal
  // HIERARCHY	hierarchy		Long
  // SMT_AMT_CV	SubmitAmtCV		BigDecimal
  // TOTAL_ALLOC	totalAlloc		BigDecimal
  // TOTAL_ALLOC_CV	totalAllocCV		BigDecimal
  // TMP_ALLOC_CV	tempAllocCV		BigDecimal
  // IS_AUTO_CREATED	isAutoCreated		Integer
  // IS_TMP	isTemp		Integer
  // CODE	code		String
  // CODE_VALUE	codeValue		String
  // CODE_VALUE_DESC	codeValueDesc		String
  // LMT_STATE	lmtState		Integer
  // IS_TWO_HNDR_PCNT	isTwoHndrdPrcnt		Long
  // MDL_AMT_CV	mdlAmtCV		BigDecimal
  // LMT_KEY_FROM_TNR	lmtKeyFrmTenor		Long

  sysSeq: number; // auto generated
  masterLmtSysSeq: number; // Limit Master sysSeq
  prntDETSysSeq: number; // MT
  lmtEntitySysSeq: number; // old field ( lmtEntitySysSeq )
  lmtEntityCode: string;
  lmtEntityName: string;
  lmtKey: string; // old field ( lmtTypeCode )
  lmtName: string; // old field ( lmtTypeName )
  cummAlloc: number; // old field ( cummAlloc )
  cummAllocCV: number; // old field ( cummAllocCV )
  loanAmtCV: number; // not fill from FE
  nonCummAlloc: number; // not fill from FE
  nonCummAllocCV: number; // not fill from FE
  borrowAmtCV: number; // not fill from FE
  utlzAmtCV: number; // not fill from FE
  blkAmtCV: number; // not fill from FE
  hierarchy: number; // old field ( lmtHierarchySysSeq )
  hierarchyList: string;
  submitAmtCV: number; // not fill from FE
  totalAlloc: number; // not fill from FE
  totalAllocCV: number; // not fill from FE
  tempAllocCV: number; // not fill from FE
  isAutoCreated: number; // not fill from FE
  isTemp: number; // Fill Hard code 0
  code: number; // old field ( lmtEntityCode)
  codeValue: string; // old field ( lmtEntityName)
  codeValueDesc: string;
  codeValueSysSeq: string;
  lmtState: number; // not fill from FE
  isTwoHndrdPrcnt: number; // not fill from FE
  mdlAmtCV: number; // not fill from FE
  lmtKeyFrmTenor: number; // not fill from FE
  mtgAmtCv: number;
  tenorDate: Date;
  tenorCalender: string;
  isTenor: number;
  isTenorSelected: string;
  cbLmtTypeInfoSysSeq: number;
  cbSysSeq: number;
  masterLmtVersionNo: number;
}
