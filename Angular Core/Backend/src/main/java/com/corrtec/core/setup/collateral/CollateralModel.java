/**
 * 
 */
package com.corrtec.core.setup.collateral;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Version;
import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.Digits;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Range;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

/**
 * This is the POJO / model class for the business entity 'Collateral'
 * @author Syed Ghulam Dastagir
 *
 */

@Entity
@Table(name = "CLTRL", schema = "crsetupadmin")
public class CollateralModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "CLTRL_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{collateral.cltCode.pattern}")
	@Size( max=16, message="{collateral.cltCode.size}")
	@NotBlank(message="{collateral.cltCode.notBlank}")
	@Column(name = "CLTRL_CODE", columnDefinition = "char(16)", unique = true) // unique constraint added
	private String colCode;

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{collateral.cltName.pattern}")
	@Size( max=35, message="{collateral.cltName.size}")
	@NotBlank(message="{collateral.cltName.notBlank}")
	@Column(name = "CLTRL_NAME", length = 35)
	private String colName;

//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{collateral.cltInterfaceCode.pattern}")
	@Size(max=16, message="{collateral.cltInterfaceCode.size}")
//	@NotBlank(message="{collateral.cltInterfaceCode.notBlank}")	
	@Column(name = "INTRFCE_CODE", length = 16)
	private String colInterfaceCode;

//	@Pattern(regexp="^\\d*$", message="{collateral.cltReduceFromTransAmount.pattern}")
//	@Range(min=0, max=1, message="{collateral.cltReduceFromTransAmount.zeroOrOne}")
//	@NotNull(message="{collateral.cltReduceFromTransAmount.notNull}")	
	@Column(name = "RDCE_FRM_DEAL_AMT")
	private int colReduceFromTransAmount;

	@DecimalMax("100.00")
	@Digits(integer=3, fraction=3)
	@Range(min=0, max=100, message="{collateral.cltPercentColAmtToReduceFromTrans.range}")
	@Column(name = "PCNT_TO_RDCE_EXP")
	private BigDecimal colPercentColAmtToReduceFromTrans;

	@NotNull(message="{collateral.status.notNull}")
	@Column(name = "STATUS")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public CollateralModel() {
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getColCode() {
		return colCode;
	}

	public void setColCode(String colCode) {
		this.colCode = colCode;
	}

	public String getColName() {
		return colName;
	}

	public void setColName(String colName) {
		this.colName = colName;
	}

	public String getColInterfaceCode() {
		return colInterfaceCode;
	}

	public void setColInterfaceCode(String colInterfaceCode) {
		this.colInterfaceCode = colInterfaceCode;
	}

	public int getColReduceFromTransAmount() {
		return colReduceFromTransAmount;
	}

	public void setColReduceFromTransAmount(int colReduceFromTransAmount) {
		this.colReduceFromTransAmount = colReduceFromTransAmount;
	}

	public BigDecimal getColPercentColAmtToReduceFromTrans() {
		return colPercentColAmtToReduceFromTrans;
	}

	public void setColPercentColAmtToReduceFromTrans(BigDecimal colPercentColAmtToReduceFromTrans) {
		this.colPercentColAmtToReduceFromTrans = colPercentColAmtToReduceFromTrans;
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
		result = prime * result + ((colCode == null) ? 0 : colCode.hashCode());
		result = prime * result + ((colInterfaceCode == null) ? 0 : colInterfaceCode.hashCode());
		result = prime * result + ((colName == null) ? 0 : colName.hashCode());
		result = prime * result
				+ ((colPercentColAmtToReduceFromTrans == null) ? 0 : colPercentColAmtToReduceFromTrans.hashCode());
		result = prime * result + colReduceFromTransAmount;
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
		CollateralModel other = (CollateralModel) obj;
		if (colCode == null) {
			if (other.colCode != null)
				return false;
		} else if (!colCode.equals(other.colCode))
			return false;
		if (colInterfaceCode == null) {
			if (other.colInterfaceCode != null)
				return false;
		} else if (!colInterfaceCode.equals(other.colInterfaceCode))
			return false;
		if (colName == null) {
			if (other.colName != null)
				return false;
		} else if (!colName.equals(other.colName))
			return false;
		if (colPercentColAmtToReduceFromTrans == null) {
			if (other.colPercentColAmtToReduceFromTrans != null)
				return false;
		} else if (!colPercentColAmtToReduceFromTrans.equals(other.colPercentColAmtToReduceFromTrans))
			return false;
		if (colReduceFromTransAmount != other.colReduceFromTransAmount)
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

}