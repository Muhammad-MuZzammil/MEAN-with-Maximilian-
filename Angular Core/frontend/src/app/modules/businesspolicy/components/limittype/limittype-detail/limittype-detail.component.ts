import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { LimitType } from '../limittype';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { FormBuilder, Validators } from '@angular/forms';
import { SystemLookupComponent } from '../../system/system-lookup/system-lookup.component';
import { LimitCategoryLookupComponent } from '../../limit-category/limit-category-lookup/limit-category-lookup.component';

@Component({
  selector: 'corr-limittype-detail',
  templateUrl: './limittype-detail.component.html'
})
export class LimittypeDetailComponent extends DetailComponent<LimitType>
  implements OnInit, OnDestroy {
  id: number;
  sysTargetFields: any;
  sysTargetControls: any;
  lookupControlsMAp = {};
  lmtCatTargetFields: any;
  lmtCatTargetControls: any;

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
    this.gObjName = 'Limit Type';
  }

  ngOnInit() {
    this.getDetail();
    // this.gActionDS = this.getSelectActions();

    //this.SystemName = this.getSystemName();
    this.sysTargetControls = 'systemSysSeq,systemName';
    this.sysTargetFields = 'sysSeq,systemName';
    this.lookupControlsMAp['sysSystemLookup'] = [
      this.sysTargetControls,
      this.sysTargetFields
    ];
    this.lmtCatTargetControls = 'sysSeq,lmtCategoryName';
    this.lmtCatTargetFields = 'lmttCatSysSeq,lmtCategoryName';
    this.lookupControlsMAp['lmtCategoryLookup'] = [
      this.lmtCatTargetControls,
      this.lmtCatTargetFields
    ];

    this.lookupComponents = [
      new ComponentItem('sysSystemLookup', SystemLookupComponent, {
        lookupUrl: '/system',
        targetControls: this.sysTargetControls,
        targetFields: this.sysTargetFields
      }),
      new ComponentItem('lmtCategoryLookup', LimitCategoryLookupComponent, {
        lookupUrl: '/limitcategory',
        targetControls: this.lmtCatTargetControls,
        targetFields: this.lmtCatTargetFields
      })
    ];
    this.initializeDataSet();
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      lmtTypeCode: [this.gDetailDS.lmtTypeCode || '', Validators.required],
      lmtTypeName: [this.gDetailDS.lmtTypeName || '', Validators.required],
      systemSysSeq: [this.gDetailDS.systemSysSeq || ''],
      systemName: [this.gDetailDS.systemName || '', Validators.required],
      lmttCatSysSeq: [this.gDetailDS.lmttCatSysSeq || ''],
      lmtCategoryName: [this.gDetailDS.lmtCategoryName || ''],
      isCummLmtSturct: [this.gDetailDS.isCummLmtSturct || 0],
      isThershldEnbl: [this.gDetailDS.isThershldEnbl || 0],
      exposurFormulaSysSeq: [this.gDetailDS.exposurFormulaSysSeq || ''],
      isAllowTenor: [this.gDetailDS.isAllowTenor || 0],
      isGrossLmt: [this.gDetailDS.isGrossLmt || 0],
      isMandstoryLmt: [this.gDetailDS.isMandstoryLmt || 0],
      thersholdPercent: [this.gDetailDS.thersholdPercent || 0],
      isAllowAutoCreateLmt: [this.gDetailDS.isAllowAutoCreateLmt || 0],
      riskweightingPercent: [this.gDetailDS.riskweightingPercent || 0],
      tenorManualDef: [this.gDetailDS.tenorManualDef || 0],
      isLocalExp: [this.gDetailDS.isLocalExp || 0],
      isAllowLmtSharing: [this.gDetailDS.isAllowLmtSharing || 0],
      isSettlementLmt: [this.gDetailDS.isSettlementLmt || 0],
      isAllowExcessChecking: [this.gDetailDS.isAllowExcessChecking || 0],
      isAllowLinkWithSAF: [this.gDetailDS.isAllowLinkWithSAF || 0],
      isAllowMDL: [this.gDetailDS.isAllowMDL || 0]
    });
  };
  /* getLimitCategory = (): any => {
    return [

             { id: 1010, val: 'Country Limit' },
             { id: 1020, val: 'Customer Limit' },
             { id: 1030, val: 'Portfolio Limit' },
             { id: 1040, val: 'Underwriter Limit' },
             { id: 1060, val: 'Both Customer and Country' }
             
           ];
}


create = () => {
  this.store.dispatch<any>(this.commonActions.isNewRecord(true));
  this.gDetailDS =  new Object as LimitType;
  this.gDetailDS.isCummLmtSturct = 0;
  this.gDetailDS.isThershldEnbl = 0;
  this.gDetailDS.isAllowTenor = 0;
  this.gDetailDS.isGrossLmt = 0;
  this.gDetailDS.isMandstoryLmt = 0;
  this.gDetailDS.isAllowAutoCreateLmt = 0;
  this.gDetailDS.tenorManualDef = 0;
  this.gDetailDS.isLocalExp = 0;
  this.gDetailDS.isAllowLmtSharing = 0;
  this.gDetailDS.isSettlementLmt = 0;


  this.gDetailDS.isAllowExcessChecking = 0;
  this.gDetailDS.isAllowLinkWithSAF = 0;
  this.gDetailDS.isAllowMDL = 0;

  this.gDetailDS.isGrossLmt = 0;
  this.gDetailDS.isMandstoryLmt = 0;

}
*/

  setIsCummLmtSturct = (e): void => {
    this.gDetailDS.isCummLmtSturct = e.value ? 1 : 0;
  };
  setIsThershldEnbl = (e): void => {
    this.gDetailDS.isThershldEnbl = e.value ? 1 : 0;
  };
  setIsAllowTenor = (e): void => {
    this.gDetailDS.isAllowTenor = e.value ? 1 : 0;
  };
  setIsGrossLmt = (e): void => {
    this.gDetailDS.isGrossLmt = e.value ? 1 : 0;
  };
  setIsMandstoryLmt = (e): void => {
    this.gDetailDS.isMandstoryLmt = e.value ? 1 : 0;
  };

  setIsAllowAutoCreateLmt = (e): void => {
    this.gDetailDS.isAllowAutoCreateLmt = e.value ? 1 : 0;
  };
  setTenorManualDef = (e): void => {
    this.gDetailDS.tenorManualDef = e.value ? 1 : 0;
  };
  setIsLocalExp = (e): void => {
    this.gDetailDS.isLocalExp = e.value ? 1 : 0;
  };
  setIsAllowLmtSharing = (e): void => {
    this.gDetailDS.isAllowLmtSharing = e.value ? 1 : 0;
  };
  setIsSettlementLmt = (e): void => {
    this.gDetailDS.isSettlementLmt = e.value ? 1 : 0;
  };

  setIsAllowExcessChecking = (e): void => {
    this.gDetailDS.isAllowExcessChecking = e.value ? 1 : 0;
  };

  setIsAllowLinkWithSAF = (e): void => {
    this.gDetailDS.isAllowLinkWithSAF = e.value ? 1 : 0;
  };
  setIsAllowMDL = (e): void => {
    this.gDetailDS.isAllowMDL = e.value ? 1 : 0;
  };
}
