/**
 * 
 */
package com.corrtec.core.setup.producttype;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Version;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

/**
 * This is the POJO / model class for the business entity 'Product Type'.
 * it stores data for all type of Parent Product Types.
 * @author Natesh Kumar
*/

@Entity
@Table(name = "PRODTYPE", schema = "crsetupadmin")
public class ProductTypeModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "PRODTYPE_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified
	
	@Pattern(regexp="^[A-Za-z0-9]*$", message="{producttype.productTypeCode.pattern}")
	@Size( max=16, message="{producttype.productTypeCode.size}")
	@NotBlank(message="{producttype.productTypeCode.notBlank}")	
	@Column(name = "PRODTYPE_CODE", unique=true)
	private String productTypeCode;

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{producttype.productTypeName.pattern}")
	@Size( max=35, message="{producttype.productTypeName.size}")
	@NotBlank(message="{producttype.productTypeName.notBlank}")	
	@Column(name = "PRODTYPE_NAME", length = 35)
	private String productTypeName;

	@Column(name = "ISAPPLYTENOREXT")
	private int isApplyTenorExt;
	
	@Column(name = "NODYZTOEXTTENOR")
	private int noDyzToExtTenor;
	
	@Column(name = "ISMADTRYDEALTENORPERIOD")
	private int isMadtryDealTenorPeriod; 
	
	@NotNull
	@Column(name = "STATUS")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	public int getIsApplyTenorExt() {
		return isApplyTenorExt;
	}

	public void setIsApplyTenorExt(int isApplyTenorExt) {
		this.isApplyTenorExt = isApplyTenorExt;
	}

	public int getNoDyzToExtTenor() {
		return noDyzToExtTenor;
	}

	public void setNoDyzToExtTenor(int noDyzToExtTenor) {
		this.noDyzToExtTenor = noDyzToExtTenor;
	}

	public int getIsMadtryDealTenorPeriod() {
		return isMadtryDealTenorPeriod;
	}

	public void setIsMadtryDealTenorPeriod(int isMadtryDealTenorPeriod) {
		this.isMadtryDealTenorPeriod = isMadtryDealTenorPeriod;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public ProductTypeModel() {
	}

	public long getSysSeq() {
		return this.sysSeq;
	}

	public void setSysSeq(long ptSysSeq) {
		this.sysSeq = ptSysSeq;
	}

	public String getProductTypeCode() {
		return productTypeCode;
	}

	public void setProductTypeCode(String productTypeCode) {
		this.productTypeCode = productTypeCode;
	}

	public String getProductTypeName() {
		return productTypeName;
	}

	public void setProductTypeName(String productTypeName) {
		this.productTypeName = productTypeName;
	}

	public int getStatus() {
		return this.status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getVersionNo() {
		return this.versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + isApplyTenorExt;
		result = prime * result + isMadtryDealTenorPeriod;
		result = prime * result + noDyzToExtTenor;
		result = prime * result + ((productTypeCode == null) ? 0 : productTypeCode.hashCode());
		result = prime * result + ((productTypeName == null) ? 0 : productTypeName.hashCode());
		result = prime * result + status;
		result = prime * result + ((statusModel == null) ? 0 : statusModel.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + versionNo;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		ProductTypeModel other = (ProductTypeModel) obj;
		if (isApplyTenorExt != other.isApplyTenorExt)
			return false;
		if (isMadtryDealTenorPeriod != other.isMadtryDealTenorPeriod)
			return false;
		if (noDyzToExtTenor != other.noDyzToExtTenor)
			return false;
		if (productTypeCode == null) {
			if (other.productTypeCode != null)
				return false;
		} else if (!productTypeCode.equals(other.productTypeCode))
			return false;
		if (productTypeName == null) {
			if (other.productTypeName != null)
				return false;
		} else if (!productTypeName.equals(other.productTypeName))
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
		return "ProductTypeModel [sysSeq=" + sysSeq + ", productTypeCode=" + productTypeCode + ", productTypeName="
				+ productTypeName + ", isApplyTenorExt=" + isApplyTenorExt + ", noDyzToExtTenor=" + noDyzToExtTenor
				+ ", isMadtryDealTenorPeriod=" + isMadtryDealTenorPeriod + ", status=" + status + ", versionNo="
				+ versionNo + ", statusModel=" + statusModel + "]";
	}

}