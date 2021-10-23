import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { LimitCategory } from '../limit-category';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators } from '@angular/forms';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { SystemLookupComponent } from '../../system/system-lookup/system-lookup.component';

@Component({
  selector: 'corr-limit-category-detail',
  templateUrl: './limit-category-detail.component.html',
  styleUrls: []
})
export class LimitCategoryDetailComponent extends DetailComponent<LimitCategory>
  implements OnInit, OnDestroy {
  sysTargetFields: any;
  sysTargetControls: any;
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
    this.gObjName = 'LimitCategory';
  }

  ngOnInit() {
    this.getDetail();
    this.initializeDataSet();
    this.sysTargetControls = 'systemSysSeq,systemName';
    this.sysTargetFields = 'sysSeq,systemName';
    this.lookupControlsMAp['sysSystemLookup'] = [
      this.sysTargetControls,
      this.sysTargetFields
    ];
    this.lookupComponents = [
      new ComponentItem('sysSystemLookup', SystemLookupComponent, {
        lookupUrl: '/system',
        targetControls: this.sysTargetControls,
        targetFields: this.sysTargetFields
      })
    ];
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      lmtCategoryCode: [
        this.gDetailDS.lmtCategoryCode || '',
        Validators.required
      ],
      lmtCategoryName: [
        this.gDetailDS.lmtCategoryName || '',
        Validators.required
      ],
      systemSysSeq: [this.gDetailDS.systemSysSeq || ''],
      systemName: [this.gDetailDS.systemName || '', Validators.required]
    });
  };

  /*
create = () => {
  this.store.dispatch<any>(this.commonActions.isNewRecord(true));
  this.gDetailDS =  new Object as DealActor;
  this.gDetailDS.isMandatory = 0;
  this.gDetailDS.isBlockLimit = 0;
}
*/
}
