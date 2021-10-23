package com.corrtec.corrrisk.violations.common.dtos;

public class DAADealActorDetailDto {

	private long limitDetailSysSeq;
	private long parentLimitDetailSysSeq;
	private LimitDetailDto limitDetailDto;
	private long limitTypeSysSeq;
	private byte isLimitChange;

	public DAADealActorDetailDto() {
		super();
	}

	
	
	public byte getIsLimitChange() {
		return isLimitChange;
	}



	public void setIsLimitChange(byte isLimitChange) {
		this.isLimitChange = isLimitChange;
	}



	public LimitDetailDto getLimitDetailDto() {
		return limitDetailDto;
	}

	public void setLimitDetailDto(LimitDetailDto limitDetailDto) {
		this.limitDetailDto = limitDetailDto;
	}

	public long getLimitDetailSysSeq() {
		return limitDetailSysSeq;
	}

	public void setLimitDetailSysSeq(long limitDetailSysSeq) {
		this.limitDetailSysSeq = limitDetailSysSeq;
	}

	public long getParentLimitDetailSysSeq() {
		return parentLimitDetailSysSeq;
	}

	public void setParentLimitDetailSysSeq(long parentLimitDetailSysSeq) {
		this.parentLimitDetailSysSeq = parentLimitDetailSysSeq;
	}

	public long getLimitTypeSysSeq() {
		return limitTypeSysSeq;
	}

	public void setLimitTypeSysSeq(long limitTypeSysSeq) {
		this.limitTypeSysSeq = limitTypeSysSeq;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((limitDetailDto == null) ? 0 : limitDetailDto.hashCode());
		result = prime * result + (int) (limitDetailSysSeq ^ (limitDetailSysSeq >>> 32));
		result = prime * result + (int) (limitTypeSysSeq ^ (limitTypeSysSeq >>> 32));
		result = prime * result + (int) (parentLimitDetailSysSeq ^ (parentLimitDetailSysSeq >>> 32));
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
		DAADealActorDetailDto other = (DAADealActorDetailDto) obj;
		if (limitDetailDto == null) {
			if (other.limitDetailDto != null)
				return false;
		} else if (!limitDetailDto.equals(other.limitDetailDto))
			return false;
		if (limitDetailSysSeq != other.limitDetailSysSeq)
			return false;
		if (limitTypeSysSeq != other.limitTypeSysSeq)
			return false;
		if (parentLimitDetailSysSeq != other.parentLimitDetailSysSeq)
			return false;
		return true;
	}

}
