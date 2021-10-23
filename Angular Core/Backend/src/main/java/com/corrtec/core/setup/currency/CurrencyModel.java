/**
 * 
 */
package com.corrtec.core.setup.currency;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Version;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.country.CountryModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * This is the POJO / model class for the business entity 'Currency'. 
 * @author Taimoor Adil
 *
 */

@Entity
@Table(name = "ccy", schema = "crsetupadmin")
public class CurrencyModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "CCY_SYS_SEQ")
	private long sysSeq;

	@NotNull
	@Column(name = "AVG_RATE", scale = 9, precision = 16)
	private BigDecimal avgRate;
	
	@NotNull
	@Column(name = "RATE_UNIT", scale = 9, precision = 16)
	private BigDecimal rateUnit;

//	@NotNull
	@Column(name = "BUYING_RATE", scale = 9, precision = 16)
	private BigDecimal buyingRate;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{currency.ccyCode.pattern}")
	@Size(min=2, max=3, message="{currency.ccyCode.size}")
	@NotBlank(message="{currency.ccyCode.notBlank}")
	@Column(name = "CCY_CODE", columnDefinition = "VARCHAR2(3)", unique = true) // unique constraint added
	private String ccyCode;


//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{currency.ccyName.pattern}")

	@Size( max=35, message="{currency.ccyName.size}")
	@NotBlank(message="{currency.ccyName.notBlank}")
	@Column(name = "CCY_NAME", length = 35)
	private String ccyName;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified
//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{currency.ccyGroup.pattern}")
//	@Size( max=3, message="{currency.ccyGroup.size}")
//	@NotBlank(message="{currency.ccyGroup.notBlank}")
	@Column(name = "GROUP_CCY", columnDefinition = "VARCHAR2(6)")
	private String groupCcy;

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{currency.ccyInterfaceCode.pattern}")
//	@Size( max=16, message="{currency.ccyInterfaceCode.size}")
//	@NotBlank(message="{currency.ccyInterfaceCode.notBlank}")
	@Column(name = "INTERFACE_CODE", length = 16)
	private String interfaceCode;

	@Column(name = "LAST_PROCESSED_RATE", scale = 9, precision = 16)
	private BigDecimal lastProcessedRate;



//	@NotNull
	@Column(name = "SELLING_RATE", scale = 9, precision = 16)
	private BigDecimal sellingRate;

	@NotNull(message="{currency.status.notNull}")
	@Column(name = "Status")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@JsonIgnore
	@OneToMany(mappedBy = "currency", targetEntity = CountryModel.class)
	private List<CountryModel> countries;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public CurrencyModel() {
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public BigDecimal getAvgRate() {
		return avgRate;
	}

	public void setAvgRate(BigDecimal avgRate) {
		this.avgRate = avgRate;
	}

	public BigDecimal getBuyingRate() {
		return buyingRate;
	}

	public void setBuyingRate(BigDecimal buyingRate) {
		this.buyingRate = buyingRate;
	}

	public String getCcyCode() {
		return ccyCode;
	}

	public void setCcyCode(String ccyCode) {
		this.ccyCode = ccyCode;
	}

	public String getCcyName() {
		return ccyName;
	}

	public void setCcyName(String ccyName) {
		this.ccyName = ccyName;
	}

	public String getGroupCcy() {
		return groupCcy;
	}

	public void setGroupCcy(String groupCcy) {
		this.groupCcy = groupCcy;
	}

	public String getInterfaceCode() {
		return interfaceCode;
	}

	public void setInterfaceCode(String interfaceCode) {
		this.interfaceCode = interfaceCode;
	}

	public BigDecimal getLastProcessedRate() {
		return lastProcessedRate;
	}

	public void setLastProcessedRate(BigDecimal lastProcessedRate) {
		this.lastProcessedRate = lastProcessedRate;
	}

	

	public BigDecimal getRateUnit() {
	    return rateUnit;
	}

	public void setRateUnit(BigDecimal rateUnit) {
	    this.rateUnit = rateUnit;
	}

	public BigDecimal getSellingRate() {
		return sellingRate;
	}

	public void setSellingRate(BigDecimal sellingRate) {
		this.sellingRate = sellingRate;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public List<CountryModel> getCountries() {
		return countries;
	}

	public void setCountries(List<CountryModel> countries) {
		this.countries = countries;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		CurrencyModel other = (CurrencyModel) obj;
		if (avgRate == null) {
			if (other.avgRate != null)
				return false;
		} else if (!avgRate.equals(other.avgRate))
			return false;
		if (buyingRate == null) {
			if (other.buyingRate != null)
				return false;
		} else if (!buyingRate.equals(other.buyingRate))
			return false;
		if (ccyCode == null) {
			if (other.ccyCode != null)
				return false;
		} else if (!ccyCode.equals(other.ccyCode))
			return false;
		if (ccyName == null) {
			if (other.ccyName != null)
				return false;
		} else if (!ccyName.equals(other.ccyName))
			return false;
		if (countries == null) {
			if (other.countries != null)
				return false;
		} else if (!countries.equals(other.countries))
			return false;
		if (groupCcy == null) {
			if (other.groupCcy != null)
				return false;
		} else if (!groupCcy.equals(other.groupCcy))
			return false;
		if (interfaceCode == null) {
			if (other.interfaceCode != null)
				return false;
		} else if (!interfaceCode.equals(other.interfaceCode))
			return false;
		if (lastProcessedRate == null) {
			if (other.lastProcessedRate != null)
				return false;
		} else if (!lastProcessedRate.equals(other.lastProcessedRate))
			return false;
		if (rateUnit != other.rateUnit)
			return false;
		if (sellingRate == null) {
			if (other.sellingRate != null)
				return false;
		} else if (!sellingRate.equals(other.sellingRate))
			return false;
		if (status != other.status)
			return false;
		if (statusModel == null) {
			if (other.statusModel != null)
				return false;
		} else if (!statusModel.equals(other.statusModel))
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (versionNo != other.versionNo)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "CurrencyModel [sysSeq=" + sysSeq + ", avgRate=" + avgRate + ", buyingRate=" + buyingRate + ", ccyCode="
				+ ccyCode + ", ccyName=" + ccyName + ", groupCcy=" + groupCcy + ", interfaceCode=" + interfaceCode
				+ ", lastProcessedRate=" + lastProcessedRate + ", rateUnit=" + rateUnit + ", sellingRate=" + sellingRate
				+ ", status=" + status + ", versionNo=" + versionNo + ", countries=" + countries + ", statusModel="
				+ statusModel + "]";
	}

}