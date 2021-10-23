package com.corrtec.corrrisk.messaging.common.message;

import java.math.BigDecimal;
import java.util.Date;

public class DealTokenValuesDto {

	//Transaction fields
	
	private Long trxSysSeq;
	private String trxAppName; 
	private String trxBeneName; 
	private String trxSiteCode; 
	private BigDecimal trxCcyRate; 
	private String trxCtCode; 
	private String trxContrRefNo; 
	private String trxCbname; 
	private String trxDcrName; 
	private String trxGdsCode; 
	private BigDecimal trxTotalGrosMrgn; 
	private Date trxMatDate;
	private BigDecimal trxTotalNetMrgn; 
	private String trxProductName; 
	private Date trxExpDate; 
	private Date trxLastShipDate; 
	private String trxShipmentFinalDestCtryName; 
	private String trxShipmentFromCtryName; 
	private String trxShipmentToCtryName;
	private String trxShipmentViaCtryName; 
	private String trxTfsRefNo;
	private BigDecimal trxMaxTrxAmount; 
	private BigDecimal trxBalAmount; 
	private int trxStatus;
	private BigDecimal trxBalAmountCv;
	private Date trxApprValDate;
	
	
	//TransactionAmendment fields
	
		private Long trxASysSeq;
		private String trxAAppName; 
		private String trxABeneName; 
		private String trxASiteCode; 
		private BigDecimal trxACcyRate; 
		private String trxACtCode; 
		private String trxAContrRefNo; 
		private String trxACbname; 
		private String trxADcrName; 
		private String trxAGdsCode; 
		private BigDecimal trxATotalGrosMrgn; 
		private Date trxAMatDate;
		private BigDecimal trxATotalNetMrgn; 
		private String trxAProductName; 
		private Date trxAExpDate; 
		private Date trxALastShipDate; 
		private String trxAShipmentFinalDestCtryName; 
		private String trxAShipmentFromCtryName; 
		private String trxAShipmentToCtryName;
		private String trxAShipmentViaCtryName; 
		private String trxATfsRefNo;
		private BigDecimal trxAMaxTrxAmount; 
		private BigDecimal trxABalAmount; 
		private int trxAStatus;
		private BigDecimal trxABalAmountCv;
		private Date trxAApprValDate;
		
		
	//PartBought Fields
	
	private Long pbSysSeq;
	private String pbAppName;
	private String pbBeneName; 
	private String pbSiteCode; 
	private BigDecimal pbCcyRate; 
	private String pbCtCode; 
	private String pbContrRefNo; 
	private String pbCbname; 
	private String pbCtryName; 
	private String pbGdsCode; 
	private BigDecimal pbTotalGrosMrgn; 
	private Date pbExpDate; 
	private Date pbLastShipDate;
	private Date pbMatDate; 
	private BigDecimal pbTotalNetMrgn; 
	private BigDecimal pbPurchaseAmount; 
	private BigDecimal pbBalAmount; 
	private String pbProductName; 
	private Date pbPurchaseDate; 
	private String pbSellerCbName; 
	private String pbSellerRefNo; 
	private String pbTfsRefNo; 
	private BigDecimal pbMaxTrxAmount; 
	private BigDecimal pbTrxBalAmount; 
	private int pbStatus;
	private BigDecimal pbBalAmountCv;
	private Date pbApprValDate;
	
	//PartBought Amendment Fields
	
		private Long pbASysSeq;
		private String pbAAppName;
		private String pbABeneName; 
		private String pbASiteCode; 
		private BigDecimal pbACcyRate; 
		private String pbACtCode; 
		private String pbAContrRefNo; 
		private String pbACbname; 
		private String pbACtryName; 
		private String pbAGdsCode; 
		private BigDecimal pbATotalGrosMrgn; 
		private Date pbAExpDate; 
		private Date pbALastShipDate;
		private Date pbAMatDate; 
		private BigDecimal pbATotalNetMrgn; 
		private BigDecimal pbAPurchaseAmount; 
		private BigDecimal pbABalAmount; 
		private String pbAProductName; 
		private Date pbAPurchaseDate; 
		private String pbASellerCbName; 
		private String pbASellerRefNo; 
		private String pbATfsRefNo; 
		private BigDecimal pbAMaxTrxAmount; 
		private BigDecimal pbATrxBalAmount; 
		private int pbAStatus;
		private BigDecimal pbABalAmountCv;
		private Date pbAApprValDate;

//	 Distribution Fields
	
	private Long distSysSeq;
	private String distSiteCode;
	private BigDecimal distCcyRate; 
	private String distCtryName; 
	private String distRefNo; 
	private BigDecimal distBalAmount; 
	private BigDecimal distGrossTotalMarginAmount;
	private Date distMatDate; // Maturity Date
	private BigDecimal distNetTotalMarginAmount;
	private BigDecimal distTrxBalAmount; 
	private int distStatus;
	private BigDecimal distBalAmountCv;
	
	
//	 Distribution Amendment Fields
	
	private Long distAmendSysSeq;
	private String distAmendSiteCode;
	private BigDecimal distAmendCcyRate; 
	private String distAmendCtryName; 
	private String distAmendRefNo; 
	private BigDecimal distAmendBalAmount; 
	private BigDecimal distAmendGrossTotalMarginAmount;
	private Date distAmendMatDate; // Maturity Date
	private BigDecimal distAmendNetTotalMarginAmount;
	private BigDecimal distAmendTrxBalAmount; 
	private int distAmendStatus;
	private BigDecimal distAmendBalAmountCv;
	
	// Maturity Schedule 
	
	private Long msSysSeq;
	private Long msTrxSysSeq;
	private Long msPartBoughtSysSeq;
	private String maturityRefNo;// RefNo
	private Date expPaymentDate;
	private String msContrRefNo; // contrRefNo
	private String msCbname; // CBNAME
	public Long getTrxSysSeq() {
		return trxSysSeq;
	}
	public void setTrxSysSeq(Long trxSysSeq) {
		this.trxSysSeq = trxSysSeq;
	}
	public String getTrxAppName() {
		return trxAppName;
	}
	public void setTrxAppName(String trxAppName) {
		this.trxAppName = trxAppName;
	}
	public String getTrxBeneName() {
		return trxBeneName;
	}
	public void setTrxBeneName(String trxBeneName) {
		this.trxBeneName = trxBeneName;
	}
	public String getTrxSiteCode() {
		return trxSiteCode;
	}
	public void setTrxSiteCode(String trxSiteCode) {
		this.trxSiteCode = trxSiteCode;
	}
	public BigDecimal getTrxCcyRate() {
		return trxCcyRate;
	}
	public void setTrxCcyRate(BigDecimal trxCcyRate) {
		this.trxCcyRate = trxCcyRate;
	}
	public String getTrxCtCode() {
		return trxCtCode;
	}
	public void setTrxCtCode(String trxCtCode) {
		this.trxCtCode = trxCtCode;
	}
	public String getTrxContrRefNo() {
		return trxContrRefNo;
	}
	public void setTrxContrRefNo(String trxContrRefNo) {
		this.trxContrRefNo = trxContrRefNo;
	}
	public String getTrxCbname() {
		return trxCbname;
	}
	public void setTrxCbname(String trxCbname) {
		this.trxCbname = trxCbname;
	}
	public String getTrxDcrName() {
		return trxDcrName;
	}
	public void setTrxDcrName(String trxDcrName) {
		this.trxDcrName = trxDcrName;
	}
	public String getTrxGdsCode() {
		return trxGdsCode;
	}
	public void setTrxGdsCode(String trxGdsCode) {
		this.trxGdsCode = trxGdsCode;
	}
	public BigDecimal getTrxTotalGrosMrgn() {
		return trxTotalGrosMrgn;
	}
	public void setTrxTotalGrosMrgn(BigDecimal trxTotalGrosMrgn) {
		this.trxTotalGrosMrgn = trxTotalGrosMrgn;
	}
	public Date getTrxMatDate() {
		return trxMatDate;
	}
	public void setTrxMatDate(Date trxMatDate) {
		this.trxMatDate = trxMatDate;
	}
	public BigDecimal getTrxTotalNetMrgn() {
		return trxTotalNetMrgn;
	}
	public void setTrxTotalNetMrgn(BigDecimal trxTotalNetMrgn) {
		this.trxTotalNetMrgn = trxTotalNetMrgn;
	}
	public String getTrxProductName() {
		return trxProductName;
	}
	public void setTrxProductName(String trxProductName) {
		this.trxProductName = trxProductName;
	}
	public Date getTrxExpDate() {
		return trxExpDate;
	}
	public void setTrxExpDate(Date trxExpDate) {
		this.trxExpDate = trxExpDate;
	}
	public Date getTrxLastShipDate() {
		return trxLastShipDate;
	}
	public void setTrxLastShipDate(Date trxLastShipDate) {
		this.trxLastShipDate = trxLastShipDate;
	}
	public String getTrxShipmentFinalDestCtryName() {
		return trxShipmentFinalDestCtryName;
	}
	public void setTrxShipmentFinalDestCtryName(String trxShipmentFinalDestCtryName) {
		this.trxShipmentFinalDestCtryName = trxShipmentFinalDestCtryName;
	}
	public String getTrxShipmentFromCtryName() {
		return trxShipmentFromCtryName;
	}
	public void setTrxShipmentFromCtryName(String trxShipmentFromCtryName) {
		this.trxShipmentFromCtryName = trxShipmentFromCtryName;
	}
	public String getTrxShipmentToCtryName() {
		return trxShipmentToCtryName;
	}
	public void setTrxShipmentToCtryName(String trxShipmentToCtryName) {
		this.trxShipmentToCtryName = trxShipmentToCtryName;
	}
	public String getTrxShipmentViaCtryName() {
		return trxShipmentViaCtryName;
	}
	public void setTrxShipmentViaCtryName(String trxShipmentViaCtryName) {
		this.trxShipmentViaCtryName = trxShipmentViaCtryName;
	}
	public String getTrxTfsRefNo() {
		return trxTfsRefNo;
	}
	public void setTrxTfsRefNo(String trxTfsRefNo) {
		this.trxTfsRefNo = trxTfsRefNo;
	}
	public BigDecimal getTrxMaxTrxAmount() {
		return trxMaxTrxAmount;
	}
	public void setTrxMaxTrxAmount(BigDecimal trxMaxTrxAmount) {
		this.trxMaxTrxAmount = trxMaxTrxAmount;
	}
	public BigDecimal getTrxBalAmount() {
		return trxBalAmount;
	}
	public void setTrxBalAmount(BigDecimal trxBalAmount) {
		this.trxBalAmount = trxBalAmount;
	}
	public int getTrxStatus() {
		return trxStatus;
	}
	public void setTrxStatus(int trxStatus) {
		this.trxStatus = trxStatus;
	}
	public BigDecimal getTrxBalAmountCv() {
		return trxBalAmountCv;
	}
	public void setTrxBalAmountCv(BigDecimal trxBalAmountCv) {
		this.trxBalAmountCv = trxBalAmountCv;
	}
	public Date getTrxApprValDate() {
		return trxApprValDate;
	}
	public void setTrxApprValDate(Date trxApprValDate) {
		this.trxApprValDate = trxApprValDate;
	}
	public Long getTrxASysSeq() {
		return trxASysSeq;
	}
	public void setTrxASysSeq(Long trxASysSeq) {
		this.trxASysSeq = trxASysSeq;
	}
	public String getTrxAAppName() {
		return trxAAppName;
	}
	public void setTrxAAppName(String trxAAppName) {
		this.trxAAppName = trxAAppName;
	}
	public String getTrxABeneName() {
		return trxABeneName;
	}
	public void setTrxABeneName(String trxABeneName) {
		this.trxABeneName = trxABeneName;
	}
	public String getTrxASiteCode() {
		return trxASiteCode;
	}
	public void setTrxASiteCode(String trxASiteCode) {
		this.trxASiteCode = trxASiteCode;
	}
	public BigDecimal getTrxACcyRate() {
		return trxACcyRate;
	}
	public void setTrxACcyRate(BigDecimal trxACcyRate) {
		this.trxACcyRate = trxACcyRate;
	}
	public String getTrxACtCode() {
		return trxACtCode;
	}
	public void setTrxACtCode(String trxACtCode) {
		this.trxACtCode = trxACtCode;
	}
	public String getTrxAContrRefNo() {
		return trxAContrRefNo;
	}
	public void setTrxAContrRefNo(String trxAContrRefNo) {
		this.trxAContrRefNo = trxAContrRefNo;
	}
	public String getTrxACbname() {
		return trxACbname;
	}
	public void setTrxACbname(String trxACbname) {
		this.trxACbname = trxACbname;
	}
	public String getTrxADcrName() {
		return trxADcrName;
	}
	public void setTrxADcrName(String trxADcrName) {
		this.trxADcrName = trxADcrName;
	}
	public String getTrxAGdsCode() {
		return trxAGdsCode;
	}
	public void setTrxAGdsCode(String trxAGdsCode) {
		this.trxAGdsCode = trxAGdsCode;
	}
	public BigDecimal getTrxATotalGrosMrgn() {
		return trxATotalGrosMrgn;
	}
	public void setTrxATotalGrosMrgn(BigDecimal trxATotalGrosMrgn) {
		this.trxATotalGrosMrgn = trxATotalGrosMrgn;
	}
	public Date getTrxAMatDate() {
		return trxAMatDate;
	}
	public void setTrxAMatDate(Date trxAMatDate) {
		this.trxAMatDate = trxAMatDate;
	}
	public BigDecimal getTrxATotalNetMrgn() {
		return trxATotalNetMrgn;
	}
	public void setTrxATotalNetMrgn(BigDecimal trxATotalNetMrgn) {
		this.trxATotalNetMrgn = trxATotalNetMrgn;
	}
	public String getTrxAProductName() {
		return trxAProductName;
	}
	public void setTrxAProductName(String trxAProductName) {
		this.trxAProductName = trxAProductName;
	}
	public Date getTrxAExpDate() {
		return trxAExpDate;
	}
	public void setTrxAExpDate(Date trxAExpDate) {
		this.trxAExpDate = trxAExpDate;
	}
	public Date getTrxALastShipDate() {
		return trxALastShipDate;
	}
	public void setTrxALastShipDate(Date trxALastShipDate) {
		this.trxALastShipDate = trxALastShipDate;
	}
	public String getTrxAShipmentFinalDestCtryName() {
		return trxAShipmentFinalDestCtryName;
	}
	public void setTrxAShipmentFinalDestCtryName(String trxAShipmentFinalDestCtryName) {
		this.trxAShipmentFinalDestCtryName = trxAShipmentFinalDestCtryName;
	}
	public String getTrxAShipmentFromCtryName() {
		return trxAShipmentFromCtryName;
	}
	public void setTrxAShipmentFromCtryName(String trxAShipmentFromCtryName) {
		this.trxAShipmentFromCtryName = trxAShipmentFromCtryName;
	}
	public String getTrxAShipmentToCtryName() {
		return trxAShipmentToCtryName;
	}
	public void setTrxAShipmentToCtryName(String trxAShipmentToCtryName) {
		this.trxAShipmentToCtryName = trxAShipmentToCtryName;
	}
	public String getTrxAShipmentViaCtryName() {
		return trxAShipmentViaCtryName;
	}
	public void setTrxAShipmentViaCtryName(String trxAShipmentViaCtryName) {
		this.trxAShipmentViaCtryName = trxAShipmentViaCtryName;
	}
	public String getTrxATfsRefNo() {
		return trxATfsRefNo;
	}
	public void setTrxATfsRefNo(String trxATfsRefNo) {
		this.trxATfsRefNo = trxATfsRefNo;
	}
	public BigDecimal getTrxAMaxTrxAmount() {
		return trxAMaxTrxAmount;
	}
	public void setTrxAMaxTrxAmount(BigDecimal trxAMaxTrxAmount) {
		this.trxAMaxTrxAmount = trxAMaxTrxAmount;
	}
	public BigDecimal getTrxABalAmount() {
		return trxABalAmount;
	}
	public void setTrxABalAmount(BigDecimal trxABalAmount) {
		this.trxABalAmount = trxABalAmount;
	}
	public int getTrxAStatus() {
		return trxAStatus;
	}
	public void setTrxAStatus(int trxAStatus) {
		this.trxAStatus = trxAStatus;
	}
	public BigDecimal getTrxABalAmountCv() {
		return trxABalAmountCv;
	}
	public void setTrxABalAmountCv(BigDecimal trxABalAmountCv) {
		this.trxABalAmountCv = trxABalAmountCv;
	}
	public Date getTrxAApprValDate() {
		return trxAApprValDate;
	}
	public void setTrxAApprValDate(Date trxAApprValDate) {
		this.trxAApprValDate = trxAApprValDate;
	}
	public Long getPbSysSeq() {
		return pbSysSeq;
	}
	public void setPbSysSeq(Long pbSysSeq) {
		this.pbSysSeq = pbSysSeq;
	}
	public String getPbAppName() {
		return pbAppName;
	}
	public void setPbAppName(String pbAppName) {
		this.pbAppName = pbAppName;
	}
	public String getPbBeneName() {
		return pbBeneName;
	}
	public void setPbBeneName(String pbBeneName) {
		this.pbBeneName = pbBeneName;
	}
	public String getPbSiteCode() {
		return pbSiteCode;
	}
	public void setPbSiteCode(String pbSiteCode) {
		this.pbSiteCode = pbSiteCode;
	}
	public BigDecimal getPbCcyRate() {
		return pbCcyRate;
	}
	public void setPbCcyRate(BigDecimal pbCcyRate) {
		this.pbCcyRate = pbCcyRate;
	}
	public String getPbCtCode() {
		return pbCtCode;
	}
	public void setPbCtCode(String pbCtCode) {
		this.pbCtCode = pbCtCode;
	}
	public String getPbContrRefNo() {
		return pbContrRefNo;
	}
	public void setPbContrRefNo(String pbContrRefNo) {
		this.pbContrRefNo = pbContrRefNo;
	}
	public String getPbCbname() {
		return pbCbname;
	}
	public void setPbCbname(String pbCbname) {
		this.pbCbname = pbCbname;
	}
	public String getPbCtryName() {
		return pbCtryName;
	}
	public void setPbCtryName(String pbCtryName) {
		this.pbCtryName = pbCtryName;
	}
	public String getPbGdsCode() {
		return pbGdsCode;
	}
	public void setPbGdsCode(String pbGdsCode) {
		this.pbGdsCode = pbGdsCode;
	}
	public BigDecimal getPbTotalGrosMrgn() {
		return pbTotalGrosMrgn;
	}
	public void setPbTotalGrosMrgn(BigDecimal pbTotalGrosMrgn) {
		this.pbTotalGrosMrgn = pbTotalGrosMrgn;
	}
	public Date getPbExpDate() {
		return pbExpDate;
	}
	public void setPbExpDate(Date pbExpDate) {
		this.pbExpDate = pbExpDate;
	}
	public Date getPbLastShipDate() {
		return pbLastShipDate;
	}
	public void setPbLastShipDate(Date pbLastShipDate) {
		this.pbLastShipDate = pbLastShipDate;
	}
	public Date getPbMatDate() {
		return pbMatDate;
	}
	public void setPbMatDate(Date pbMatDate) {
		this.pbMatDate = pbMatDate;
	}
	public BigDecimal getPbTotalNetMrgn() {
		return pbTotalNetMrgn;
	}
	public void setPbTotalNetMrgn(BigDecimal pbTotalNetMrgn) {
		this.pbTotalNetMrgn = pbTotalNetMrgn;
	}
	public BigDecimal getPbPurchaseAmount() {
		return pbPurchaseAmount;
	}
	public void setPbPurchaseAmount(BigDecimal pbPurchaseAmount) {
		this.pbPurchaseAmount = pbPurchaseAmount;
	}
	public BigDecimal getPbBalAmount() {
		return pbBalAmount;
	}
	public void setPbBalAmount(BigDecimal pbBalAmount) {
		this.pbBalAmount = pbBalAmount;
	}
	public String getPbProductName() {
		return pbProductName;
	}
	public void setPbProductName(String pbProductName) {
		this.pbProductName = pbProductName;
	}
	public Date getPbPurchaseDate() {
		return pbPurchaseDate;
	}
	public void setPbPurchaseDate(Date pbPurchaseDate) {
		this.pbPurchaseDate = pbPurchaseDate;
	}
	public String getPbSellerCbName() {
		return pbSellerCbName;
	}
	public void setPbSellerCbName(String pbSellerCbName) {
		this.pbSellerCbName = pbSellerCbName;
	}
	public String getPbSellerRefNo() {
		return pbSellerRefNo;
	}
	public void setPbSellerRefNo(String pbSellerRefNo) {
		this.pbSellerRefNo = pbSellerRefNo;
	}
	public String getPbTfsRefNo() {
		return pbTfsRefNo;
	}
	public void setPbTfsRefNo(String pbTfsRefNo) {
		this.pbTfsRefNo = pbTfsRefNo;
	}
	public BigDecimal getPbMaxTrxAmount() {
		return pbMaxTrxAmount;
	}
	public void setPbMaxTrxAmount(BigDecimal pbMaxTrxAmount) {
		this.pbMaxTrxAmount = pbMaxTrxAmount;
	}
	public BigDecimal getPbTrxBalAmount() {
		return pbTrxBalAmount;
	}
	public void setPbTrxBalAmount(BigDecimal pbTrxBalAmount) {
		this.pbTrxBalAmount = pbTrxBalAmount;
	}
	public int getPbStatus() {
		return pbStatus;
	}
	public void setPbStatus(int pbStatus) {
		this.pbStatus = pbStatus;
	}
	public BigDecimal getPbBalAmountCv() {
		return pbBalAmountCv;
	}
	public void setPbBalAmountCv(BigDecimal pbBalAmountCv) {
		this.pbBalAmountCv = pbBalAmountCv;
	}
	public Date getPbApprValDate() {
		return pbApprValDate;
	}
	public void setPbApprValDate(Date pbApprValDate) {
		this.pbApprValDate = pbApprValDate;
	}
	public Long getPbASysSeq() {
		return pbASysSeq;
	}
	public void setPbASysSeq(Long pbASysSeq) {
		this.pbASysSeq = pbASysSeq;
	}
	public String getPbAAppName() {
		return pbAAppName;
	}
	public void setPbAAppName(String pbAAppName) {
		this.pbAAppName = pbAAppName;
	}
	public String getPbABeneName() {
		return pbABeneName;
	}
	public void setPbABeneName(String pbABeneName) {
		this.pbABeneName = pbABeneName;
	}
	public String getPbASiteCode() {
		return pbASiteCode;
	}
	public void setPbASiteCode(String pbASiteCode) {
		this.pbASiteCode = pbASiteCode;
	}
	public BigDecimal getPbACcyRate() {
		return pbACcyRate;
	}
	public void setPbACcyRate(BigDecimal pbACcyRate) {
		this.pbACcyRate = pbACcyRate;
	}
	public String getPbACtCode() {
		return pbACtCode;
	}
	public void setPbACtCode(String pbACtCode) {
		this.pbACtCode = pbACtCode;
	}
	public String getPbAContrRefNo() {
		return pbAContrRefNo;
	}
	public void setPbAContrRefNo(String pbAContrRefNo) {
		this.pbAContrRefNo = pbAContrRefNo;
	}
	public String getPbACbname() {
		return pbACbname;
	}
	public void setPbACbname(String pbACbname) {
		this.pbACbname = pbACbname;
	}
	public String getPbACtryName() {
		return pbACtryName;
	}
	public void setPbACtryName(String pbACtryName) {
		this.pbACtryName = pbACtryName;
	}
	public String getPbAGdsCode() {
		return pbAGdsCode;
	}
	public void setPbAGdsCode(String pbAGdsCode) {
		this.pbAGdsCode = pbAGdsCode;
	}
	public BigDecimal getPbATotalGrosMrgn() {
		return pbATotalGrosMrgn;
	}
	public void setPbATotalGrosMrgn(BigDecimal pbATotalGrosMrgn) {
		this.pbATotalGrosMrgn = pbATotalGrosMrgn;
	}
	public Date getPbAExpDate() {
		return pbAExpDate;
	}
	public void setPbAExpDate(Date pbAExpDate) {
		this.pbAExpDate = pbAExpDate;
	}
	public Date getPbALastShipDate() {
		return pbALastShipDate;
	}
	public void setPbALastShipDate(Date pbALastShipDate) {
		this.pbALastShipDate = pbALastShipDate;
	}
	public Date getPbAMatDate() {
		return pbAMatDate;
	}
	public void setPbAMatDate(Date pbAMatDate) {
		this.pbAMatDate = pbAMatDate;
	}
	public BigDecimal getPbATotalNetMrgn() {
		return pbATotalNetMrgn;
	}
	public void setPbATotalNetMrgn(BigDecimal pbATotalNetMrgn) {
		this.pbATotalNetMrgn = pbATotalNetMrgn;
	}
	public BigDecimal getPbAPurchaseAmount() {
		return pbAPurchaseAmount;
	}
	public void setPbAPurchaseAmount(BigDecimal pbAPurchaseAmount) {
		this.pbAPurchaseAmount = pbAPurchaseAmount;
	}
	public BigDecimal getPbABalAmount() {
		return pbABalAmount;
	}
	public void setPbABalAmount(BigDecimal pbABalAmount) {
		this.pbABalAmount = pbABalAmount;
	}
	public String getPbAProductName() {
		return pbAProductName;
	}
	public void setPbAProductName(String pbAProductName) {
		this.pbAProductName = pbAProductName;
	}
	public Date getPbAPurchaseDate() {
		return pbAPurchaseDate;
	}
	public void setPbAPurchaseDate(Date pbAPurchaseDate) {
		this.pbAPurchaseDate = pbAPurchaseDate;
	}
	public String getPbASellerCbName() {
		return pbASellerCbName;
	}
	public void setPbASellerCbName(String pbASellerCbName) {
		this.pbASellerCbName = pbASellerCbName;
	}
	public String getPbASellerRefNo() {
		return pbASellerRefNo;
	}
	public void setPbASellerRefNo(String pbASellerRefNo) {
		this.pbASellerRefNo = pbASellerRefNo;
	}
	public String getPbATfsRefNo() {
		return pbATfsRefNo;
	}
	public void setPbATfsRefNo(String pbATfsRefNo) {
		this.pbATfsRefNo = pbATfsRefNo;
	}
	public BigDecimal getPbAMaxTrxAmount() {
		return pbAMaxTrxAmount;
	}
	public void setPbAMaxTrxAmount(BigDecimal pbAMaxTrxAmount) {
		this.pbAMaxTrxAmount = pbAMaxTrxAmount;
	}
	public BigDecimal getPbATrxBalAmount() {
		return pbATrxBalAmount;
	}
	public void setPbATrxBalAmount(BigDecimal pbATrxBalAmount) {
		this.pbATrxBalAmount = pbATrxBalAmount;
	}
	public int getPbAStatus() {
		return pbAStatus;
	}
	public void setPbAStatus(int pbAStatus) {
		this.pbAStatus = pbAStatus;
	}
	public BigDecimal getPbABalAmountCv() {
		return pbABalAmountCv;
	}
	public void setPbABalAmountCv(BigDecimal pbABalAmountCv) {
		this.pbABalAmountCv = pbABalAmountCv;
	}
	public Date getPbAApprValDate() {
		return pbAApprValDate;
	}
	public void setPbAApprValDate(Date pbAApprValDate) {
		this.pbAApprValDate = pbAApprValDate;
	}
	public Long getDistSysSeq() {
		return distSysSeq;
	}
	public void setDistSysSeq(Long distSysSeq) {
		this.distSysSeq = distSysSeq;
	}
	public String getDistSiteCode() {
		return distSiteCode;
	}
	public void setDistSiteCode(String distSiteCode) {
		this.distSiteCode = distSiteCode;
	}
	public BigDecimal getDistCcyRate() {
		return distCcyRate;
	}
	public void setDistCcyRate(BigDecimal distCcyRate) {
		this.distCcyRate = distCcyRate;
	}
	public String getDistCtryName() {
		return distCtryName;
	}
	public void setDistCtryName(String distCtryName) {
		this.distCtryName = distCtryName;
	}
	public String getDistRefNo() {
		return distRefNo;
	}
	public void setDistRefNo(String distRefNo) {
		this.distRefNo = distRefNo;
	}
	public BigDecimal getDistBalAmount() {
		return distBalAmount;
	}
	public void setDistBalAmount(BigDecimal distBalAmount) {
		this.distBalAmount = distBalAmount;
	}
	public BigDecimal getDistGrossTotalMarginAmount() {
		return distGrossTotalMarginAmount;
	}
	public void setDistGrossTotalMarginAmount(BigDecimal distGrossTotalMarginAmount) {
		this.distGrossTotalMarginAmount = distGrossTotalMarginAmount;
	}
	public Date getDistMatDate() {
		return distMatDate;
	}
	public void setDistMatDate(Date distMatDate) {
		this.distMatDate = distMatDate;
	}
	public BigDecimal getDistNetTotalMarginAmount() {
		return distNetTotalMarginAmount;
	}
	public void setDistNetTotalMarginAmount(BigDecimal distNetTotalMarginAmount) {
		this.distNetTotalMarginAmount = distNetTotalMarginAmount;
	}
	public BigDecimal getDistTrxBalAmount() {
		return distTrxBalAmount;
	}
	public void setDistTrxBalAmount(BigDecimal distTrxBalAmount) {
		this.distTrxBalAmount = distTrxBalAmount;
	}
	public int getDistStatus() {
		return distStatus;
	}
	public void setDistStatus(int distStatus) {
		this.distStatus = distStatus;
	}
	public BigDecimal getDistBalAmountCv() {
		return distBalAmountCv;
	}
	public void setDistBalAmountCv(BigDecimal distBalAmountCv) {
		this.distBalAmountCv = distBalAmountCv;
	}
	public Long getDistAmendSysSeq() {
		return distAmendSysSeq;
	}
	public void setDistAmendSysSeq(Long distAmendSysSeq) {
		this.distAmendSysSeq = distAmendSysSeq;
	}
	public String getDistAmendSiteCode() {
		return distAmendSiteCode;
	}
	public void setDistAmendSiteCode(String distAmendSiteCode) {
		this.distAmendSiteCode = distAmendSiteCode;
	}
	public BigDecimal getDistAmendCcyRate() {
		return distAmendCcyRate;
	}
	public void setDistAmendCcyRate(BigDecimal distAmendCcyRate) {
		this.distAmendCcyRate = distAmendCcyRate;
	}
	public String getDistAmendCtryName() {
		return distAmendCtryName;
	}
	public void setDistAmendCtryName(String distAmendCtryName) {
		this.distAmendCtryName = distAmendCtryName;
	}
	public String getDistAmendRefNo() {
		return distAmendRefNo;
	}
	public void setDistAmendRefNo(String distAmendRefNo) {
		this.distAmendRefNo = distAmendRefNo;
	}
	public BigDecimal getDistAmendBalAmount() {
		return distAmendBalAmount;
	}
	public void setDistAmendBalAmount(BigDecimal distAmendBalAmount) {
		this.distAmendBalAmount = distAmendBalAmount;
	}
	public BigDecimal getDistAmendGrossTotalMarginAmount() {
		return distAmendGrossTotalMarginAmount;
	}
	public void setDistAmendGrossTotalMarginAmount(BigDecimal distAmendGrossTotalMarginAmount) {
		this.distAmendGrossTotalMarginAmount = distAmendGrossTotalMarginAmount;
	}
	public Date getDistAmendMatDate() {
		return distAmendMatDate;
	}
	public void setDistAmendMatDate(Date distAmendMatDate) {
		this.distAmendMatDate = distAmendMatDate;
	}
	public BigDecimal getDistAmendNetTotalMarginAmount() {
		return distAmendNetTotalMarginAmount;
	}
	public void setDistAmendNetTotalMarginAmount(BigDecimal distAmendNetTotalMarginAmount) {
		this.distAmendNetTotalMarginAmount = distAmendNetTotalMarginAmount;
	}
	public BigDecimal getDistAmendTrxBalAmount() {
		return distAmendTrxBalAmount;
	}
	public void setDistAmendTrxBalAmount(BigDecimal distAmendTrxBalAmount) {
		this.distAmendTrxBalAmount = distAmendTrxBalAmount;
	}
	public int getDistAmendStatus() {
		return distAmendStatus;
	}
	public void setDistAmendStatus(int distAmendStatus) {
		this.distAmendStatus = distAmendStatus;
	}
	public BigDecimal getDistAmendBalAmountCv() {
		return distAmendBalAmountCv;
	}
	public void setDistAmendBalAmountCv(BigDecimal distAmendBalAmountCv) {
		this.distAmendBalAmountCv = distAmendBalAmountCv;
	}
	public Long getMsSysSeq() {
		return msSysSeq;
	}
	public void setMsSysSeq(Long msSysSeq) {
		this.msSysSeq = msSysSeq;
	}
	public Long getMsTrxSysSeq() {
		return msTrxSysSeq;
	}
	public void setMsTrxSysSeq(Long msTrxSysSeq) {
		this.msTrxSysSeq = msTrxSysSeq;
	}
	public Long getMsPartBoughtSysSeq() {
		return msPartBoughtSysSeq;
	}
	public void setMsPartBoughtSysSeq(Long msPartBoughtSysSeq) {
		this.msPartBoughtSysSeq = msPartBoughtSysSeq;
	}
	public String getMaturityRefNo() {
		return maturityRefNo;
	}
	public void setMaturityRefNo(String maturityRefNo) {
		this.maturityRefNo = maturityRefNo;
	}
	public Date getExpPaymentDate() {
		return expPaymentDate;
	}
	public void setExpPaymentDate(Date expPaymentDate) {
		this.expPaymentDate = expPaymentDate;
	}
	public String getMsContrRefNo() {
		return msContrRefNo;
	}
	public void setMsContrRefNo(String msContrRefNo) {
		this.msContrRefNo = msContrRefNo;
	}
	public String getMsCbname() {
		return msCbname;
	}
	public void setMsCbname(String msCbname) {
		this.msCbname = msCbname;
	}
	
	
	
	
	
	
	
	
	
}
