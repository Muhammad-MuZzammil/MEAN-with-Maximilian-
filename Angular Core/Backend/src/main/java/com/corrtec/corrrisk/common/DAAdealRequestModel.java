package com.corrtec.corrrisk.common;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;
import java.util.Map;

import com.corrtec.corrrisk.violations.common.dtos.LimitCheckWindowDto;
import com.corrtec.corrrisk.violations.common.dtos.OverrideInfoDto;

public class DAAdealRequestModel {

	// User SysSeq -> LE -> INFUTURE
	Map<String, String> stringData;
	Map<String, Long> longData;
	Map<String, Integer> intData;
	Map<String, BigDecimal> bigDecimalData;
	OverrideInfoDto overrideInfoDto;
	LimitCheckWindowDto limitCheckWindowDto;
	Date reserveTimeStamp ;


	boolean resrvSelected;
	boolean isEror;
	// List<ResrvSelectedDto> resrvSelectedDtos;
	List<AppResrvDto> appResrvDtos;

	public Map<String, String> getStringData() {
		return stringData;
	}

	public void setStringData(Map<String, String> stringData) {
		this.stringData = stringData;
	}

	public Map<String, Long> getLongData() {
		return longData;
	}

	public void setLongData(Map<String, Long> longData) {
		this.longData = longData;
	}

	public Map<String, Integer> getIntData() {
		return intData;
	}

	public void setIntData(Map<String, Integer> intData) {
		this.intData = intData;
	}

	public OverrideInfoDto getOverrideInfoDto() {
		return overrideInfoDto;
	}

	public void setOverrideInfoDto(OverrideInfoDto overrideInfoDto) {
		this.overrideInfoDto = overrideInfoDto;
	}

	public LimitCheckWindowDto getLimitCheckWindowDto() {
		return limitCheckWindowDto;
	}

	public void setLimitCheckWindowDto(LimitCheckWindowDto limitCheckWindowDto) {
		this.limitCheckWindowDto = limitCheckWindowDto;
	}

	public Map<String, BigDecimal> getBigDecimalData() {
		return bigDecimalData;
	}

	public void setBigDecimalData(Map<String, BigDecimal> bigDecimalData) {
		this.bigDecimalData = bigDecimalData;
	}

//	public List<ResrvSelectedDto> getResrvSelectedDtos() {
//		return resrvSelectedDtos;
//	}
//
//	public void setResrvSelectedDtos(List<ResrvSelectedDto> resrvSelectedDtos) {
//		this.resrvSelectedDtos = resrvSelectedDtos;
//	}

	public List<AppResrvDto> getAppResrvDtos() {
		return appResrvDtos;
	}

	public void setAppResrvDtos(List<AppResrvDto> appResrvDtos) {
		this.appResrvDtos = appResrvDtos;
	}

	public boolean getResrvSelected() {
		return resrvSelected;
	}

	public void setResrvSelected(boolean resrvSelected) {
		this.resrvSelected = resrvSelected;
	}

	public boolean isEror() {
		return isEror;
	}

	public void setEror(boolean isEror) {
		this.isEror = isEror;
	}
	public Date getReserveTimeStamp() {
		return reserveTimeStamp;
	}

	public void setReserveTimeStamp(Date reserveTimeStamp) {
		this.reserveTimeStamp = reserveTimeStamp;
	}
	
	

}
