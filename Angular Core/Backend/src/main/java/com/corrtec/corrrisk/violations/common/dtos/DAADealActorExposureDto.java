package com.corrtec.corrrisk.violations.common.dtos;

import java.math.BigDecimal;

public class DAADealActorExposureDto {

	private long limitDetailSysSeq;
	private BigDecimal grossExpAmtCV;
	private BigDecimal netExpAmtCV;
	private Byte isGross;
	private Long availabilityCalcFormula;
	private Long limitTypeSysSeq;
	private Long actorTypeSysSeq;

	public DAADealActorExposureDto() {
		super();
	}

	public DAADealActorExposureDto(long limitDetailSysSeq, BigDecimal grossExpAmtCV, BigDecimal netExpAmtCV,
			Byte IsGross, Long availabilityCalcFormula, Long limitTypeSysSeq, Long actorTypeSysSeq) {
		super();
		this.limitDetailSysSeq = limitDetailSysSeq;
		this.grossExpAmtCV = grossExpAmtCV;
		this.netExpAmtCV = netExpAmtCV;
		this.isGross = IsGross;
		this.availabilityCalcFormula = availabilityCalcFormula;
		this.limitTypeSysSeq = limitTypeSysSeq;
		this.actorTypeSysSeq=actorTypeSysSeq;
		
	}

	public Long getLimitTypeSysSeq() {
		return limitTypeSysSeq;
	}

	public Long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(Long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}


	public void setLimitTypeSysSeq(Long limitTypeSysSeq) {
		this.limitTypeSysSeq = limitTypeSysSeq;
	}

	public Long getAvailabilityCalcFormula() {
		return availabilityCalcFormula;
	}

	public void setAvailabilityCalcFormula(Long availabilityCalcFormula) {
		this.availabilityCalcFormula = availabilityCalcFormula;
	}

	public Byte getIsGross() {
		return this.isGross;
	}

	public void setIsGross(Byte isGross) {
		this.isGross = isGross;
	}

	public long getLimitDetailSysSeq() {
		return limitDetailSysSeq;
	}

	public void setLimitDetailSysSeq(long limitDetailSysSeq) {
		this.limitDetailSysSeq = limitDetailSysSeq;
	}

	public BigDecimal getGrossExpAmtCV() {
		return grossExpAmtCV;
	}

	public void setGrossExpAmtCV(BigDecimal grossExpAmtCV) {
		this.grossExpAmtCV = grossExpAmtCV;
	}

	public BigDecimal getNetExpAmtCV() {
		return netExpAmtCV;
	}

	public void setNetExpAmtCV(BigDecimal netExpAmtCV) {
		this.netExpAmtCV = netExpAmtCV;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((actorTypeSysSeq == null) ? 0 : actorTypeSysSeq.hashCode());
		result = prime * result + ((availabilityCalcFormula == null) ? 0 : availabilityCalcFormula.hashCode());
		result = prime * result + ((grossExpAmtCV == null) ? 0 : grossExpAmtCV.hashCode());
		result = prime * result + ((isGross == null) ? 0 : isGross.hashCode());
		result = prime * result + (int) (limitDetailSysSeq ^ (limitDetailSysSeq >>> 32));
		result = prime * result + ((limitTypeSysSeq == null) ? 0 : limitTypeSysSeq.hashCode());
		result = prime * result + ((netExpAmtCV == null) ? 0 : netExpAmtCV.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DAADealActorExposureDto other = (DAADealActorExposureDto) obj;
		if (actorTypeSysSeq == null) {
			if (other.actorTypeSysSeq != null)
				return false;
		} else if (!actorTypeSysSeq.equals(other.actorTypeSysSeq))
			return false;
		if (availabilityCalcFormula == null) {
			if (other.availabilityCalcFormula != null)
				return false;
		} else if (!availabilityCalcFormula.equals(other.availabilityCalcFormula))
			return false;
		if (grossExpAmtCV == null) {
			if (other.grossExpAmtCV != null)
				return false;
		} else if (!grossExpAmtCV.equals(other.grossExpAmtCV))
			return false;
		if (isGross == null) {
			if (other.isGross != null)
				return false;
		} else if (!isGross.equals(other.isGross))
			return false;
		if (limitDetailSysSeq != other.limitDetailSysSeq)
			return false;
		if (limitTypeSysSeq == null) {
			if (other.limitTypeSysSeq != null)
				return false;
		} else if (!limitTypeSysSeq.equals(other.limitTypeSysSeq))
			return false;
		if (netExpAmtCV == null) {
			if (other.netExpAmtCV != null)
				return false;
		} else if (!netExpAmtCV.equals(other.netExpAmtCV))
			return false;
		return true;
	}


}
