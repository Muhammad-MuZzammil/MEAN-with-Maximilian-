/**
 * 
 */
package com.corrtec.core.setup.goods;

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
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.PositiveOrZero;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;
import org.springframework.format.annotation.DateTimeFormat;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;

/**
 * This is the POJO / model class for the business entity 'Goods / Commodity'.
 * 
 * @author SGD
 *
 */

@Entity
@Table(name = "goods", schema = "crsetupadmin")
public class GoodsModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "GDS_SYS_SEQ")
	private long sysSeq;

	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

//	@Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$", message="{goods.gdsCode.pattern}")
//	@Size(min=1, max=16, message="{goods.gdsCode.size}")
//	@NotBlank(message="{goods.gdsCode.notBlank}")
	@Column(name = "GDS_CODE", length = 16, unique = true) // unique constraint added
	private String gdsCode;

	// @Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$",
	// message="{goods.gdsName.pattern}")
	// @Size(min=1, max=35, message="{goods.gdsName.size}")
	// @NotBlank(message="{goods.gdsName.notBlank}")
	@Column(name = "GDS_NAME", length = 35)
	private String gdsName;

	// @Pattern(regexp="^[\\dA-Za-z_][A-Za-z\\d_]*$",
	// message="{goods.gdsInterfaceCode.pattern}")
	// @Size(min=1, max=16, message="{goods.gdsInterfaceCode.size}")
	// @NotBlank(message="{goods.gdsInterfaceCode.notBlank}")
	@Column(name = "INTRFCE_CODE", length = 16)
	private String gdsInterfaceCode;

//	@Min(value=0, message="{goods.gdsIsRequiredComments.zeroOrOne}")
//	@Max(value=1, message="{goods.gdsIsRequiredComments.zeroOrOne}")
//	@Pattern(regexp="^\\d*$", message="{goods.gdsIsRequiredComments.pattern}")	
	// @Range(min=0, max=1, message="{goods.gdsIsRequiredComments.zeroOrOne}")
//	@NotNull(message="{goods.gdsIsRequiredComments.notNull}")
	@Column(name = "IS_REQ_COMNT")
	private byte gdsIsRequiredComments;

//	@NotNull(message="{goods.status.notNull}")
	@Column(name = "STATUS")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	public GoodsModel() {
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public String getGdsCode() {
		return gdsCode;
	}

	public void setGdsCode(String gdsCode) {
		this.gdsCode = gdsCode;
	}

	public String getGdsName() {
		return gdsName;
	}

	public void setGdsName(String gdsName) {
		this.gdsName = gdsName;
	}

	public String getGdsInterfaceCode() {
		return gdsInterfaceCode;
	}

	public void setGdsInterfaceCode(String gdsInterfaceCode) {
		this.gdsInterfaceCode = gdsInterfaceCode;
	}

	public byte getGdsIsRequiredComments() {
		return gdsIsRequiredComments;
	}

	public void setGdsIsRequiredComments(byte gdsIsRequiredComments) {
		this.gdsIsRequiredComments = gdsIsRequiredComments;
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
		result = prime * result + ((gdsCode == null) ? 0 : gdsCode.hashCode());
		result = prime * result + ((gdsInterfaceCode == null) ? 0 : gdsInterfaceCode.hashCode());
		result = prime * result + gdsIsRequiredComments;
		result = prime * result + ((gdsName == null) ? 0 : gdsName.hashCode());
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
		GoodsModel other = (GoodsModel) obj;
		if (gdsCode == null) {
			if (other.gdsCode != null)
				return false;
		} else if (!gdsCode.equals(other.gdsCode))
			return false;
		if (gdsInterfaceCode == null) {
			if (other.gdsInterfaceCode != null)
				return false;
		} else if (!gdsInterfaceCode.equals(other.gdsInterfaceCode))
			return false;
		if (gdsIsRequiredComments != other.gdsIsRequiredComments)
			return false;
		if (gdsName == null) {
			if (other.gdsName != null)
				return false;
		} else if (!gdsName.equals(other.gdsName))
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
		return "GoodsModel [sysSeq=" + sysSeq + ", gdsCode=" + gdsCode + ", gdsName=" + gdsName + ", gdsInterfaceCode="
				+ gdsInterfaceCode + ", gdsIsRequiredComments=" + gdsIsRequiredComments + ", status=" + status
				+ ", versionNo=" + versionNo + ", statusModel=" + statusModel + "]";
	}

}