import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  OnChanges
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators } from '@angular/forms';
import { LimitParameters } from '../limit-parameters';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

@Component({
  selector: 'corr-limit-parameters-detail',
  templateUrl: './limit-parameters-detail.component.html'
})
export class LimitParametersDetailComponent
  extends DetailComponent<LimitParameters>
  implements OnInit, OnDestroy {
  textModeValue = 'ALPHA';
  tenorCalRule: any;
  cuIdentifyBasis: any;
  localActions: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dialogService: DialogService,
    private formBuilder: FormBuilder
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.gObjName = 'LimitParameters';
    this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
      // debugger;
      const data = dataoriginal[dataoriginal.length - 1];
      this.gActionDS = this.getSelectActions(data.status);
      this.localActions = this.gActionDS.filter(n => n.prvValue !== -9999);
    });
  }

  ngOnInit() {
    this.route.params.subscribe(params => {
      this.setInputData('sysSeq', 1);
      this.setInputData('actionUrl', '/limitparams');
    });
    this.initializeDataSet();
    this.getDetail();
    this.tenorCalRule = this.getTenorCalRule();
    this.cuIdentifyBasis = this.getCUIdentifyBasis();
    this.disableTenorFields();
    this.set_is_saf_enbl();
    this.set_is_oe_lmt_enbl();
    this.store.dispatch<any>(this.commonActions.resetLoadedDetail());
    this.store.dispatch<any>(this.commonActions.releaseAutoAndParentLocks());
    //  this.removeBackOptionFromActionSelectBox();
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || -1],
      tnr_calc_rule: [this.gDetailDS.tnr_calc_rule || ''],
      tnr_month_days: [
        this.gDetailDS.tnr_month_days || 0,
        [Validators.max(31), Validators.min(30)]
      ],
      tnr_year_days: [
        this.gDetailDS.tnr_year_days || '',
        [Validators.max(365), Validators.min(360)]
      ],
      is_uw_lmt_enbl: [this.gDetailDS.is_uw_lmt_enbl || false],
      is_saf_enbl: [this.gDetailDS.is_saf_enbl || false],
      saf_lmt_tnr_rule: [this.gDetailDS.saf_lmt_tnr_rule || ''],
      saf_lmt_tnr: [this.gDetailDS.saf_lmt_tnr || ''],
      is_lnk_dist_saf: [this.gDetailDS.is_lnk_dist_saf || false],
      is_lnk_guar_saf: [this.gDetailDS.is_lnk_guar_saf || false],
      is_mdl_enbl: [this.gDetailDS.is_mdl_enbl || false],
      is_reserve_enbl: [this.gDetailDS.is_reserve_enbl || false],
      is_commt_lmt_enbl: [this.gDetailDS.is_commt_lmt_enbl || false],
      is_temp_lmt_enbl: [this.gDetailDS.is_temp_lmt_enbl || false],
      is_oe_lmt_enbl: [this.gDetailDS.is_oe_lmt_enbl || false],
      def_oe_tnr_days: [this.gDetailDS.def_oe_tnr_days || ''],
      cu_identify_basis: [this.gDetailDS.cu_identify_basis || 0],
      is_enbl_lcl_forgn: [this.gDetailDS.is_enbl_lcl_forgn || false],
      is_block_prnt_off_lmt: [this.gDetailDS.is_block_prnt_off_lmt || false],
      is_chk_prnt_off_lmt: [this.gDetailDS.is_chk_prnt_off_lmt || false],
      is_risk_wgt_pcnt_tx: [this.gDetailDS.is_risk_wgt_pcnt_tx || false],
      is_risk_wgt_pcnt_txa: [this.gDetailDS.is_risk_wgt_pcnt_txa || false],
      is_risk_wgt_pcnt_pb: [this.gDetailDS.is_risk_wgt_pcnt_pb || false],
      is_risk_wgt_pcnt_pba: [this.gDetailDS.is_risk_wgt_pcnt_pba || false],

      is_risk_wgt_pcnt_dt: [this.gDetailDS.is_risk_wgt_pcnt_dt || false],
      is_risk_wgt_pcnt_dta: [this.gDetailDS.is_risk_wgt_pcnt_dta || false],
      system_seq_no: [this.gDetailDS.system_seq_no || '']
    });
  };

  onSubmit(e) {
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.gDetailDS.is_uw_lmt_enbl = this.gDetailDS.is_uw_lmt_enbl ? 1 : 0;
        this.gDetailDS.is_saf_enbl = this.gDetailDS.is_saf_enbl ? 1 : 0;
        this.gDetailDS.is_lnk_dist_saf = this.gDetailDS.is_lnk_dist_saf ? 1 : 0;
        this.gDetailDS.is_lnk_guar_saf = this.gDetailDS.is_lnk_guar_saf ? 1 : 0;
        this.gDetailDS.is_mdl_enbl = this.gDetailDS.is_mdl_enbl ? 1 : 0;
        this.gDetailDS.is_reserve_enbl = this.gDetailDS.is_reserve_enbl ? 1 : 0;
        this.gDetailDS.is_commt_lmt_enbl = this.gDetailDS.is_commt_lmt_enbl
          ? 1
          : 0;
        this.gDetailDS.is_temp_lmt_enbl = this.gDetailDS.is_temp_lmt_enbl
          ? 1
          : 0;
        this.gDetailDS.is_oe_lmt_enbl = this.gDetailDS.is_oe_lmt_enbl ? 1 : 0;
        this.gDetailDS.is_enbl_lcl_forgn = this.gDetailDS.is_enbl_lcl_forgn
          ? 1
          : 0;
        this.gDetailDS.is_block_prnt_off_lmt = this.gDetailDS
          .is_block_prnt_off_lmt
          ? 1
          : 0;
        this.gDetailDS.is_chk_prnt_off_lmt = this.gDetailDS.is_chk_prnt_off_lmt
          ? 1
          : 0;
        this.gDetailDS.is_risk_wgt_pcnt_tx = this.gDetailDS.is_risk_wgt_pcnt_tx
          ? 1
          : 0;
        this.gDetailDS.is_risk_wgt_pcnt_txa = this.gDetailDS
          .is_risk_wgt_pcnt_txa
          ? 1
          : 0;
        this.gDetailDS.is_risk_wgt_pcnt_pb = this.gDetailDS.is_risk_wgt_pcnt_pb
          ? 1
          : 0;
        this.gDetailDS.is_risk_wgt_pcnt_pba = this.gDetailDS
          .is_risk_wgt_pcnt_pba
          ? 1
          : 0;
        this.gDetailDS.is_risk_wgt_pcnt_dt = this.gDetailDS.is_risk_wgt_pcnt_dt
          ? 1
          : 0;
        this.gDetailDS.is_risk_wgt_pcnt_dta = this.gDetailDS
          .is_risk_wgt_pcnt_dta
          ? 1
          : 0;

        this.update();
        this.submitted = false;
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }
  }

  getTenorCalRule = (): any => {
    return [
      { id: 'EXC', val: 'Explicit' },
      { id: 'CAL', val: 'Calendar' }
    ];
  };

  getCUIdentifyBasis = (): any => {
    return [
      { id: 0, val: 'Country' },
      { id: 1, val: 'Product' }
    ];
  };

  disableTenorFields = () => {
    this.gDetailForm.controls['tnr_month_days'].enable();
    this.gDetailForm.controls['tnr_year_days'].enable();
    if (
      String(this.gDetailForm.controls['tnr_calc_rule'].value).toUpperCase() ===
      'CAL'
    ) {
      this.gDetailForm.controls['tnr_month_days'].disable();
      this.gDetailForm.controls['tnr_year_days'].disable();
    }
  };

  set_is_saf_enbl = (): void => {
    ////commentRemoved
    this.gDetailForm.controls['saf_lmt_tnr'].enable();
    this.gDetailForm.controls['is_lnk_dist_saf'].enable();
    this.gDetailForm.controls['is_lnk_guar_saf'].enable();
    //commentRemoved(this.gDetailForm.controls['is_saf_enbl'].value);

    if (this.gDetailForm.controls['is_saf_enbl'].value === false) {
      ////commentRemoved
      this.gDetailForm.controls['is_lnk_dist_saf'].setValue(false);
      this.gDetailForm.controls['is_lnk_guar_saf'].setValue(false);
      this.gDetailForm.controls['saf_lmt_tnr'].setValue(null);

      this.gDetailForm.controls['saf_lmt_tnr'].disable();
      this.gDetailForm.controls['is_lnk_dist_saf'].disable();
      this.gDetailForm.controls['is_lnk_guar_saf'].disable();
    }
  };

  set_is_oe_lmt_enbl = (): void => {
    ////commentRemoved
    this.gDetailForm.controls['def_oe_tnr_days'].enable();

    if (this.gDetailForm.controls['is_oe_lmt_enbl'].value === false) {
      this.gDetailForm.controls['def_oe_tnr_days'].setValue(0);
      this.gDetailForm.controls['def_oe_tnr_days'].disable();
    }
  };
}
