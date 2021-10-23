package com.corrtec.corrrisk.partbought;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
public interface EffectCompareDto {
    
	String getBfContrRefNo();
	String getBfTfsRefNo();
	String getBfOthRefNo();
	Date getBfStDate();
	Date getBfExpDate();
	Long getBfDeffPyDays();
	Long getBfDocDays();
	Date getBfMatDate();
	String getBfGdsName();
	String getBfBeneName();
	String getBfSctrName();
	String getBfCtTypeName();
	String getBfApplName();
	String getBfIndName();
	String getBfAdvCbName();
	BigDecimal getBfAmount();
	BigDecimal getBfAmountCv();
	BigDecimal getBfMaxTrxAmount();
	BigDecimal getBfMaxTrxAmountCv();
	BigDecimal getBfTolAmount();
	BigDecimal getBfTolAmountCv();
	BigDecimal getBfPostvTlrnce();
	BigDecimal getBfNegtvTlrnce();
	BigDecimal getBfBalAmount();
	BigDecimal getBfBalAmountCv();
	BigDecimal getBfFeeAmt();
	BigDecimal getBfFeeAmtcv();
	BigDecimal getBfAnulizeFeeBpa();
	BigDecimal getBfAnulizeFee();
	BigDecimal getBfAnulizeFeeCntrval();
	BigDecimal getBfTotalNetMrgn();
	BigDecimal getBfTotalNetMrgnCntrval();
	BigDecimal getBfTotalGrosMrgn();
	BigDecimal getBfTotalGrosMrgnCntrval();
	String getBfShipFromCtryName();
	String getBfShipToCtryName();
	String getBfShipViaCtryName();
	String getBfShipFinlDestCtryName();
	BigDecimal getBfEffGuarAmount();
	BigDecimal getBfEffGuarAmountCv();
	
	String getAfContrRefNo();
	String getAfTfsRefNo();
	String getAfOthRefNo();
	Date getAfStDate();
	Date getAfExpDate();
	Long getAfDeffPyDays();
	Long getAfDocDays();
	Date getAfMatDate();
	String getAfGdsName();
	String getAfBeneName();
	String getAfSctrName();
	String getAfCtTypeName();
	String getAfApplName();
	String getAfIndName();
	String getAfAdvCbName();
	BigDecimal getAfAmount();
	BigDecimal getAfAmountCv();
	BigDecimal getAfMaxTrxAmount();
	BigDecimal getAfMaxTrxAmountCv();
	BigDecimal getAfTolAmount();
	BigDecimal getAfTolAmountCv();
	BigDecimal getAfPostvTlrnce();
	BigDecimal getAfNegtvTlrnce();
	BigDecimal getAfBalAmount();
	BigDecimal getAfBalAmountCv();
	BigDecimal getAfFeeAmt();
	BigDecimal getAfFeeAmtcv();
	BigDecimal getAfAnulizeFeeBpa();
	BigDecimal getAfAnulizeFee();
	BigDecimal getAfAnulizeFeeCntrval();
	BigDecimal getAfTotalNetMrgn();
	BigDecimal getAfTotalNetMrgnCntrval();
	BigDecimal getAfTotalGrosMrgn();
	BigDecimal getAfTotalGrosMrgnCntrval();
	String getAfShipFromCtryName();
	String getAfShipToCtryName();
	String getAfShipViaCtryName();
	String getAfShipFinlDestCtryName();
	BigDecimal getAfEffGuarAmount();
	BigDecimal getAfEffGuarAmountCv();
	
	
	String getBfSellerRefNo();
	String getBfSellerCp();
	String getBfSellerBranchName();
	Date getBfOrigPurchaseDate();
	Date getBfPurchaseDate();
	Date getBfPurchaseMaturityDate();
	Integer getBfPurchaseIsOpenEnded();
	BigDecimal getBfPercentBought();
	BigDecimal getBfPurchaseAmount();
	BigDecimal getBfPurchaseAmountCV();

	String getAfSellerRefNo();
	String getAfSellerCp();
	String getAfSellerBranchName();
	Date getAfOrigPurchaseDate();
	Date getAfPurchaseDate();
	Date getAfPurchaseMaturityDate();
	Integer getAfPurchaseIsOpenEnded();
	BigDecimal getAfPercentBought();
	BigDecimal getAfPurchaseAmount();
	BigDecimal getAfPurchaseAmountCV();
	
	String getBfCcyCode();
	String getAfCcyCode();

      
      
}
