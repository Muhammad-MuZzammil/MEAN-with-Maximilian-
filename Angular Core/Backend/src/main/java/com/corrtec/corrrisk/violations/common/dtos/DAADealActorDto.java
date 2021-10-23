package com.corrtec.corrrisk.violations.common.dtos;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

public class DAADealActorDto {

	private long actorTypeSysSeq;
	private long actorSysSeq;
	private Long actorLimitStatus;
	private Date actorLimitExpiry;
	private String actorLimitRestrictions;
	private Byte actorLimitIsRestricted;
	private Byte actorLimitIsUOL;
	private Long actorLimitCUSysSeq;
	private BigDecimal actorLimitThresholdPercent;

	private Set<DAADealActorDetailDto> daaDealActorDetails;

	public DAADealActorDto() {
		super();
	}

	public long getActorTypeSysSeq() {
		return actorTypeSysSeq;
	}

	public void setActorTypeSysSeq(long actorTypeSysSeq) {
		this.actorTypeSysSeq = actorTypeSysSeq;
	}

	public long getActorSysSeq() {
		return actorSysSeq;
	}

	public void setActorSysSeq(long actorSysSeq) {
		this.actorSysSeq = actorSysSeq;
	}

	public Set<DAADealActorDetailDto> getDaaDealActorDetails() {
		return daaDealActorDetails;
	}

	public void setDaaDealActorDetails(Set<DAADealActorDetailDto> daaDealActorDetails) {
		this.daaDealActorDetails = daaDealActorDetails;
	}

	public Long getActorLimitStatus() {
		return actorLimitStatus;
	}

	public void setActorLimitStatus(Long actorStatus) {
		this.actorLimitStatus = actorStatus;
	}

	public Date getActorLimitExpiry() {
		return actorLimitExpiry;
	}

	public void setActorLimitExpiry(Date actorLimitExpiry) {
		this.actorLimitExpiry = actorLimitExpiry;
	}

	public String getActorLimitRestrictions() {
		return actorLimitRestrictions;
	}

	public void setActorLimitRestrictions(String actorLimitRestrictions) {
		this.actorLimitRestrictions = actorLimitRestrictions;
	}

	public Byte getActorLimitIsRestricted() {
		return actorLimitIsRestricted;
	}

	public void setActorLimitIsRestricted(Byte actorLimitIsRestricted) {
		this.actorLimitIsRestricted = actorLimitIsRestricted;
	}

	public Byte getActorLimitIsUOL() {
		return actorLimitIsUOL;
	}

	public void setActorLimitIsUOL(Byte actorLimitIsUOL) {
		this.actorLimitIsUOL = actorLimitIsUOL;
	}

	public Long getActorLimitCUSysSeq() {
		return actorLimitCUSysSeq;
	}

	public void setActorLimitCUSysSeq(Long actorLimitCUSysSeq) {
		this.actorLimitCUSysSeq = actorLimitCUSysSeq;
	}

	public BigDecimal getActorLimitThresholdPercent() {
		return actorLimitThresholdPercent;
	}

	public void setActorLimitThresholdPercent(BigDecimal actorLimitThresholdPercent) {
		this.actorLimitThresholdPercent = actorLimitThresholdPercent;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((actorLimitCUSysSeq == null) ? 0 : actorLimitCUSysSeq.hashCode());
		result = prime * result + ((actorLimitExpiry == null) ? 0 : actorLimitExpiry.hashCode());
		result = prime * result + ((actorLimitIsRestricted == null) ? 0 : actorLimitIsRestricted.hashCode());
		result = prime * result + ((actorLimitIsUOL == null) ? 0 : actorLimitIsUOL.hashCode());
		result = prime * result + ((actorLimitRestrictions == null) ? 0 : actorLimitRestrictions.hashCode());
		result = prime * result + ((actorLimitStatus == null) ? 0 : actorLimitStatus.hashCode());
		result = prime * result + ((actorLimitThresholdPercent == null) ? 0 : actorLimitThresholdPercent.hashCode());
		result = prime * result + (int) (actorSysSeq ^ (actorSysSeq >>> 32));
		result = prime * result + (int) (actorTypeSysSeq ^ (actorTypeSysSeq >>> 32));
		result = prime * result + ((daaDealActorDetails == null) ? 0 : daaDealActorDetails.hashCode());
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
		DAADealActorDto other = (DAADealActorDto) obj;
		if (actorLimitCUSysSeq == null) {
			if (other.actorLimitCUSysSeq != null)
				return false;
		} else if (!actorLimitCUSysSeq.equals(other.actorLimitCUSysSeq))
			return false;
		if (actorLimitExpiry == null) {
			if (other.actorLimitExpiry != null)
				return false;
		} else if (!actorLimitExpiry.equals(other.actorLimitExpiry))
			return false;
		if (actorLimitIsRestricted == null) {
			if (other.actorLimitIsRestricted != null)
				return false;
		} else if (!actorLimitIsRestricted.equals(other.actorLimitIsRestricted))
			return false;
		if (actorLimitIsUOL == null) {
			if (other.actorLimitIsUOL != null)
				return false;
		} else if (!actorLimitIsUOL.equals(other.actorLimitIsUOL))
			return false;
		if (actorLimitRestrictions == null) {
			if (other.actorLimitRestrictions != null)
				return false;
		} else if (!actorLimitRestrictions.equals(other.actorLimitRestrictions))
			return false;
		if (actorLimitStatus == null) {
			if (other.actorLimitStatus != null)
				return false;
		} else if (!actorLimitStatus.equals(other.actorLimitStatus))
			return false;
		if (actorLimitThresholdPercent == null) {
			if (other.actorLimitThresholdPercent != null)
				return false;
		} else if (!actorLimitThresholdPercent.equals(other.actorLimitThresholdPercent))
			return false;
		if (actorSysSeq != other.actorSysSeq)
			return false;
		if (actorTypeSysSeq != other.actorTypeSysSeq)
			return false;
		if (daaDealActorDetails == null) {
			if (other.daaDealActorDetails != null)
				return false;
		} else if (!daaDealActorDetails.equals(other.daaDealActorDetails))
			return false;
		return true;
	}

}
