import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { System } from '../system';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators } from '@angular/forms';

@Component({
  selector: 'corr-system-detail',
  templateUrl: './system-detail.component.html',
  styleUrls: []
})
export class SystemDetailComponent extends DetailComponent<System>
  implements OnInit, OnDestroy {
  sysTargetControls: any;
  sysTargetFields: any;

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

    this.gObjName = 'System';
  }

  ngOnInit() {
    this.sysTargetControls = 'sysSeq,systemCode,systemName';
    this.sysTargetFields = 'sysSeq,systemCode,systemName';
    this.gDetailDS.versionNo = 0;
    this.getDetail();
    this.initializeDataSet();
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      systemCode: [ this.gDetailDS.systemCode || '', Validators.required],
      systemName: [this.gDetailDS.systemName || '', Validators.required],
      versionNo: [this.gDetailDS.versionNo || 0],
      
    });
  };

  /*create = () => {
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    this.gDetailDS = new Object() as System;
    this.gDetailDS.versionNo = 0;
  }; */
}
