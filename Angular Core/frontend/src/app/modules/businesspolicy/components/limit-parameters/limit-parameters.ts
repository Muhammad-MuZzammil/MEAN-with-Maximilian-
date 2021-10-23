export interface LimitParameters {
    sysSeq: number;
    
    tnr_calc_rule: string;
    tnr_month_days: number;
    tnr_year_days: number;
    
    is_uw_lmt_enbl: boolean;
    
    is_saf_enbl: boolean;
    saf_lmt_tnr_rule: string;
    saf_lmt_tnr: string;
    is_lnk_dist_saf: boolean;
    is_lnk_guar_saf: boolean;

    is_mdl_enbl: boolean;
    is_reserve_enbl: boolean;
    is_commt_lmt_enbl: boolean;
    is_temp_lmt_enbl: boolean;

    is_oe_lmt_enbl: boolean;
    def_oe_tnr_days: number;
    
    cu_identify_basis: number;
    is_enbl_lcl_forgn: boolean;
    is_block_prnt_off_lmt: boolean;
    is_chk_prnt_off_lmt: boolean;
    
    is_risk_wgt_pcnt_tx: boolean;
    is_risk_wgt_pcnt_txa: boolean;
    is_risk_wgt_pcnt_pb: boolean;
    is_risk_wgt_pcnt_pba: boolean;
    is_risk_wgt_pcnt_dt: boolean;
    is_risk_wgt_pcnt_dta: boolean;
    
    system_seq_no: number;
    // other parameters will go here.....

  }
  