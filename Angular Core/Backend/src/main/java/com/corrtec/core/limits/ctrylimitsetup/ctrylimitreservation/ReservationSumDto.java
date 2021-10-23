package com.corrtec.core.limits.ctrylimitsetup.ctrylimitreservation;

import java.io.Serializable;
import java.math.BigDecimal;

@SuppressWarnings("serial")
public class ReservationSumDto implements Serializable{
	
	private Long ctryLimitDetailSysSeq;
	private BigDecimal reservationSum;
	public ReservationSumDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ReservationSumDto(Long ctryLimitDetailSysSeq, BigDecimal reservationSum) {
		super();
		this.ctryLimitDetailSysSeq = ctryLimitDetailSysSeq;
		this.reservationSum = reservationSum;
	}
	public Long getCtryLimitDetailSysSeq() {
		return ctryLimitDetailSysSeq;
	}
	public void setCtryLimitDetailSysSeq(Long ctryLimitDetailSysSeq) {
		this.ctryLimitDetailSysSeq = ctryLimitDetailSysSeq;
	}
	public BigDecimal getReservationSum() {
		return reservationSum;
	}
	public void setReservationSum(BigDecimal reservationSum) {
		this.reservationSum = reservationSum;
	}
	
	

}
