import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { LimitHierarchy } from '../limit-hierarchy';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators } from '@angular/forms';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { LimitEntityLookupComponent } from '../../limit-entity/limit-entity-lookup/limit-entity-lookup.component';
import { LimittypeLookupComponent } from '../../limittype/limittype-lookup/limittype-lookup.component';

@Component({
  selector: 'corr-limit-hierarchy-detail',
  templateUrl: './limit-hierarchy-detail.component.html'
})
export class LimitHierarchyDetailComponent
  extends DetailComponent<LimitHierarchy>
  implements OnInit, OnDestroy {
  sysTargetFields: any;
  sysTargetControls: any;
  lookupControlsMAp = {};
  lmtTypeTargetControls: any;
  lmtTypeTargetFields: any;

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
    this.gObjName = 'LimitHierarchy';
  }

  ngOnInit() {
    this.sysTargetControls = 'lmtEntitySysSeq,lmtEntityName';
    this.sysTargetFields = 'sysSeq,lmtEntityName';
    this.lookupControlsMAp['lmtEntityLookup'] = [
      this.sysTargetControls,
      this.sysTargetFields
    ];

    this.lmtTypeTargetControls = 'lmtTypeSysSeq,lmtTypeName';
    this.lmtTypeTargetFields = 'sysSeq,lmtTypeName';
    this.lookupControlsMAp['lmttypeLookup'] = [
      this.lmtTypeTargetControls,
      this.lmtTypeTargetFields
    ];
    this.getDetail();

    this.lookupComponents = [
      new ComponentItem('lmtEntityLookup', LimitEntityLookupComponent, {
        lookupUrl: '/limitentity',
        targetControls: this.sysTargetControls,
        targetFields: this.sysTargetFields
      }),
      new ComponentItem('lmttypeLookup', LimittypeLookupComponent, {
        lookupUrl: '/limittype',
        targetControls: this.lmtTypeTargetControls,
        targetFields: this.lmtTypeTargetFields
      })
    ];
    this.initializeDataSet();
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      lmtTypeSysSeq: [this.gDetailDS.lmtTypeSysSeq || ''],
      lmtTypeName: [this.gDetailDS.lmtTypeName || '', Validators.required],
      lmtHrchyOrder: [this.gDetailDS.lmtHrchyOrder || '', Validators.required],
      lmtEntitySysSeq: [this.gDetailDS.lmtEntitySysSeq || ''],
      lmtEntityName: [this.gDetailDS.lmtEntityName || '', Validators.required]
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
