import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { LimitEntity } from '../limit-entity';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators } from '@angular/forms';

@Component({
  selector: 'corr-limit-entity-detail',
  templateUrl: './limit-entity-detail.component.html',
  styleUrls: []
})
export class LimitEntityDetailComponent extends DetailComponent<LimitEntity>
  implements OnInit, OnDestroy {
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
    this.gObjName = 'LimitEntity';
  }

  ngOnInit() {
    this.getDetail();
    this.initializeDataSet();
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      lmtEntityCode: [this.gDetailDS.lmtEntityCode || '', Validators.required],
      lmtEntityName: [this.gDetailDS.lmtEntityName || '', Validators.required],
      lmtEntityLookupId: [
        this.gDetailDS.lmtEntityLookupId || '',
        Validators.required
      ]
    });
  };
}
