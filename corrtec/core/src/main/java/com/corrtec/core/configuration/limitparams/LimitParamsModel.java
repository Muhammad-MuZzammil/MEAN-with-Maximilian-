/**
 * 
 */
package com.corrtec.core.configuration.limitparams;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.CacheConcurrencyStrategy;
//import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.springframework.cache.annotation.Cacheable;

import com.corrtec.core.base.BaseModel;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.metaobjects.sysstatus.StatusModel;
import com.corrtec.core.configuration.businessPolicy.system.SysSystemModel;

/**
 * @author sgd
 *
 */

@Entity
/*
 * @Cacheable
 * 
 * @org.hibernate.annotations.Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
 */
@Table(name="GLB_LMT_PARMAS", schema="CRLMTMETA") 
public class LimitParamsModel extends BaseModel implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="SYS_SEQ")
	private long sysSeq;
	
	@NotNull
	@Column(name="IS_UW_LMT_ENBL")
	private Byte is_uw_lmt_enbl;
	
	@NotNull
	@Column(name="IS_SAF_ENBL")
	private Byte is_saf_enbl;

	
	@NotNull
	@Column(name="TNR_CALC_RULE", length=3)
	private String tnr_calc_rule;
	
	@NotNull
	@Column(name="TNR_MONTH_DAYS")
	private int tnr_month_days;

	@NotNull
	@Column(name="TNR_YEAR_DAYS")
	private int tnr_year_days;

	@NotNull
	@Column(name="IS_ENBL_LCL_FORGN")
	private Byte is_enbl_lcl_forgn;

	@NotNull
	@Column(name="IS_BLOCK_PRNT_OFF_LMT")
	private Byte is_block_prnt_off_lmt;
	
	@NotNull
	@Column(name="IS_CHK_PRNT_OFF_LMT")
	private Byte is_chk_prnt_off_lmt;

	@NotNull
	@Column(name="IS_MDL_ENBL")
	private Byte is_mdl_enbl;
	
	@NotNull
	@Column(name="IS_RESERVE_ENBL")
	private Byte is_reserve_enbl;
	
	@NotNull
	@Column(name="IS_COMMT_LMT_ENBL")
	private Byte is_commt_lmt_enbl;
	
	@NotNull
	@Column(name="IS_OE_LMT_ENBL")
	private Byte is_oe_lmt_enbl;
	
	@NotNull
	@Column(name="IS_TEMP_LMT_ENBL")
	private Byte is_temp_lmt_enbl;
	
	@NotNull
	@Column(name="SAF_LMT_TNR_RULE", length=3)
	private String saf_lmt_tnr_rule;
	
	@NotNull
	@Column(name="SAF_LMT_TNR", length=3)
	private String saf_lmt_tnr;
	
	@NotNull
	@Column(name="IS_LNK_DIST_SAF")
	private Byte is_lnk_dist_saf;
	
	@NotNull
	@Column(name="IS_LNK_GUAR_SAF")
	private Byte is_lnk_guar_saf;
	
	@NotNull
	@Column(name="DEF_OE_TNR_DAYS")
	private int def_oe_tnr_days;
	
	@NotNull
	@Column(name="CU_IDENTIFY_BASIS")
	private int cu_identify_basis;
	
	@NotNull
	@Column(name="IS_RISK_WGT_PCNT_TX")
	private Byte is_risk_wgt_pcnt_tx;
	
	
	@NotNull
	@Column(name="IS_RISK_WGT_PCNT_TXA")
	private Byte is_risk_wgt_pcnt_txa;

	
	@NotNull
	@Column(name="IS_RISK_WGT_PCNT_PB")
	private Byte is_risk_wgt_pcnt_pb;

	
	@NotNull
	@Column(name="IS_RISK_WGT_PCNT_PBA")
	private Byte is_risk_wgt_pcnt_pba;

	
	@NotNull
	@Column(name="IS_RISK_WGT_PCNT_DT")
	private Byte is_risk_wgt_pcnt_dt;

	
	@NotNull
	@Column(name="IS_RISK_WGT_PCNT_DTA")
	private Byte is_risk_wgt_pcnt_dta;

	@NotNull
	@Column(name="IS_ALLOW_BR_LMT")
	private Byte is_allow_br_lmt;

	
	@NotNull
	@Column(name="SYSTEM_SEQ_NO")
	private int system_seq_no;
	
	@Column(name="MAX_TNR")
	private Long maxTenor;
	
	@Column(name="Max_TNR_AMT_FOR_CTRY")
	private BigDecimal MaxTenorAmtForCtry;
	
	@Column(name="Max_TNR_AMT_FOR_CUST")
	private BigDecimal MaxTenorAmtForCust;
	
	
	
	@Transient
	private int status;
	


	public LimitParamsModel( ) {
		
	}

	public long getSysSeq() {
		return sysSeq;
	}

	public void setSysSeq(long sysSeq) {
		this.sysSeq = sysSeq;
	}

	public Byte getIs_uw_lmt_enbl() {
		return is_uw_lmt_enbl;
	}

	public void setIs_uw_lmt_enbl(Byte is_uw_lmt_enbl) {
		this.is_uw_lmt_enbl = is_uw_lmt_enbl;
	}

	public Byte getIs_saf_enbl() {
		return is_saf_enbl;
	}

	public void setIs_saf_enbl(Byte is_saf_enbl) {
		this.is_saf_enbl = is_saf_enbl;
	}

	public String getTnr_calc_rule() {
		return tnr_calc_rule;
	}

	public void setTnr_calc_rule(String tnr_calc_rule) {
		this.tnr_calc_rule = tnr_calc_rule;
	}

	public int getTnr_month_days() {
		return tnr_month_days;
	}

	public void setTnr_month_days(int tnr_month_days) {
		this.tnr_month_days = tnr_month_days;
	}

	public int getTnr_year_days() {
		return tnr_year_days;
	}

	public void setTnr_year_days(int tnr_year_days) {
		this.tnr_year_days = tnr_year_days;
	}

	public Byte getIs_enbl_lcl_forgn() {
		return is_enbl_lcl_forgn;
	}

	public void setIs_enbl_lcl_forgn(Byte is_enbl_lcl_forgn) {
		this.is_enbl_lcl_forgn = is_enbl_lcl_forgn;
	}

	public Byte getIs_block_prnt_off_lmt() {
		return is_block_prnt_off_lmt;
	}

	public void setIs_block_prnt_off_lmt(Byte is_block_prnt_off_lmt) {
		this.is_block_prnt_off_lmt = is_block_prnt_off_lmt;
	}

	public Byte getIs_chk_prnt_off_lmt() {
		return is_chk_prnt_off_lmt;
	}

	public void setIs_chk_prnt_off_lmt(Byte is_chk_prnt_off_lmt) {
		this.is_chk_prnt_off_lmt = is_chk_prnt_off_lmt;
	}

	public Byte getIs_mdl_enbl() {
		return is_mdl_enbl;
	}

	public void setIs_mdl_enbl(Byte is_mdl_enbl) {
		this.is_mdl_enbl = is_mdl_enbl;
	}

	public Byte getIs_reserve_enbl() {
		return is_reserve_enbl;
	}

	public void setIs_reserve_enbl(Byte is_reserve_enbl) {
		this.is_reserve_enbl = is_reserve_enbl;
	}

	public Byte getIs_commt_lmt_enbl() {
		return is_commt_lmt_enbl;
	}

	public void setIs_commt_lmt_enbl(Byte is_commt_lmt_enbl) {
		this.is_commt_lmt_enbl = is_commt_lmt_enbl;
	}

	public Byte getIs_oe_lmt_enbl() {
		return is_oe_lmt_enbl;
	}

	public void setIs_oe_lmt_enbl(Byte is_oe_lmt_enbl) {
		this.is_oe_lmt_enbl = is_oe_lmt_enbl;
	}

	public Byte getIs_temp_lmt_enbl() {
		return is_temp_lmt_enbl;
	}

	public void setIs_temp_lmt_enbl(Byte is_temp_lmt_enbl) {
		this.is_temp_lmt_enbl = is_temp_lmt_enbl;
	}

	public String getSaf_lmt_tnr_rule() {
		return saf_lmt_tnr_rule;
	}

	public void setSaf_lmt_tnr_rule(String saf_lmt_tnr_rule) {
		this.saf_lmt_tnr_rule = saf_lmt_tnr_rule;
	}

	public String getSaf_lmt_tnr() {
		return saf_lmt_tnr;
	}

	public void setSaf_lmt_tnr(String saf_lmt_tnr) {
		this.saf_lmt_tnr = saf_lmt_tnr;
	}

	public Byte getIs_lnk_dist_saf() {
		return is_lnk_dist_saf;
	}

	public void setIs_lnk_dist_saf(Byte is_lnk_dist_saf) {
		this.is_lnk_dist_saf = is_lnk_dist_saf;
	}

	public Byte getIs_lnk_guar_saf() {
		return is_lnk_guar_saf;
	}

	public void setIs_lnk_guar_saf(Byte is_lnk_guar_saf) {
		this.is_lnk_guar_saf = is_lnk_guar_saf;
	}

	public int getDef_oe_tnr_days() {
		return def_oe_tnr_days;
	}

	public void setDef_oe_tnr_days(int def_oe_tnr_days) {
		this.def_oe_tnr_days = def_oe_tnr_days;
	}

	public int getCu_identify_basis() {
		return cu_identify_basis;
	}

	public void setCu_identify_basis(int cu_identify_basis) {
		this.cu_identify_basis = cu_identify_basis;
	}

	public Byte getIs_risk_wgt_pcnt_tx() {
		return is_risk_wgt_pcnt_tx;
	}

	public void setIs_risk_wgt_pcnt_tx(Byte is_risk_wgt_pcnt_tx) {
		this.is_risk_wgt_pcnt_tx = is_risk_wgt_pcnt_tx;
	}

	public Byte getIs_risk_wgt_pcnt_txa() {
		return is_risk_wgt_pcnt_txa;
	}

	public void setIs_risk_wgt_pcnt_txa(Byte is_risk_wgt_pcnt_txa) {
		this.is_risk_wgt_pcnt_txa = is_risk_wgt_pcnt_txa;
	}

	public Byte getIs_risk_wgt_pcnt_pb() {
		return is_risk_wgt_pcnt_pb;
	}

	public void setIs_risk_wgt_pcnt_pb(Byte is_risk_wgt_pcnt_pb) {
		this.is_risk_wgt_pcnt_pb = is_risk_wgt_pcnt_pb;
	}

	public Byte getIs_risk_wgt_pcnt_pba() {
		return is_risk_wgt_pcnt_pba;
	}

	public void setIs_risk_wgt_pcnt_pba(Byte is_risk_wgt_pcnt_pba) {
		this.is_risk_wgt_pcnt_pba = is_risk_wgt_pcnt_pba;
	}

	public Byte getIs_risk_wgt_pcnt_dt() {
		return is_risk_wgt_pcnt_dt;
	}

	public void setIs_risk_wgt_pcnt_dt(Byte is_risk_wgt_pcnt_dt) {
		this.is_risk_wgt_pcnt_dt = is_risk_wgt_pcnt_dt;
	}

	public Byte getIs_risk_wgt_pcnt_dta() {
		return is_risk_wgt_pcnt_dta;
	}

	public void setIs_risk_wgt_pcnt_dta(Byte is_risk_wgt_pcnt_dta) {
		this.is_risk_wgt_pcnt_dta = is_risk_wgt_pcnt_dta;
	}

	public int getSystem_seq_no() {
		return system_seq_no;
	}

	public void setSystem_seq_no(int system_seq_no) {
		this.system_seq_no = system_seq_no;
	}

	
	
	public Byte getIs_allow_br_lmt() {
		return is_allow_br_lmt;
	}

	public void setIs_allow_br_lmt(Byte is_allow_br_lmt) {
		this.is_allow_br_lmt = is_allow_br_lmt;
	}

	public int getStatus() {
		return (int)EnmSysStatus.Entered.getStatusId();
	}

	public void setStatus(int status) {
		//this.status = status;
	}
	
	

	public Long getMaxTenor() {
		return maxTenor;
	}

	public void setMaxTenor(Long maxTenor) {
		this.maxTenor = maxTenor;
	}

	public BigDecimal getMaxTenorAmtForCtry() {
		return MaxTenorAmtForCtry;
	}

	public void setMaxTenorAmtForCtry(BigDecimal maxTenorAmtForCtry) {
		MaxTenorAmtForCtry = maxTenorAmtForCtry;
	}

	public BigDecimal getMaxTenorAmtForCust() {
		return MaxTenorAmtForCust;
	}

	public void setMaxTenorAmtForCust(BigDecimal maxTenorAmtForCust) {
		MaxTenorAmtForCust = maxTenorAmtForCust;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((MaxTenorAmtForCtry == null) ? 0 : MaxTenorAmtForCtry.hashCode());
		result = prime * result + ((MaxTenorAmtForCust == null) ? 0 : MaxTenorAmtForCust.hashCode());
		result = prime * result + cu_identify_basis;
		result = prime * result + def_oe_tnr_days;
		result = prime * result + ((is_allow_br_lmt == null) ? 0 : is_allow_br_lmt.hashCode());
		result = prime * result + ((is_block_prnt_off_lmt == null) ? 0 : is_block_prnt_off_lmt.hashCode());
		result = prime * result + ((is_chk_prnt_off_lmt == null) ? 0 : is_chk_prnt_off_lmt.hashCode());
		result = prime * result + ((is_commt_lmt_enbl == null) ? 0 : is_commt_lmt_enbl.hashCode());
		result = prime * result + ((is_enbl_lcl_forgn == null) ? 0 : is_enbl_lcl_forgn.hashCode());
		result = prime * result + ((is_lnk_dist_saf == null) ? 0 : is_lnk_dist_saf.hashCode());
		result = prime * result + ((is_lnk_guar_saf == null) ? 0 : is_lnk_guar_saf.hashCode());
		result = prime * result + ((is_mdl_enbl == null) ? 0 : is_mdl_enbl.hashCode());
		result = prime * result + ((is_oe_lmt_enbl == null) ? 0 : is_oe_lmt_enbl.hashCode());
		result = prime * result + ((is_reserve_enbl == null) ? 0 : is_reserve_enbl.hashCode());
		result = prime * result + ((is_risk_wgt_pcnt_dt == null) ? 0 : is_risk_wgt_pcnt_dt.hashCode());
		result = prime * result + ((is_risk_wgt_pcnt_dta == null) ? 0 : is_risk_wgt_pcnt_dta.hashCode());
		result = prime * result + ((is_risk_wgt_pcnt_pb == null) ? 0 : is_risk_wgt_pcnt_pb.hashCode());
		result = prime * result + ((is_risk_wgt_pcnt_pba == null) ? 0 : is_risk_wgt_pcnt_pba.hashCode());
		result = prime * result + ((is_risk_wgt_pcnt_tx == null) ? 0 : is_risk_wgt_pcnt_tx.hashCode());
		result = prime * result + ((is_risk_wgt_pcnt_txa == null) ? 0 : is_risk_wgt_pcnt_txa.hashCode());
		result = prime * result + ((is_saf_enbl == null) ? 0 : is_saf_enbl.hashCode());
		result = prime * result + ((is_temp_lmt_enbl == null) ? 0 : is_temp_lmt_enbl.hashCode());
		result = prime * result + ((is_uw_lmt_enbl == null) ? 0 : is_uw_lmt_enbl.hashCode());
		result = prime * result + ((maxTenor == null) ? 0 : maxTenor.hashCode());
		result = prime * result + ((saf_lmt_tnr == null) ? 0 : saf_lmt_tnr.hashCode());
		result = prime * result + ((saf_lmt_tnr_rule == null) ? 0 : saf_lmt_tnr_rule.hashCode());
		result = prime * result + status;
		result = prime * result + (int) (sysSeq ^ (sysSeq >>> 32));
		result = prime * result + system_seq_no;
		result = prime * result + ((tnr_calc_rule == null) ? 0 : tnr_calc_rule.hashCode());
		result = prime * result + tnr_month_days;
		result = prime * result + tnr_year_days;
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
		LimitParamsModel other = (LimitParamsModel) obj;
		if (MaxTenorAmtForCtry == null) {
			if (other.MaxTenorAmtForCtry != null)
				return false;
		} else if (!MaxTenorAmtForCtry.equals(other.MaxTenorAmtForCtry))
			return false;
		if (MaxTenorAmtForCust == null) {
			if (other.MaxTenorAmtForCust != null)
				return false;
		} else if (!MaxTenorAmtForCust.equals(other.MaxTenorAmtForCust))
			return false;
		if (cu_identify_basis != other.cu_identify_basis)
			return false;
		if (def_oe_tnr_days != other.def_oe_tnr_days)
			return false;
		if (is_allow_br_lmt == null) {
			if (other.is_allow_br_lmt != null)
				return false;
		} else if (!is_allow_br_lmt.equals(other.is_allow_br_lmt))
			return false;
		if (is_block_prnt_off_lmt == null) {
			if (other.is_block_prnt_off_lmt != null)
				return false;
		} else if (!is_block_prnt_off_lmt.equals(other.is_block_prnt_off_lmt))
			return false;
		if (is_chk_prnt_off_lmt == null) {
			if (other.is_chk_prnt_off_lmt != null)
				return false;
		} else if (!is_chk_prnt_off_lmt.equals(other.is_chk_prnt_off_lmt))
			return false;
		if (is_commt_lmt_enbl == null) {
			if (other.is_commt_lmt_enbl != null)
				return false;
		} else if (!is_commt_lmt_enbl.equals(other.is_commt_lmt_enbl))
			return false;
		if (is_enbl_lcl_forgn == null) {
			if (other.is_enbl_lcl_forgn != null)
				return false;
		} else if (!is_enbl_lcl_forgn.equals(other.is_enbl_lcl_forgn))
			return false;
		if (is_lnk_dist_saf == null) {
			if (other.is_lnk_dist_saf != null)
				return false;
		} else if (!is_lnk_dist_saf.equals(other.is_lnk_dist_saf))
			return false;
		if (is_lnk_guar_saf == null) {
			if (other.is_lnk_guar_saf != null)
				return false;
		} else if (!is_lnk_guar_saf.equals(other.is_lnk_guar_saf))
			return false;
		if (is_mdl_enbl == null) {
			if (other.is_mdl_enbl != null)
				return false;
		} else if (!is_mdl_enbl.equals(other.is_mdl_enbl))
			return false;
		if (is_oe_lmt_enbl == null) {
			if (other.is_oe_lmt_enbl != null)
				return false;
		} else if (!is_oe_lmt_enbl.equals(other.is_oe_lmt_enbl))
			return false;
		if (is_reserve_enbl == null) {
			if (other.is_reserve_enbl != null)
				return false;
		} else if (!is_reserve_enbl.equals(other.is_reserve_enbl))
			return false;
		if (is_risk_wgt_pcnt_dt == null) {
			if (other.is_risk_wgt_pcnt_dt != null)
				return false;
		} else if (!is_risk_wgt_pcnt_dt.equals(other.is_risk_wgt_pcnt_dt))
			return false;
		if (is_risk_wgt_pcnt_dta == null) {
			if (other.is_risk_wgt_pcnt_dta != null)
				return false;
		} else if (!is_risk_wgt_pcnt_dta.equals(other.is_risk_wgt_pcnt_dta))
			return false;
		if (is_risk_wgt_pcnt_pb == null) {
			if (other.is_risk_wgt_pcnt_pb != null)
				return false;
		} else if (!is_risk_wgt_pcnt_pb.equals(other.is_risk_wgt_pcnt_pb))
			return false;
		if (is_risk_wgt_pcnt_pba == null) {
			if (other.is_risk_wgt_pcnt_pba != null)
				return false;
		} else if (!is_risk_wgt_pcnt_pba.equals(other.is_risk_wgt_pcnt_pba))
			return false;
		if (is_risk_wgt_pcnt_tx == null) {
			if (other.is_risk_wgt_pcnt_tx != null)
				return false;
		} else if (!is_risk_wgt_pcnt_tx.equals(other.is_risk_wgt_pcnt_tx))
			return false;
		if (is_risk_wgt_pcnt_txa == null) {
			if (other.is_risk_wgt_pcnt_txa != null)
				return false;
		} else if (!is_risk_wgt_pcnt_txa.equals(other.is_risk_wgt_pcnt_txa))
			return false;
		if (is_saf_enbl == null) {
			if (other.is_saf_enbl != null)
				return false;
		} else if (!is_saf_enbl.equals(other.is_saf_enbl))
			return false;
		if (is_temp_lmt_enbl == null) {
			if (other.is_temp_lmt_enbl != null)
				return false;
		} else if (!is_temp_lmt_enbl.equals(other.is_temp_lmt_enbl))
			return false;
		if (is_uw_lmt_enbl == null) {
			if (other.is_uw_lmt_enbl != null)
				return false;
		} else if (!is_uw_lmt_enbl.equals(other.is_uw_lmt_enbl))
			return false;
		if (maxTenor == null) {
			if (other.maxTenor != null)
				return false;
		} else if (!maxTenor.equals(other.maxTenor))
			return false;
		if (saf_lmt_tnr == null) {
			if (other.saf_lmt_tnr != null)
				return false;
		} else if (!saf_lmt_tnr.equals(other.saf_lmt_tnr))
			return false;
		if (saf_lmt_tnr_rule == null) {
			if (other.saf_lmt_tnr_rule != null)
				return false;
		} else if (!saf_lmt_tnr_rule.equals(other.saf_lmt_tnr_rule))
			return false;
		if (status != other.status)
			return false;
		if (sysSeq != other.sysSeq)
			return false;
		if (system_seq_no != other.system_seq_no)
			return false;
		if (tnr_calc_rule == null) {
			if (other.tnr_calc_rule != null)
				return false;
		} else if (!tnr_calc_rule.equals(other.tnr_calc_rule))
			return false;
		if (tnr_month_days != other.tnr_month_days)
			return false;
		if (tnr_year_days != other.tnr_year_days)
			return false;
		return true;
	}

	

	
	
	
	
}
