package com.corrtec.core.configuration.businessPolicy.actorlimittype;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.corrtec.core.base.BaseModel;

@Entity
//@Cacheable
//@org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "LMT_ENTY", schema = "CRLMTMETA")
public class SysActorLimitTypeModel extends BaseModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	// @GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "LMT_ENTY_SYS_SEQ")
	private long sysSeq;

	
	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

}
