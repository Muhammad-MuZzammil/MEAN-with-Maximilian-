import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DcricrRule } from '../dcricr-rule';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators } from '@angular/forms';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { SystemLookupComponent } from '../../system/system-lookup/system-lookup.component';

@Component({
  selector: 'corr-dcricr-rule-detail',
  templateUrl: './dcricr-rule-detail.component.html'
})
export class DcricrRuleDetailComponent extends DetailComponent<DcricrRule>
  implements OnInit, OnDestroy {
  id: number;
  dcricrRuleType: any;
  dcrDS: any;
  icrDS: any;
  icr2DS: any;
  corpDcrDS: any;
  coprIcrDS: any;
  coprIcr2DS: any;
  lookupControlsMAp = {};
  sysTargetFields: any;
  sysTargetControls: any;

  textModeValue = 'ALPHA';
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
    this.gObjName = 'DcricrRule';
  }

  ngOnInit() {
    this.sysTargetControls = 'systemSysSeq,systemName';
    this.sysTargetFields = 'sysSeq,systemName';
    this.lookupControlsMAp['sysSystemLookup'] = [
      this.sysTargetControls,
      this.sysTargetFields
    ];
    this.getDetail();
    this.lookupComponents = [
      new ComponentItem('sysSystemLookup', SystemLookupComponent, {
        lookupUrl: '/system',
        targetControls: this.sysTargetControls,
        targetFields: this.sysTargetFields
      })
    ];

    this.dcricrRuleType = this.getDcrIcrRuleType();
    this.dcrDS = this.getDCR();
    this.icrDS = this.getICR();
    this.icr2DS = this.getICR2();
    this.corpDcrDS = this.getCorpDCR();
    this.coprIcrDS = this.getCorpICR();
    this.coprIcr2DS = this.getCorpICR2();

    this.initializeDataSet();
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      ruleType: [this.gDetailDS.ruleType || '', Validators.required],
      DCR: [this.gDetailDS.dcr || '', Validators.required],
      ICR: [this.gDetailDS.icr || '', Validators.required],
      ICR2: [this.gDetailDS.icr2 || '', Validators.required],
      systemSysSeq: [this.gDetailDS.systemSysSeq || ''],
      systemName: [this.gDetailDS.systemName || '', Validators.required],
      CORPDCR: [this.gDetailDS.corpdcr || '', Validators.required],
      CORPICR: [this.gDetailDS.corpicr || '', Validators.required],
      CORPICR2: [this.gDetailDS.corpicr2 || '', Validators.required]
    });
  };

  getDCR = (): any => {
    return [
      { id: 1, val: 'Counter Party Country' },
      { id: 2, val: 'Customer Country' },
      { id: 3, val: 'Parent Office Country' }
    ];
  };

  getICR = (): any => {
    return [
      { id: 1, val: 'Counter Party Country' },
      { id: 2, val: 'Customer Country' },
      { id: 3, val: 'Parent Office Country' }
    ];
  };

  getICR2 = (): any => {
    return [
      { id: 1, val: 'Counter Party Country' },
      { id: 2, val: 'Customer Country' },
      { id: 3, val: 'Parent Office Country' }
    ];
  };

  getCorpDCR = (): any => {
    return [
      { id: 1, val: 'Corporate Counter Party Country' },
      { id: 2, val: 'Corporate Customer Country' },
      { id: 3, val: 'Corporate Parent Office Country' }
    ];
  };

  getCorpICR = (): any => {
    return [
      { id: 1, val: 'Corporate Counter Party Country' },
      { id: 2, val: 'Corporate Customer Country' },
      { id: 3, val: 'Corporate Parent Office Country' }
    ];
  };

  getCorpICR2 = (): any => {
    return [
      { id: 1, val: 'Corporate Counter Party Country' },
      { id: 2, val: 'Corporate Customer Country' },
      { id: 3, val: 'Corporate Parent Office Country' }
    ];
  };
  getDcrIcrRuleType = (): any => {
    return [{ id: 1, val: 'Location based' }, { id: 2, val: 'UCR Based' }];
  };
}
