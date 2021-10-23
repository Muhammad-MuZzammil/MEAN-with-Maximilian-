package com.corrtec.corrrisk.daa.common;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

import com.corrtec.core.configuration.ruleEngine.contingentcondition.ContingentConditionSetModel;
import com.corrtec.corrrisk.common.DealEntityValueBasedOnActor;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.enums.EnumSysField;

/**
 * @author Syed Ghulam Dastagir
 */

public class DAADealInfoDto {

	private long dealType;
	private long dealSysSeq;
	private Long parentSysSeq;
	private Long guarSysSeq;
	private boolean isGuarantor;
	private int incidentalDealIndicator;
	private long legalEntitySysSeq;
	private long cuSysSeq;
	private long dealTenor;
	private BigDecimal dealBalanceAmt;
	private BigDecimal dealBalanceAmtCV;
	private BigDecimal guarantorEffectiveAmt;
	private BigDecimal guarantorEffectiveAmtCV;
	private BigDecimal maxDealAmt;
	private BigDecimal maxDealAmtCV;
	private BigDecimal cumGuarantorAmt;
	private BigDecimal cumGuarantorAmtCV;
	private BigDecimal cumCollateralAmt;
	private BigDecimal cumCollateralAmtCV;
	private BigDecimal postedPaymentAmt;
	private BigDecimal postedPaymentAmtCV;
	private BigDecimal bidDetchAmount;
	private BigDecimal bidDetchAmountCv;
	

	private Long agrLimitSysSeq;
	private Long uwSysSeq;
	private boolean isUnderwriter;
	private List<ContingentConditionSetModel> uwConditionSets;
	private boolean isContingentDist;

	public boolean isContingentDist() {
		return isContingentDist;
	}

	public void setContingentDist(boolean isContingentDist) {
		this.isContingentDist = isContingentDist;
	}

	private EnumMap<EnumSysField, Long> dealMap;

	private Map<Long, Long> actors;
	private Stack<Long> caps;
	private Map<Long, DealEntityValueBasedOnActor> dealLimitEntities;

	public DAADealInfoDto() {

		this.actors = new HashMap<>();
		this.dealLimitEntities = new HashMap<>();
		this.dealMap = new EnumMap<>(EnumSysField.class);

	}

	public Stack<Long> getCaps() {
		return caps;
	}

	public void setCaps(Stack<Long> caps) {
		this.caps = caps;
	}

	public boolean isUnderwriter() {
		return isUnderwriter;
	}

	public List<ContingentConditionSetModel> getUwConditionSets() {
		return uwConditionSets;
	}

	public void setUwConditionSets(List<ContingentConditionSetModel> uwConditionSets) {
		this.uwConditionSets = uwConditionSets;
	}

	public void setUnderwriter(boolean isUnderwriter) {
		this.isUnderwriter = isUnderwriter;
	}

	public long getCuSysSeq() {
		return cuSysSeq;
	}

	public void setCuSysSeq(long cuSysSeq) {
		this.cuSysSeq = cuSysSeq;
	}

	public void setGuarantor(boolean isGuarantor) {
		this.isGuarantor = isGuarantor;
	}

	public BigDecimal getGuarantorEffectiveAmt() {
		return guarantorEffectiveAmt;
	}

	public void setGuarantorEffectiveAmt(BigDecimal guarantorEffectiveAmt) {
		this.guarantorEffectiveAmt = guarantorEffectiveAmt;
	}

	public BigDecimal getGuarantorEffectiveAmtCV() {
		return guarantorEffectiveAmtCV;
	}

	public void setGuarantorEffectiveAmtCV(BigDecimal guarantorEffectiveAmtCV) {
		this.guarantorEffectiveAmtCV = guarantorEffectiveAmtCV;
	}

	public BigDecimal getDealBalanceAmt() {
		return dealBalanceAmt;
	}

	public void setDealBalanceAmt(BigDecimal dealBalanceAmt) {
		this.dealBalanceAmt = dealBalanceAmt;
	}

	public BigDecimal getDealBalanceAmtCV() {
		return dealBalanceAmtCV;
	}

	public void setDealBalanceAmtCV(BigDecimal dealBalanceAmtCV) {
		this.dealBalanceAmtCV = dealBalanceAmtCV;
	}

	public long getDealType() {
		return dealType;
	}

	public void setDealType(long dealType) {
		this.dealType = dealType;
	}

	public long getDealSysSeq() {
		return dealSysSeq;
	}

	public void setDealSysSeq(long dealSysSeq) {
		this.dealSysSeq = dealSysSeq;
	}

	public boolean getIsGuarantor() {
		return isGuarantor;
	}

	public void setIsGuarantor(boolean isGuarantor) {
		this.isGuarantor = isGuarantor;
	}

	public Long getGuarSysSeq() {
		return guarSysSeq;
	}

	public void setGuarSysSeq(Long guarSysSeq) {
		this.guarSysSeq = guarSysSeq;
	}

	public int getIncidentalDealIndicator() {
		return incidentalDealIndicator;
	}

	public void setIncidentalDealIndicator(int incidentalDealIndicator) {
		this.incidentalDealIndicator = incidentalDealIndicator;
	}

	public Map<Long, Long> getActors() {
		return actors;
	}

	public void setActors(Map<Long, Long> actors) {
		this.actors = actors;
	}

	public long getLegalEntitySysSeq() {
		return legalEntitySysSeq;
	}

	public void setLegalEntitySysSeq(long legalEntitySysSeq) {
		this.legalEntitySysSeq = legalEntitySysSeq;
	}

	public long getDealTenor() {
		return dealTenor;
	}

	public void setDealTenor(long dealTenor) {
		this.dealTenor = dealTenor;
	}

	public Map<Long, DealEntityValueBasedOnActor> getDealLimitEntities() {
		return dealLimitEntities;
	}

	public void setDealLimitEntities(Map<Long, DealEntityValueBasedOnActor> dealLimitEntities) {
		this.dealLimitEntities = dealLimitEntities;
	}

	public EnumMap<EnumSysField, Long> getDealMap() {
		return dealMap;
	}

	public void setDealMap(EnumMap<EnumSysField, Long> dealMap) {
		this.dealMap = dealMap;
	}

	public BigDecimal getMaxDealAmt() {
		return maxDealAmt;
	}

	public void setMaxDealAmt(BigDecimal maxDealAmt) {
		this.maxDealAmt = maxDealAmt;
	}

	public BigDecimal getMaxDealAmtCV() {
		return maxDealAmtCV;
	}

	public void setMaxDealAmtCV(BigDecimal maxDealAmtCV) {
		this.maxDealAmtCV = maxDealAmtCV;
	}

	public BigDecimal getCumGuarantorAmt() {
		return cumGuarantorAmt;
	}

	public void setCumGuarantorAmt(BigDecimal cumGuarantorAmt) {
		this.cumGuarantorAmt = cumGuarantorAmt;
	}

	public BigDecimal getCumGuarantorAmtCV() {
		return cumGuarantorAmtCV;
	}

	public void setCumGuarantorAmtCV(BigDecimal cumGuarantorAmtCV) {
		this.cumGuarantorAmtCV = cumGuarantorAmtCV;
	}

	public BigDecimal getCumCollateralAmt() {
		return cumCollateralAmt;
	}

	public void setCumCollateralAmt(BigDecimal cumCollateralAmt) {
		this.cumCollateralAmt = cumCollateralAmt;
	}

	public BigDecimal getCumCollateralAmtCV() {
		return cumCollateralAmtCV;
	}

	public void setCumCollateralAmtCV(BigDecimal cumCollateralAmtCV) {
		this.cumCollateralAmtCV = cumCollateralAmtCV;
	}

	public Long getAgrLimitSysSeq() {
		return agrLimitSysSeq;
	}

	public void setAgrLimitSysSeq(Long agrLimitSysSeq) {
		this.agrLimitSysSeq = agrLimitSysSeq;
	}

	public Long getUwSysSeq() {
		return uwSysSeq;
	}

	public void setUwSysSeq(Long uwSysSeq) {
		this.uwSysSeq = uwSysSeq;
	}

	public BigDecimal getPostedPaymentAmt() {
		return postedPaymentAmt;
	}

	public void setPostedPaymentAmt(BigDecimal postedPaymentAmt) {
		this.postedPaymentAmt = postedPaymentAmt;
	}

	public BigDecimal getPostedPaymentAmtCV() {
		return postedPaymentAmtCV;
	}

	public void setPostedPaymentAmtCV(BigDecimal postedPaymentAmtCV) {
		this.postedPaymentAmtCV = postedPaymentAmtCV;
	}
	
	

	public BigDecimal getBidDetchAmount() {
		return bidDetchAmount;
	}

	public void setBidDetchAmount(BigDecimal bidDetchAmount) {
		this.bidDetchAmount = bidDetchAmount;
	}

	public BigDecimal getBidDetchAmountCv() {
		return bidDetchAmountCv;
	}

	public void setBidDetchAmountCv(BigDecimal bidDetchAmountCv) {
		this.bidDetchAmountCv = bidDetchAmountCv;
	}
	
	

	public Long getParentSysSeq() {
		return parentSysSeq;
	}

	public void setParentSysSeq(Long parentSysSeq) {
		this.parentSysSeq = parentSysSeq;
	}

	public DAADealInfoDto(String dealType, long dealSysSeq, long legalEntitySysSeq, BigDecimal dealBalanceAmt,
			BigDecimal dealBalanceAmtCV, BigDecimal maxDealAmt, BigDecimal maxDealAmtCV, BigDecimal cumGuarantorAmt,
			BigDecimal cumGuarantorAmtCV, BigDecimal cumCollateralAmt, BigDecimal cumCollateralAmtCV,
			BigDecimal postedPaymentAmt, BigDecimal postedPaymentAmtCV,BigDecimal bidDetchAmount, BigDecimal bidDetchAmountCv) {
		super();
		this.dealSysSeq = dealSysSeq;
		this.legalEntitySysSeq = legalEntitySysSeq;
		this.dealBalanceAmt = dealBalanceAmt;
		this.dealBalanceAmtCV = dealBalanceAmtCV;
		this.maxDealAmt = maxDealAmt;
		this.maxDealAmtCV = maxDealAmtCV;
		this.cumGuarantorAmt = cumGuarantorAmt;
		this.cumGuarantorAmtCV = cumGuarantorAmtCV;
		this.cumCollateralAmt = cumCollateralAmt;
		this.cumCollateralAmtCV = cumCollateralAmtCV;
		this.postedPaymentAmt = postedPaymentAmt;
		this.postedPaymentAmtCV = postedPaymentAmtCV;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;
		

		switch (dealType) {
		case "T":
			this.dealType = EnumDealType.T.getDealTypeSysSeq();
			break;
		}
	}
	
	
	public DAADealInfoDto(String dealType, long dealSysSeq,Long parentSysSeq, long legalEntitySysSeq, BigDecimal dealBalanceAmt,
			BigDecimal dealBalanceAmtCV, BigDecimal maxDealAmt, BigDecimal maxDealAmtCV, BigDecimal cumGuarantorAmt,
			BigDecimal cumGuarantorAmtCV, BigDecimal cumCollateralAmt, BigDecimal cumCollateralAmtCV,
			BigDecimal postedPaymentAmt, BigDecimal postedPaymentAmtCV,BigDecimal bidDetchAmount, BigDecimal bidDetchAmountCv) {
		super();
		this.dealSysSeq = dealSysSeq;
		this.parentSysSeq = parentSysSeq;
		this.legalEntitySysSeq = legalEntitySysSeq;
		this.dealBalanceAmt = dealBalanceAmt;
		this.dealBalanceAmtCV = dealBalanceAmtCV;
		this.maxDealAmt = maxDealAmt;
		this.maxDealAmtCV = maxDealAmtCV;
		this.cumGuarantorAmt = cumGuarantorAmt;
		this.cumGuarantorAmtCV = cumGuarantorAmtCV;
		this.cumCollateralAmt = cumCollateralAmt;
		this.cumCollateralAmtCV = cumCollateralAmtCV;
		this.postedPaymentAmt = postedPaymentAmt;
		this.postedPaymentAmtCV = postedPaymentAmtCV;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;
		

		switch (dealType) {
		case "T":
			this.dealType = EnumDealType.T.getDealTypeSysSeq();
			break;
		case "TA":
			this.dealType = EnumDealType.TA.getDealTypeSysSeq();
			break;
		}
	}
	
	
	
	

	public DAADealInfoDto(String dealType, long dealSysSeq, long legalEntitySysSeq, BigDecimal dealBalanceAmt,
			BigDecimal dealBalanceAmtCV, BigDecimal maxDealAmt, BigDecimal maxDealAmtCV,
			BigDecimal postedPaymentAmt, BigDecimal postedPaymentAmtCV
			,BigDecimal bidDetchAmount, BigDecimal bidDetchAmountCv
			) {
		super();
		this.dealSysSeq = dealSysSeq;
		this.legalEntitySysSeq = legalEntitySysSeq;
		this.dealBalanceAmt = dealBalanceAmt;
		this.dealBalanceAmtCV = dealBalanceAmtCV;
		this.maxDealAmt = maxDealAmt;
		this.maxDealAmtCV = maxDealAmtCV;
  	    this.cumGuarantorAmt = BigDecimal.ZERO;
		this.cumGuarantorAmtCV = BigDecimal.ZERO;
		this.cumCollateralAmt = BigDecimal.ZERO;
		this.cumCollateralAmtCV = BigDecimal.ZERO;
		this.postedPaymentAmt = postedPaymentAmt;
		this.postedPaymentAmtCV = postedPaymentAmtCV;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;

		switch (dealType) {
		case "PB":
			this.dealType = EnumDealType.PB.getDealTypeSysSeq();
			break;
		}
	}
	
	
	public DAADealInfoDto(String dealType, long dealSysSeq,Long parentSysSeq, long legalEntitySysSeq, BigDecimal dealBalanceAmt,
			BigDecimal dealBalanceAmtCV, BigDecimal maxDealAmt, BigDecimal maxDealAmtCV,
			BigDecimal postedPaymentAmt, BigDecimal postedPaymentAmtCV
			,BigDecimal bidDetchAmount, BigDecimal bidDetchAmountCv
			) {
		super();
		this.dealSysSeq = dealSysSeq;
		this.parentSysSeq = parentSysSeq;
		this.legalEntitySysSeq = legalEntitySysSeq;
		this.dealBalanceAmt = dealBalanceAmt;
		this.dealBalanceAmtCV = dealBalanceAmtCV;
		this.maxDealAmt = maxDealAmt;
		this.maxDealAmtCV = maxDealAmtCV;
  	    this.cumGuarantorAmt = BigDecimal.ZERO;
		this.cumGuarantorAmtCV = BigDecimal.ZERO;
		this.cumCollateralAmt = BigDecimal.ZERO;
		this.cumCollateralAmtCV = BigDecimal.ZERO;
		this.postedPaymentAmt = postedPaymentAmt;
		this.postedPaymentAmtCV = postedPaymentAmtCV;
		this.bidDetchAmount = bidDetchAmount;
		this.bidDetchAmountCv = bidDetchAmountCv;

		switch (dealType) {
		case "PB":
			this.dealType = EnumDealType.PB.getDealTypeSysSeq();
			break;
		case "PBA":
			this.dealType = EnumDealType.PBA.getDealTypeSysSeq();
			break;
		}
	}
	

}
