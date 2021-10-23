/**
 * 
 */
package  com.corrtec.core.common.metaobjects.sysstatus;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import com.corrtec.core.base.BaseModel;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * @author SGD
 *
 */

@Entity
@Table(name="SYSSTS", schema="crsetupadmin") 
public class StatusModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="STS_SYS_SEQ", nullable=false)
	@JsonIgnore
	private long sysSeq;
	
	@Column(name="STS_DESC", nullable=false, length=16)
	private String statusDescr;

	@JsonIgnore
	@Column(name="IS_ALW_RLBK", nullable=true)
	private Byte stsAllowRollback;

	
	public StatusModel() {
	
	}


	public StatusModel(long sysSeq, String stsDesc, Byte stsAllowRollback) {
		super();
		this.sysSeq = sysSeq;
		this.statusDescr = stsDesc;
		this.stsAllowRollback = stsAllowRollback;
	}


	public long getSysSeq() {
		return sysSeq;
	}


	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}


	

	public String getStatusDescr() {
		return statusDescr;
	}


	public void setStatusDescr(String statusDescr) {
		this.statusDescr = statusDescr;
	}


	public Byte getStsAllowRollback() {
		return stsAllowRollback;
	}


	public void setStsAllowRollback(Byte stsAllowRollback) {
		this.stsAllowRollback = stsAllowRollback;
	}


	
	

}