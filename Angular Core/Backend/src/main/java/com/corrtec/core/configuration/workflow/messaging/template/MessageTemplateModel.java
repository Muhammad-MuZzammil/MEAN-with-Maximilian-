package com.corrtec.core.configuration.workflow.messaging.template;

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

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.businessPolicy.dealtype.SysDealtypeModel;
import com.corrtec.core.configuration.workflow.wfDealActionModel;

@Entity
@Table(schema = "crlmtmeta", name = "DL_ACTION_MSG_TMPL")
public class MessageTemplateModel extends BaseModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "MSG_TMPL_SYS_SEQ", unique = true, nullable = false, precision = 10)
	private long sysSeq;

	@Column(name = "DL_ACTION_SYS_SEQ", nullable = false)
	private Long dealActionSysSeq;
	
	@Column(name = "DL_TYPE_SYS_SEQ", nullable = false)
	private Long dealTypeSysSeq;

	@Column(name = "TEMPLATE_CODE", length = 16, nullable = false)
	private String templateCode;

	@Column(name = "TEMPLATE_DESC", length = 50, nullable = true)
	private String templateDesc;

	@Column(name = "MSG_SUBJECT", length = 16, nullable = false)
	private String msgSubject;

	@Column(name = "MSG_DETAIL", length = 50, nullable = true)
	private String msgDetail;

	@Column(name = "IS_GEN_EMAIL", nullable = false)
	private Byte generateEmail;

	@Column(name = "IS_DISABLED", nullable = false)
	private Byte disabled;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@Column(name = "STATUS", nullable = false)
	private int status;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;

	@ManyToOne(optional=true)
	@JoinColumn(name = "DL_ACTION_SYS_SEQ", referencedColumnName = "DL_ACTION_SYS_SEQ", insertable = false, updatable = false)
	private wfDealActionModel dealActionModel;

	@ManyToOne(optional=true)
	@JoinColumn(name = "DL_TYPE_SYS_SEQ", referencedColumnName = "SYS_SEQ", insertable = false, updatable = false)
	private SysDealtypeModel dealTypeModel;

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Long getDealActionSysSeq() {
		return dealActionSysSeq;
	}

	public void setDealActionSysSeq(Long dealActionSysSeq) {
		this.dealActionSysSeq = dealActionSysSeq;
	}

	public Long getDealTypeSysSeq() {
		return dealTypeSysSeq;
	}

	public void setDealTypeSysSeq(Long dealTypeSysSeq) {
		this.dealTypeSysSeq = dealTypeSysSeq;
	}

	public String getTemplateCode() {
		return templateCode;
	}

	public void setTemplateCode(String templateCode) {
		this.templateCode = templateCode;
	}

	public String getTemplateDesc() {
		return templateDesc;
	}

	public void setTemplateDesc(String templateDesc) {
		this.templateDesc = templateDesc;
	}

	public String getMsgSubject() {
		return msgSubject;
	}

	public void setMsgSubject(String msgSubject) {
		this.msgSubject = msgSubject;
	}

	public String getMsgDetail() {
		return msgDetail;
	}

	public void setMsgDetail(String msgDetail) {
		this.msgDetail = msgDetail;
	}

	public Byte getGenerateEmail() {
		return generateEmail;
	}

	public void setGenerateEmail(Byte generateEmail) {
		this.generateEmail = generateEmail;
	}

	public Byte getDisabled() {
		return disabled;
	}

	public void setDisabled(Byte disabled) {
		this.disabled = disabled;
	}

	public int getVersionNo() {
		return versionNo;
	}

	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public StatusModel getStatusModel() {
		return statusModel;
	}

	public void setStatusModel(StatusModel statusModel) {
		this.statusModel = statusModel;
	}

	public wfDealActionModel getDealActionModel() {
		return dealActionModel;
	}

	public void setDealActionModel(wfDealActionModel dealActionModel) {
		this.dealActionModel = dealActionModel;
	}

	public SysDealtypeModel getDealTypeModel() {
		return dealTypeModel;
	}

	public void setDealTypeModel(SysDealtypeModel dealTypeModel) {
		this.dealTypeModel = dealTypeModel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((dealActionModel == null) ? 0 : dealActionModel.hashCode());
		result = prime * result + ((dealActionSysSeq == null) ? 0 : dealActionSysSeq.hashCode());
		result = prime * result + ((dealTypeModel == null) ? 0 : dealTypeModel.hashCode());
		result = prime * result + ((dealTypeSysSeq == null) ? 0 : dealTypeSysSeq.hashCode());
		result = prime * result + ((disabled == null) ? 0 : disabled.hashCode());
		result = prime * result + ((generateEmail == null) ? 0 : generateEmail.hashCode());
		result = prime * result + ((msgDetail == null) ? 0 : msgDetail.hashCode());
		result = prime * result + ((msgSubject == null) ? 0 : msgSubject.hashCode());
		result = prime * result + status;
		result = prime * result + ((statusModel == null) ? 0 : statusModel.hashCode());
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + ((templateCode == null) ? 0 : templateCode.hashCode());
		result = prime * result + ((templateDesc == null) ? 0 : templateDesc.hashCode());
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
		MessageTemplateModel other = (MessageTemplateModel) obj;
		if (dealActionModel == null) {
			if (other.dealActionModel != null)
				return false;
		} else if (!dealActionModel.equals(other.dealActionModel))
			return false;
		if (dealActionSysSeq == null) {
			if (other.dealActionSysSeq != null)
				return false;
		} else if (!dealActionSysSeq.equals(other.dealActionSysSeq))
			return false;
		if (dealTypeModel == null) {
			if (other.dealTypeModel != null)
				return false;
		} else if (!dealTypeModel.equals(other.dealTypeModel))
			return false;
		if (dealTypeSysSeq == null) {
			if (other.dealTypeSysSeq != null)
				return false;
		} else if (!dealTypeSysSeq.equals(other.dealTypeSysSeq))
			return false;
		if (disabled == null) {
			if (other.disabled != null)
				return false;
		} else if (!disabled.equals(other.disabled))
			return false;
		if (generateEmail == null) {
			if (other.generateEmail != null)
				return false;
		} else if (!generateEmail.equals(other.generateEmail))
			return false;
		if (msgDetail == null) {
			if (other.msgDetail != null)
				return false;
		} else if (!msgDetail.equals(other.msgDetail))
			return false;
		if (msgSubject == null) {
			if (other.msgSubject != null)
				return false;
		} else if (!msgSubject.equals(other.msgSubject))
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
		if (templateCode == null) {
			if (other.templateCode != null)
				return false;
		} else if (!templateCode.equals(other.templateCode))
			return false;
		if (templateDesc == null) {
			if (other.templateDesc != null)
				return false;
		} else if (!templateDesc.equals(other.templateDesc))
			return false;
		if (versionNo != other.versionNo)
			return false;
		return true;
	}

	
}


