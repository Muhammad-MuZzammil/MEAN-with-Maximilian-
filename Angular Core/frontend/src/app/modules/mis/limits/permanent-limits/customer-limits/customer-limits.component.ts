import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux } from '@angular-redux/store/lib/src/components/ng-redux';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CoreMISComponent } from 'app/modules/common/components/CoreScripts/core-mis.component';

import { from } from 'rxjs';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { UserLookupComponent } from 'app/modules/security/components/user/user-lookup/user-lookup.component';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { MISActions } from 'app/appstore/mis/mis.actions';
import { MisService } from 'app/appstore/mis/mis.service';
import { DataService } from 'app/appstore/data.service';
import { GeneratedReportsGridComponent } from '../../../generated-reports-grid/generated-reports-grid.component';

import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DealCommonComponent } from 'app/modules/operations/components/common/deal-common.component';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { DecimalPipe } from '@angular/common';
import { CustomerLimitsDetail } from './customer-limits';
import { ValidityOfApprovalComponent } from 'app/modules/operations/components/common/validity-of-approval/validity-of-approval.component';
@Component({
  selector: 'corr-customer-limits',
  templateUrl: './customer-limits.component.html',
  styleUrls: ['./customer-limits.component.scss']
})
export class CustomerLimitsComponent
  extends CoreMISComponent<CustomerLimitsDetail>
  implements OnInit {
  reportTypeList;
  distTypeList;
  distRskCvr;
  distStatusType;
  dateOptionList;

  statusList;

  limitstatusList;

  userTargetControls;
  userTargetFields;

  cpTargetControls;
  cpTargetFields;

  cpCustTargetControls;
  cpCustTargetFields;

  siteTargetControls;
  siteTargetFields;

  date2Visible;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public dealCommon: DealCommonComponent,
    public formBuilder: FormBuilder,
    public misActions: MISActions,
    public misService: DataService,
    public decimalPipe: DecimalPipe
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      activatedRoute,
      misActions,
      misService,
      currencyDirectiveFunctions,
      decimalPipe
    );
  }

  ngOnInit() {
    this.date2Visible = false;

    this.store.dispatch<any>(
      this.commonActions.setInputData('reportURL', '/limits/customerlimit')
    );
    this.create();
    // this.misActions.generateReportUrl('/user/generateReport');

    this.dateOptionList = this.getDateOptionList();
    this.dateOptionList2 = this.getDateOptionList2();
    this.amountCurrency = this.getamountCurrency();

    this.statusList = this.getStatusList();
    this.limitstatusList = this.getLimitStatusList();

    // this.create();

    this.cpTargetControls = 'cbCustSysSeq, cbCustDisplay';
    this.cpTargetFields = 'sysSeq, cbname';
    this.lookupControlsMAp['counterpartyLookup'] = [
      this.cpTargetControls,
      this.cpTargetFields
    ];

    this.DynamicComponents = [
      new ComponentItem('ctry', CountryLookupComponent, {
        multiselection: true,
        lookupUrl: '/country',
        targetControls: 'ctrySysSeq, ctryNameDisplay',
        targetFields: 'sysSeq, ctryName'
      }),

      new ComponentItem('counterpartyLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.cpTargetControls,
        targetFields: this.cpTargetFields
      }),

      new ComponentItem('generatedReportsGrid', GeneratedReportsGridComponent, {
        lookupUrl: '/site',
        targetControls: '',
        targetFields: ''
      })
    ];
  }

  initializeMISDataSet = () => {
    this.gfilterForm = this.formBuilder.group({
      curentUserName: [this.gfilterDS.curentUserName || ''],
      currentUserSysSeq: [this.gfilterDS.currentUserSysSeq || ''],
      currentSiteCode: [this.gfilterDS.currentSiteCode || ''],

      ctrySysSeq: [this.gfilterDS.ctrySysSeq || ''],
      ctryNameDisplay: [this.gfilterDS.ctryNameDisplay || ''],
      ctryName: [this.gfilterDS.ctryName || 'CTRY_SYS_SEQ'],

      cbCustSysSeq: [this.gfilterDS.cbCustSysSeq || -1],
      cbCustDisplay: [this.gfilterDS.cbCustDisplay || ''],
      cbCustName: [this.gfilterDS.cbCustName || 'CB_SYS_SEQ'],

      rskRtngIGName: [this.gfilterDS.rskRtngIGName || ''],
      rskRtngIGValue: [this.gfilterDS.rskRtngIGValue || ''],
      rskRtngIGOptions: [this.gfilterDS.rskRtngIGOptions || 'SW'],

      globlAloctnAmtName: [this.gfilterDS.globlAloctnAmtName || ''],
      globlAloctnAmtValue1: [this.gfilterDS.globlAloctnAmtValue1 || ''],
      globlAloctnAmtValue2: [this.gfilterDS.globlAloctnAmtValue2 || ''],
      globlAloctnAmtOptions: [this.gfilterDS.globlAloctnAmtOptions || 'BW'],

      globlAvbleAmtName: [this.gfilterDS.globlAvbleAmtName || ''],
      globlAvbleAmtValue1: [this.gfilterDS.globlAvbleAmtValue1 || ''],
      globlAvbleAmtValue2: [this.gfilterDS.globlAvbleAmtValue2 || ''],
      globlAvbleAmtOptions: [this.gfilterDS.globlAvbleAmtOptions || 'BW'],

      cutOffPcntName: [this.gfilterDS.cutOffPcntName || ''],
      cutOffPcnt: [this.gfilterDS.cutOffPcnt || '', Validators.required],
      cutOffPcnt2: [this.gfilterDS.cutOffPcnt2 || ''],
      cutOffPcntOptions: [this.gfilterDS.cutOffPcntOptions || 'ET'],

      statusName: [this.gfilterDS.statusName || 'STS_SYS_SEQ'],

      cpName: [this.gfilterDS.cpName || ''],
      cpCode: [this.gfilterDS.cpCode || ''],
      cpSysSeq: [this.gfilterDS.cpSysSeq || ''],

      fileName: [this.gfilterDS.fileName || '', Validators.required],

      reportOutputdisplay: [this.gfilterDS.reportOutputdisplay || 2],
      reportOutput: [this.gfilterDS.reportOutput || 2],

      reportType: [this.gfilterDS.reportType || 2],

      siteSysSeqName: [this.gfilterDS.siteSysSeqName || ''],
      siteSysSeqValue: [this.gfilterDS.siteSysSeqValue || ''],
      siteSysSeqValueDisplay: [this.gfilterDS.siteSysSeqValueDisplay || ''], //for display purpose only
      siteSysSeqOptions: [this.gfilterDS.siteSysSeqOptions || ''],

      statusValue: [this.gfilterDS.dateValue || ''],

      //   reportType: [this.gfilterDS.reportType || 'UserPrivilagesReport'],
      rptSysSeq: [this.gfilterDS.rptSysSeq || 21],
      // distSysSeq: [this.gfilterDS.distSysSeq || 1],
      // distRefNoValue: [this.gfilterDS.distRefNoValue || ''],
      tblId: [this.gfilterDS.tblId || 3020]
    });
  };

  getDateOptionList = () => {
    return [
      { id: 'ET', val: 'Equal To' },
      { id: 'BW', val: 'Between' },
      { id: 'LT', val: '<' },
      { id: 'GT', val: '>' }
    ];
  };

  getStatusList = () => {
    return [
      { id: '1', val: 'All' },
      { id: '10', val: 'Entered' },
      { id: '20', val: 'Modified' },
      { id: '30', val: 'Verified' }
    ];
  };

  getLimitStatusList = () => {
    return [
      { id: '1', val: 'All' },
      { id: '20', val: 'Modified' },
      { id: '30', val: 'Verified' },
      { id: '50', val: 'Deactivated' }
    ];
  };

  counterValueCalc_CurrencyChange() {
    // this.transccyName = this.gDetailForm.controls['ccyName'].value;

    let values = [
      'maxTransExpValue',
      'maxTransExpValue2',
      'maxTransAmntValue',
      'maxTransAmntValue2'
    ];

    values.forEach(element => {
      if (element.toLowerCase().includes('cv')) {
        this.gfilterDS.controls[element].setValue(
          this.currencyDirectiveFunctions.localizeAmount(
            this.dealCommon.calculateCounterValues(
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gfilterDS.controls[element.replace('Cv', '')].value
              ),
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gfilterDS.controls['ccyRate'].value
              )
            ),
            2
          )
        );
      }
    });

    values.forEach(element => {
      if (element.toLowerCase().includes('cntrval')) {
        this.gfilterDS.controls[element].setValue(
          this.currencyDirectiveFunctions.localizeAmount(
            this.dealCommon.calculateCounterValues(
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gfilterDS.controls[element.replace('Cntrval', '')].value
              ),
              this.currencyDirectiveFunctions.convertToSimpleValue(
                this.gfilterDS.controls['ccyRate'].value
              )
            ),
            2
          )
        );
      }
    });
  }

  ShowLookupcp = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['cpName'].value
    };

    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  ShowLookupSite = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['siteSysSeqValueDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  // reportOutputType(e) {
  //   console.log(e);
  //   console.log(this.gfilterForm.value);
  // }

  setDBfieldName() {
    if (this.gfilterForm.controls['ctrySysSeq'].value) {
      this.gfilterForm.controls['ctrySysSeq'].setValue(
        this.gfilterForm.controls['ctrySysSeq'].value.toString()
      );
    }

    super.setDBfieldName();
  }

  dateOptionChange() {
    if (this.gfilterForm.controls['dateOptions'].value === 'BW') {
      this.date2Visible = true;
    } else {
      this.date2Visible = false;
    }
  }

  viewGeneratedReport() {
    let reportGridPram = {
      userSysSeq: this.usersysseq,
      rptSysSeq: this.gfilterForm.controls['rptSysSeq'].value
    };

    this.store.dispatch<any>(
      this.commonActions.setInputData('reportGridPram', reportGridPram)
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'viewReportGridURL',
        '/report/userdetailreport/grid'
      )
    );

    super.viewGeneratedReport();
  }
}
