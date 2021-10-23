package com.corrtec.core.setup.sector;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * This is the Dto for the Grid Screen of the business entity 'Sector'. 
 * <br> It contains data attributes which are required on the UI Grid screen.
 * @author Zeeshan Ali
 * @see com.corrtec.core.setup.sector.SectorModel
 */
public class SectorGridDto {

	private long sysSeq;

	@Pattern(regexp = "^[\\dA-Za-z_][A-Za-z\\d_]*$", message = "{sector.sectorCode.pattern}")
	@Size( max = 16, message = "{sector.sectorCode.size}")
	@NotBlank(message = "{sector.sectorCode.notBlank}")
	private String sectorCode;

	@Pattern(regexp = "^[\\dA-Za-z_][A-Za-z\\d_]*$", message = "{sector.sectorName.pattern}")
	@Size( max = 35, message = "{sector.sectorName.size}")
	@NotBlank(message = "{sector.sectorName.notBlank}")
	private String sectorName;

	private String statusDescr;

	public SectorGridDto() {

	}

	public SectorGridDto(long sysSeq, String sectorCode, String sectorName, String statusDescr) {
		super();
		this.sysSeq = sysSeq;
		this.sectorCode = sectorCode;
		this.sectorName = sectorName;
		this.statusDescr = statusDescr;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getStatusDescr() {
		return statusDescr;
	}

	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((sectorCode == null) ? 0 : sectorCode.hashCode());
		result = prime * result + ((sectorName == null) ? 0 : sectorName.hashCode());
		result = prime * result + ((statusDescr == null) ? 0 : statusDescr.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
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
		SectorGridDto other = (SectorGridDto) obj;
		if (sectorCode == null) {
			if (other.sectorCode != null)
				return false;
		} else if (!sectorCode.equals(other.sectorCode))
			return false;
		if (sectorName == null) {
			if (other.sectorName != null)
				return false;
		} else if (!sectorName.equals(other.sectorName))
			return false;
		if (statusDescr == null) {
			if (other.statusDescr != null)
				return false;
		} else if (!statusDescr.equals(other.statusDescr))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "SectorGridDto [sysSeq=" + sysSeq + ", sectorCode=" + sectorCode + ", sectorName=" + sectorName
				+ ", statusDescr=" + statusDescr + "]";
	}

}
