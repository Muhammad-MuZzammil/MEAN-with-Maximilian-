package com.corrtec.core.limits.cblimitreservation;

import java.io.Serializable;
import java.math.BigDecimal;

@SuppressWarnings("serial")
public class ReservationSumDto implements Serializable{
	
	private Long cbLimitDetailSysSeq;
	private BigDecimal reservationSum;
	public ReservationSumDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ReservationSumDto(Long cbLimitDetailSysSeq, BigDecimal reservationSum) {
		super();
		this.cbLimitDetailSysSeq = cbLimitDetailSysSeq;
		this.reservationSum = reservationSum;
	}
	public Long getCbLimitDetailSysSeq() {
		return cbLimitDetailSysSeq;
	}
	public void setCbLimitDetailSysSeq(Long cbLimitDetailSysSeq) {
		this.cbLimitDetailSysSeq = cbLimitDetailSysSeq;
	}
	public BigDecimal getReservationSum() {
		return reservationSum;
	}
	public void setReservationSum(BigDecimal reservationSum) {
		this.reservationSum = reservationSum;
	}
	
	

}
