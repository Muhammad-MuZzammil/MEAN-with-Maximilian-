import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe, DatePipe } from '@angular/common';
import { store } from '@angular/core/src/render3';
import { AutoApprovalAudit } from './auto-approval-audit';
import { DataService } from 'app/appstore/data.service';
import { HttpErrorResponse } from '@angular/common/http';
import { FormGroup, FormBuilder } from '@angular/forms';

@Component({
  selector: 'corr-auto-approval-audit',
  templateUrl: './auto-approval-audit.component.html',
  styleUrls: ['./auto-approval-audit.component.scss'],
  providers: [DatePipe]
})
export class AutoApprovalAuditComponent extends CoreComponent
  implements OnInit {
  dynamicLookupVisibleCond: boolean;

  inputLookupData$;

  lookupTitle: any;
  lookupDS: any;

  gautoAppAudtDetailForm: FormGroup;
  gautoAppAudtDetailDS;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public route: ActivatedRoute,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe,
    private dataService: DataService,
    private formBuilder: FormBuilder,
    private datePipe: DatePipe
  ) {
    super(store, router, activatedRoute, commonActions);
    this.OnInitCond();
  }

  OnInitCond = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  closePopupCond() {
    ////commentRemoved
    this.store.dispatch<any>(this.commonActions.hideLookupCond());
  }

  ngOnInit() {
    ////commentRemoved
    this.lookupTitle = 'Auto Approval Audit';
    this.gautoAppAudtDetailDS = new Object() as AutoApprovalAudit;

    this.store.dispatch<any>(this.commonActions.showLookupCond());
    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisibleCond = this.store.getState().common.isShowLookupCond;
    });
    this.initializeForAutoAppAudtDS();

    const URL = this.store.getState().common.csLookupObject
      .autoApprovalAuditLookupUrl;

    this.dataService
      .getDetail(URL, this.store.getState().common.inputData.sysSeq)
      .toPromise()
      .then((data: any) => {
        this.gautoAppAudtDetailDS = data.corrdata;
        this.initializeForAutoAppAudtDS();
        //commentRemoved(data.corrdata);
      });
  }

  initializeForAutoAppAudtDS = () => {
    this.gautoAppAudtDetailForm = this.formBuilder.group({
      autoApprovalRuleCode: [this.gautoAppAudtDetailDS.autoApprovalRuleCode],
      autoApprovalRuleDescr: [this.gautoAppAudtDetailDS.autoApprovalRuleDescr],
      actionDate: [
        (this.gautoAppAudtDetailDS.actionDate = this.datePipe.transform(
          this.gautoAppAudtDetailDS.actionDate,
          'yyyy-MM-dd'
        ))
      ],
      whereClauseDescr: [this.gautoAppAudtDetailDS.whereClauseDescr],
      routinesListCodes: [this.gautoAppAudtDetailDS.routinesListCodes],
      routinesListNames: [this.gautoAppAudtDetailDS.routinesListNames]
    });
  };
}
