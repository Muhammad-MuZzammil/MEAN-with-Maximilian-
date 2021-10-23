import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { Dealtype } from '../dealtype';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { SystemLookupComponent } from '../../system/system-lookup/system-lookup.component';
import { FormBuilder, Validators } from '@angular/forms';

@Component({
  selector: 'corr-dealtype-detail',
  templateUrl: './dealtype-detail.component.html',
  styleUrls: []
})
export class DealtypeDetailComponent extends DetailComponent<Dealtype>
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
    this.gObjName = 'Dealtype';
  }

  ngOnInit() {
    this.sysTargetControls = 'systemSysSeq,systemName';
    this.sysTargetFields = 'sysSeq,systemName';
    this.lookupControlsMAp['sysSystemLookup'] = [
      this.sysTargetControls,
      this.sysTargetFields
    ];
    this.getDetail();
    this.initializeDataSet();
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
      systemSysSeq: [this.gDetailDS.systemSysSeq || ''],
      dealTypeCode: [this.gDetailDS.dealTypeCode || '', [Validators.required]],
      dealTypeName: [this.gDetailDS.dealTypeName || '', Validators.required],
      systemName: [this.gDetailDS.systemName || '', Validators.required]
    });
  };
}
