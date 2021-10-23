import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DealActor } from '../deal-actor';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators } from '@angular/forms';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { DealtypeLookupComponent } from '../../dealtype/dealtype-lookup/dealtype-lookup.component';
import { ActortypeLookupComponent } from '../../actortype/actortype-lookup/actortype-lookup.component';

@Component({
  selector: 'corr-deal-actor-detail',
  templateUrl: './deal-actor-detail.component.html',
  styleUrls: []
})
export class DealActorDetailComponent extends DetailComponent<DealActor>
  implements OnInit, OnDestroy {
  dealTypeTargetFields: any;
  dealTypeTargetControls: any;
  lookupControlsMAp = {};
  actorTypeTargetFields: any;
  actorTypeTargetControls: any;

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
    this.gObjName = 'DealActor';
  }

  ngOnInit() {
    this.dealTypeTargetControls = 'dealTypeSysSeq,dealTypeName';
    this.dealTypeTargetFields = 'sysSeq,dealTypeName';
    this.lookupControlsMAp['dealTypeLookup'] = [
      this.dealTypeTargetControls,
      this.dealTypeTargetFields
    ];
    this.actorTypeTargetControls = 'actorTypeSysSeq,actorName';
    this.actorTypeTargetFields = 'sysSeq,actorName';
    this.lookupControlsMAp['actorTypeLookup'] = [
      this.actorTypeTargetControls,
      this.actorTypeTargetFields
    ];

    this.getDetail();
    this.initializeDataSet();

    this.lookupComponents = [
      new ComponentItem('dealTypeLookup', DealtypeLookupComponent, {
        lookupUrl: '/dealtype',
        targetControls: this.dealTypeTargetControls,
        targetFields: this.dealTypeTargetFields
      }),
      new ComponentItem('actorTypeLookup', ActortypeLookupComponent, {
        lookupUrl: '/actortype',
        targetControls: this.actorTypeTargetControls,
        targetFields: this.actorTypeTargetFields
      })
    ];
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      dealTypeSysSeq: [this.gDetailDS.dealTypeSysSeq || ''],
      actorTypeSysSeq: [this.gDetailDS.actorTypeSysSeq || ''],
      dealTypeName: [this.gDetailDS.dealTypeName || '', Validators.required],
      actorName: [this.gDetailDS.actorName || '', Validators.required],
      isMandatory: [this.gDetailDS.isMandatory || 0],
      isBlockLimit: [this.gDetailDS.isBlockLimit || 0]
    });
  };

  onSubmit(e) {
    this.submitted = true;

    if (this.gDetailForm.invalid) {
      return;
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    this.gDetailDS = this.gDetailForm.value;
    this.gDetailDS.isMandatory = this.gDetailDS.isMandatory ? 1 : 0;
    this.gDetailDS.isBlockLimit = this.gDetailDS.isBlockLimit ? 1 : 0;
    if (e === 'save') {
      this.save();
    } else {
      this.update();
    }
    this.submitted = false;
  }

  setIsMandatory = (e): void => {
    this.gDetailDS.isMandatory = e.value ? 1 : 0;
  };

  setIsBlockLimit = (e): void => {
    this.gDetailDS.isBlockLimit = e.value ? 1 : 0;
    ////commentRemoved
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
