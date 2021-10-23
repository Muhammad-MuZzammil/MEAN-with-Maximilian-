package com.corrtec.core.setup.ucrappfor;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.setup.product.ProductModel;
import com.corrtec.core.setup.ucr.UCRModel;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "UCRAPPFOR", schema = "CRSETUPADMIN")
public class UCRappForModel extends BaseModel implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "UCRAPPFOR_SYSSEQ")
	private long sysSeq;
	
	//@NotBlank(message="{UCRappForModel.tblID.notBlank}")
	@Column(name = "TBL_ID")
	private int tblID;
	
	//@NotBlank(message="{UCRappForModel.UCRsysSeq.notBlank}")
	@Column(name = "UCR_SYS_SEQ", insertable = false, updatable = false)
	private long ucrSysSeq;
	
	//@NotBlank(message="{UCRappForModel.isChecked.notBlank}")
	@Column(name = "ISCHKD")
	private int isChecked;

//	@JsonIgnore
//	@JsonBackReference
	@ManyToOne()
	@JoinColumn(name="UCR_SYS_SEQ")
	private UCRModel UCRappForModel;
	
	
	
	public UCRModel getUCRappForModel() {
		return UCRappForModel;
	}

	public void setUCRappForModel(UCRModel uCRappForModel) {
		UCRappForModel = uCRappForModel;
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public int getTblID() {
		return tblID;
	}

	public void setTblID(int tblID) {
		this.tblID = tblID;
	}

	

	

	public long getUcrSysSeq() {
		return ucrSysSeq;
	}

	public void setUcrSysSeq(long ucrSysSeq) {
		this.ucrSysSeq = ucrSysSeq;
	}

	public int getIsChecked() {
		return isChecked;
	}

	public void setIsChecked(int isChecked) {
		this.isChecked = isChecked;
	}
	
	
	
	
	
	

	public UCRappForModel() {
		
	}

	public UCRappForModel(long sysSeq, @NotBlank(message = "{UCRappForModel.tblID.notBlank}") int tblID,
			
			@NotBlank(message = "{UCRappForModel.isChecked.notBlank}") int isChecked, UCRModel uCRappForModel) {
		super();
		this.sysSeq = sysSeq;
		this.tblID = tblID;
	
		this.isChecked = isChecked;
		UCRappForModel = uCRappForModel;
	}



	
	
}
