import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';

import { NgRedux } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';

import { Autoapproval } from '../autoapproval';
import { DialogService } from '../../../../common/services/dialog.service';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { DetailComponent } from '../../../../common/components/CoreScripts/detail.component';

@Component({
  selector: 'corr-autoapproval-detail',
  templateUrl: './autoapproval-detail.component.html',
  styleUrls: []
})
export class AutoapprovalDetailComponent extends DetailComponent<Autoapproval>
  implements OnInit {
  AutoApprovalTypeList: any;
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
    this.gObjName = 'Autoapproval';
  }

  ngOnInit() {
    this.AutoApprovalTypeList = this.getAutoApprovalTypeList();
    this.initializeDataSet();
    this.getDetail();
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of Lgd object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      rulModAppSysSeq: [
        this.gDetailDS.rulModAppSysSeq || 3,
        Validators.required
      ],
      autoApprovalRuleCode: [
        this.gDetailDS.autoApprovalRuleCode || '',
        [Validators.required, Validators.maxLength(16)]
      ],
      autoApprovalRuleDescr: [
        this.gDetailDS.autoApprovalRuleDescr || '',
        [Validators.required, Validators.maxLength(35)]
      ],
      status: [this.gDetailDS.status || ''],
      versionNo: [this.gDetailDS.versionNo || ''],

      statusDescr: [
        (this.gDetailDS && this.gDetailDS.statusDescr
          ? this.gDetailDS.statusDescr
          : null) || ''
      ],
      priority: [this.gDetailDS.priority || 0],
      whereClause: [this.gDetailDS.whereClause || ''],
      whereClauseDescr: [this.gDetailDS.whereClauseDescr || ''],
      ruleModeAppName: [this.gDetailDS.ruleModeAppName || ''],
      conditionSetOperator: [this.gActionDS.conditionSetOperator || 'AND']
    });
  };

  getAutoApprovalTypeList = (): any => {
    return [
      { id: 3, val: 'Transaction' },
      { id: 37, val: 'Participation Bought' }
    ];
  };
}
