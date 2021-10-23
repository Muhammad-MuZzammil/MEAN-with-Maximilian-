import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { Actortype } from '../actortype';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { SystemLookupComponent } from '../../system/system-lookup/system-lookup.component';
import { FormBuilder, Validators } from '@angular/forms';
import { LimitCategoryLookupComponent } from '../../limit-category/limit-category-lookup/limit-category-lookup.component';

@Component({
  selector: 'corr-actortype-detail',
  templateUrl: './actortype-detail.component.html',
  styleUrls: []
})
export class ActortypeDetailComponent extends DetailComponent<Actortype>
  implements OnInit, OnDestroy {
  sysTargetFields: any;
  sysTargetControls: any;
  lmtCatTargetFields: any;
  lmtCatTargetControls: any;
  lookupControlsMAp = {};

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
    this.gObjName = 'Actortype';
  }

  ngOnInit() {
    this.sysTargetControls = 'systemSysSeq,systemName';
    this.sysTargetFields = 'sysSeq,systemName';
    this.lookupControlsMAp['sysSystemLookup'] = [
      this.sysTargetControls,
      this.sysTargetFields
    ];
    this.lmtCatTargetControls = 'lmtCategorySysSeq,lmtCategoryName';
    this.lmtCatTargetFields = 'sysSeq,lmtCategoryName';
    this.lookupControlsMAp['lmtCatLookup'] = [
      this.lmtCatTargetControls,
      this.lmtCatTargetFields
    ];

    this.getDetail();
    this.lookupComponents = [
      new ComponentItem('sysSystemLookup', SystemLookupComponent, {
        lookupUrl: '/system',
        targetControls: this.sysTargetControls,
        targetFields: this.sysTargetFields
      }),
      new ComponentItem('lmtCatLookup', LimitCategoryLookupComponent, {
        lookupUrl: '/limitcategory',
        targetControls: this.lmtCatTargetControls,
        targetFields: this.lmtCatTargetFields
      })
    ];

    this.initializeDataSet();
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || 0],
      actorCode: [this.gDetailDS.actorCode || '', Validators.required],
      actorName: [this.gDetailDS.actorName || '', Validators.required],
      systemSysSeq: [this.gDetailDS.systemSysSeq || ''],
      lmtCategorySysSeq: [this.gDetailDS.lmtCategorySysSeq || ''],
      lmtCategoryName: [
        this.gDetailDS.lmtCategoryName || '',
        Validators.required
      ],
      systemName: [this.gDetailDS.systemName || '', Validators.required]
    });
  };
}
