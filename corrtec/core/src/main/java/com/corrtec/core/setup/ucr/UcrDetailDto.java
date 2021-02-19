package com.corrtec.core.setup.ucr;

import java.util.List;

import com.corrtec.core.setup.country.CountryCUGridDto;
import com.corrtec.core.setup.ucrappfor.UCRappForModel;

public class UcrDetailDto {
	private long sysSeq;
	private String ucrCode;
	private String ucrDescr;
	private int ucrRate;
	private String ucrSpRating;
	private String ucrMoodyRating;
	private int status;
	private String statusDescr;
	private int versionNo;
	private List<UCRappForDto> ucrAppForModelList;

	
	
	public UcrDetailDto() {
	
	}
	
	public long getSysSeq() {
		return sysSeq;
	}
	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}
	public String getUcrCode() {
		return ucrCode;
	}
	public void setUcrCode(String ucrCode) {
		this.ucrCode = ucrCode;
	}
	public String getUcrDescr() {
		return ucrDescr;
	}
	public void setUcrDescr(String ucrDescr) {
		this.ucrDescr = ucrDescr;
	}
	public int getUcrRate() {
		return ucrRate;
	}
	public void setUcrRate(int ucrRate) {
		this.ucrRate = ucrRate;
	}
	public String getUcrSpRating() {
		return ucrSpRating;
	}
	public void setUcrSpRating(String ucrSpRating) {
		this.ucrSpRating = ucrSpRating;
	}
	public String getUcrMoodyRating() {
		return ucrMoodyRating;
	}
	public void setUcrMoodyRating(String ucrMoodyRating) {
		this.ucrMoodyRating = ucrMoodyRating;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getStatusDescr() {
		return statusDescr;
	}
	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}
	public int getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}
	
	public List<UCRappForDto> getUcrAppForModelList() {
		return ucrAppForModelList;
	}
	public void setUcrAppForModelList(List<UCRappForDto> ucrAppForModelList) {
		this.ucrAppForModelList = ucrAppForModelList;
	}

	public UcrDetailDto(long sysSeq, String ucrCode, String ucrDescr, int ucrRate, String ucrSpRating,
			String ucrMoodyRating, int status, String statusDescr, int versionNo,
			List<UCRappForDto> ucrAppForModelList) {
		super();
		this.sysSeq = sysSeq;
		this.ucrCode = ucrCode;
		this.ucrDescr = ucrDescr;
		this.ucrRate = ucrRate;
		this.ucrSpRating = ucrSpRating;
		this.ucrMoodyRating = ucrMoodyRating;
		this.status = status;
		this.statusDescr = statusDescr;
		this.versionNo = versionNo;
		this.ucrAppForModelList = ucrAppForModelList;
	}	
	
	
	
}
