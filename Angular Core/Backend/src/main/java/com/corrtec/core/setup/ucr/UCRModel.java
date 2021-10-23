/**
 * 
 */
package com.corrtec.core.setup.ucr;

import java.io.Serializable;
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
import javax.persistence.Table;
import javax.persistence.Version;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.setup.ucrappfor.UCRappForModel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

/**
 * This is the POJO / model class for the business entity 'UCR / Risk Rating'. 
 * <br> It stores data for all type of Risk Ratings (AAA, AA+, AA-, AB+ etc).
 * <br> This entity has two properties named (ucrSpRating & ucrMoodyRating) which are used
 * to specify the S&P and Moody's ratings respectively.   
 * @author Shahid Siddique
 */

@Entity
@Table(name = "UCR", schema = "CRSETUPADMIN")
public class UCRModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "UCR_SYS_SEQ")
	private long sysSeq;
	
//	@Column(name = "RRT_SYS_SEQ")
//	private long rrtSysSeq;
	// If a data type other than VARCHAR2(x) is used then columnDefinition must be
	// specified

	@Pattern(regexp="^[A-Za-z0-9]*$", message="{ucr.ucrCode.pattern}")
	@Size( max=4, message="{ucr.ucrCode.size}")
	@NotBlank(message="{ucr.ucrCode.notBlank}")
	@Column(name = "UCR_CODE", columnDefinition = "char(16)", unique=true)
	private String ucrCode;


//	@Pattern(regexp="^[A-Za-z0-9]*$", message="{ucr.ucrDescr.pattern}")
	@Size(max=50, message="{ucr.ucrDescr.size}")
	@NotBlank(message="{ucr.ucrDescr.notBlank}")
	@Column(name = "UCR_DESCR", length = 100)
	private String ucrDescr;

	
	@Column(name = "UCR_RATE")
	private int ucrRate;

	
	@Size( max=3, message="{ucr.ucrSpRating.size}")
	@Column(name = "SP_RATING", columnDefinition = "char(16)")
	private String ucrSpRating;

	
	@Size( max=3, message="{ucr.ucrMoodyRating.size}")
	@Column(name = "MOODY_RATING", columnDefinition = "char(16)")
	private String ucrMoodyRating;

	@NotNull(message="{ucr.status.notNull}")
	@Column(name = "Status")
	private int status;

	@Version
	@Column(name = "VERSION_NO")
	private int versionNo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "STATUS", referencedColumnName = "STS_SYS_SEQ", insertable = false, updatable = false)
	private StatusModel statusModel;
	
	
	@JsonIgnore
	 @JsonManagedReference
	@OneToMany(mappedBy = "UCRappForModel", targetEntity = UCRappForModel.class,cascade=CascadeType.ALL)
	private List<UCRappForModel> UCRappForModel;
	
	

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

	public List<UCRappForModel> getUCRappForModel() {
		return UCRappForModel;
	}

	public void setUCRappForModel(List<UCRappForModel> uCRappForModel) {
		UCRappForModel = uCRappForModel;
	}



	public UCRModel(long sysSeq,
			@Pattern(regexp = "^[A-Za-z0-9]*$", message = "{ucr.ucrCode.pattern}") @Size(min = 1, max = 4, message = "{ucr.ucrCode.size}") @NotBlank(message = "{ucr.ucrCode.notBlank}") String ucrCode,
			@Size(min = 1, max = 50, message = "{ucr.ucrDescr.size}") @NotBlank(message = "{ucr.ucrDescr.notBlank}") String ucrDescr,
			int ucrRate, @Size(max = 3, message = "{ucr.ucrSpRating.size}") String ucrSpRating,
			@Size(max = 3, message = "{ucr.ucrMoodyRating.size}") String ucrMoodyRating,
			@NotNull(message = "{ucr.status.notNull}") int status, int versionNo, StatusModel statusModel,
			List<com.corrtec.core.setup.ucrappfor.UCRappForModel> uCRappForModel) {
		super();
		this.sysSeq = sysSeq;
		this.ucrCode = ucrCode;
		this.ucrDescr = ucrDescr;
		this.ucrRate = ucrRate;
		this.ucrSpRating = ucrSpRating;
		this.ucrMoodyRating = ucrMoodyRating;
		this.status = status;
		this.versionNo = versionNo;
		this.statusModel = statusModel;
		UCRappForModel = uCRappForModel;
	}

	public UCRModel() {
		
	}
	
	
}