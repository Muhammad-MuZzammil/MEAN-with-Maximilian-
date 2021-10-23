import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux } from '@angular-redux/store/lib/src/components/ng-redux';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CoreMISComponent } from 'app/modules/common/components/CoreScripts/core-mis.component';
import { DistributionMisDetail } from '../distribution-mis-detail/distribution-mis-detail';

import { from } from 'rxjs';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { UserLookupComponent } from 'app/modules/security/components/user/user-lookup/user-lookup.component';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { MISActions } from 'app/appstore/mis/mis.actions';
import { MisService } from 'app/appstore/mis/mis.service';
import { DataService } from 'app/appstore/data.service';
import { GeneratedReportsGridComponent } from '../../generated-reports-grid/generated-reports-grid.component';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DealCommonComponent } from 'app/modules/operations/components/common/deal-common.component';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { DecimalPipe } from '@angular/common';
@Component({
  selector: 'corr-distribution-mis-detail',
  templateUrl: './distribution-mis-detail.component.html',
  styleUrls: ['./distribution-mis-detail.component.scss']
})
export class DistributionMisDetailComponent
  extends CoreMISComponent<DistributionMisDetail>
  implements OnInit {
  reportTypeList;
  distTypeList;
  distRskCvr;
  distStatusType;
  dateOptionList;

  statusList;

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
      this.commonActions.setInputData(
        'reportURL',
        '/distribution/distributionalldetailreport'
      )
    );
    this.create();
    // this.misActions.generateReportUrl('/user/generateReport');

    this.distTypeList = this.getDistTypeList();
    this.distRskCvr = this.getDistRiskCovrList();
    this.distStatusType = this.getDistStatusList();
    this.dateOptionList = this.getDateOptionList();
    this.dateOptionList2 = this.getDateOptionList2();
    this.amountCurrency = this.getamountCurrency();

    this.statusList = this.getStatusList();

    // this.create();

    this.userTargetControls = 'userSysSeqValue, userSysSeqValueDisplay';
    this.userTargetFields = 'sysSeq, username';
    this.lookupControlsMAp['UserLookup'] = [
      this.userTargetControls,
      this.userTargetFields
    ];

    this.cpTargetControls = 'distCbValue, distCbDisplay';
    this.cpTargetFields = 'sysSeq, cbname';
    this.lookupControlsMAp['counterpartyLookup'] = [
      this.cpTargetControls,
      this.cpTargetFields
    ];

    this.cpCustTargetControls = 'distCustValue, distCustDisplay';
    this.cpCustTargetFields = 'sysSeq, cbname';
    this.lookupControlsMAp['counterpartyLookup1'] = [
      this.cpCustTargetControls,
      this.cpCustTargetFields
    ];

    this.siteTargetControls = 'siteSysSeqValue, siteSysSeqValueDisplay';
    this.siteTargetFields = 'sysSeq, siteName';
    this.lookupControlsMAp['SiteLookup'] = [
      this.siteTargetControls,
      this.siteTargetFields
    ];
    this.DynamicComponents = [
      new ComponentItem('user', UserLookupComponent, {
        lookupUrl: '/user',
        targetControls: this.userTargetControls,
        targetFields: this.userTargetFields
      }),

      new ComponentItem('ctry', CountryLookupComponent, {
        multiselection: true,
        lookupUrl: '/country',
        targetControls: 'transctrySysSeq, transctryName',
        targetFields: 'sysSeq, ctryName'
      }),

      new ComponentItem('ctry1', CountryLookupComponent, {
        multiselection: true,
        lookupUrl: '/country',
        targetControls: 'distctrySysSeq, distctryName',
        targetFields: 'sysSeq, ctryName'
      }),

      new ComponentItem('site', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: this.siteTargetControls,
        targetFields: this.siteTargetFields
      }),

      new ComponentItem('counterpartyLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.cpTargetControls,
        targetFields: this.cpTargetFields
      }),

      new ComponentItem('counterpartyLookup1', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.cpCustTargetControls,
        targetFields: this.cpCustTargetFields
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

      distType: [this.gfilterDS.distType || -1],
      distName: [this.gfilterDS.distType || 'DIST_TYPE'],

      distRefNoName: [this.gfilterDS.distRefNoName || 'DIST_REF_NO'],
      distRefNoValue: [this.gfilterDS.distRefNoValue || ''],
      distRefNoOptions: [this.gfilterDS.distRefNoOptions || 'SW'],

      distCbName: [this.gfilterDS.distCbName || 'CP_SYS_SEQ'],
      distCbDisplay: [this.gfilterDS.distCbDisplay || ''],
      distCbValue: [this.gfilterDS.distCbValue || -1],
      distCbOptions: [this.gfilterDS.distCbOptions || 'SW'],

      distPcntName: [this.gfilterDS.distPcntName || 'DIST_PCNT'],
      distPcnt: [this.gfilterDS.distPcnt || ''],
      distPcnt2: [this.gfilterDS.distPcnt2 || ''],
      distPcntOptions: [this.gfilterDS.distPcntOptions || 'ET'],

      distCustName: [this.gfilterDS.distCustName || 'CB_SYS_SEQ'],
      distCustDisplay: [this.gfilterDS.distCustDisplay || ''],
      distCustValue: [this.gfilterDS.distCustValue || -1],
      distCustOptions: [this.gfilterDS.distCustOptions || 'SW'],

      maxAmountCcyName: [this.gfilterDS.maxAmountCcyName || 'MAX_TRX_AMOUNT'],
      maxAmountCcyValue1: [this.gfilterDS.maxAmountCcyValue1 || ''],
      maxAmountCcyValue2: [this.gfilterDS.maxAmountCcyValue2 || ''],
      maxAmountCcyOptions: [this.gfilterDS.maxAmountCcyOptions || 'BW'],

      maxAmountExpName: [
        this.gfilterDS.maxAmountExpName || 'MAX_TRX_AMOUNT_CV'
      ],
      maxAmountExpValue1: [this.gfilterDS.maxAmountExpValue1 || ''],
      maxAmountExpValue2: [this.gfilterDS.maxAmountExpValue2 || ''],
      maxAmountExpOptions: [this.gfilterDS.maxAmountExpOptions || 'BW'],

      transctrySysSeq: [this.gfilterDS.transctrySysSeq || ''],
      transctryName: [this.gfilterDS.transctryName || ''],

      distctrySysSeq: [this.gfilterDS.distctrySysSeq || ''],
      distctryName: [this.gfilterDS.distctryName || ''],

      exposuredateName: [this.gfilterDS.exposuredateName || 'ST_DATE'],
      exposuredateValue: [this.gfilterDS.exposuredateValue || ''],
      exposuredateValue2: [this.gfilterDS.exposuredateValue2 || ''],
      exposuredateOptions: [this.gfilterDS.exposuredateOptions || 'ET'],

      maturitydateName: [this.gfilterDS.maturitydateName || 'MAT_DATE'],
      maturitydateValue1: [this.gfilterDS.maturitydateValue1 || ''],
      maturitydateValue2: [this.gfilterDS.maturitydateValue2 || ''],
      maturitydateOptions: [this.gfilterDS.maturitydateOptions || 'ET'],

      riskCoverTypeName: [this.gfilterDS.riskCoverTypeName || 'COVER_TYPE'],
      riskCoverType: [this.gfilterDS.riskCoverType || -1],

      distAmountCcyName: [this.gfilterDS.distAmountCcyName || 'AMOUNT'],
      distAmountCcyValue1: [this.gfilterDS.distAmountCcyValue1 || ''],
      distAmountCcyValue2: [this.gfilterDS.distAmountCcyValue2 || ''],
      distAmountCcyOptions: [this.gfilterDS.distAmountCcyOptions || 'BW'],

      distAmountExpName: [this.gfilterDS.distAmountExpName || 'AMOUNT_CV'],
      distAmountExpValue1: [this.gfilterDS.distAmountExpValue1 || ''],
      distAmountExpValue2: [this.gfilterDS.distAmountExpValue2 || ''],
      distAmountExpOptions: [this.gfilterDS.distAmountExpOptions || 'BW'],

      distFeeBpaName: [this.gfilterDS.distFeeBpaName || ''],
      distFeeBpaValue1: [this.gfilterDS.distFeeBpaValue1 || ''],
      distFeeBpaValue2: [this.gfilterDS.distFeeBpaValue2 || ''],
      distFeeBpaOptions: [this.gfilterDS.distFeeBpaOptions || 'BW'],

      distFeeAmtName: [this.gfilterDS.distFeeAmtName || 'INS_PREM_AMT'],
      distFeeAmtValue1: [this.gfilterDS.distFeeAmtValue1 || ''],
      distFeeAmtValue2: [this.gfilterDS.distFeeAmtValue2 || ''],
      distFeeAmtOptions: [this.gfilterDS.distFeeAmtOptions || 'BW'],

      distSkimAmtName: [this.gfilterDS.distSkimAmtName || 'INS_SKIM_AMT'],
      distSkimAmtValue1: [this.gfilterDS.distSkimAmtValue1 || ''],
      distSkimAmtValue2: [this.gfilterDS.distSkimAmtValue2 || ''],
      distSkimAmtOptions: [this.gfilterDS.distSkimAmtOptions || 'BW'],

      distCustExpAmtName: [this.gfilterDS.distCustExpAmtName || ''],
      distCustExpAmtValue1: [this.gfilterDS.distCustExpAmtValue1 || ''],
      distCustExpAmtValue2: [this.gfilterDS.distCustExpAmtValue2 || ''],
      distCustExpAmtOptions: [this.gfilterDS.distCustExpAmtOptions || 'BW'],

      statusName: [this.gfilterDS.statusName || 'LSTACTNSTATUS'],
      distActionType: [this.gfilterDS.distActionType || -1],
      distActionName: [this.gfilterDS.distActionName || 'LSTACTNSTATUS'],

      distLstActdateName: [
        this.gfilterDS.distLstActdateName || 'TRX_LOG_ACT_DT_TM'
      ],
      distLstActdateValue1: [this.gfilterDS.distLstActdateValue1 || ''],
      distLstActdateValue2: [this.gfilterDS.distLstActdateValue2 || ''],
      distLstActdateOptions: [this.gfilterDS.distLstActdateOptions || 'ET'],

      fileName: [this.gfilterDS.fileName || '', Validators.required],

      reportOutputdisplay: [this.gfilterDS.reportOutputdisplay || 2],
      reportOutput: [this.gfilterDS.reportOutput || 2],

      cpName: [this.gfilterDS.cpName || ''],
      cpCode: [this.gfilterDS.cpCode || ''],
      cpSysSeq: [this.gfilterDS.cpSysSeq || ''],

      cpCustName: [this.gfilterDS.cpCustName || ''],
      cpCustCode: [this.gfilterDS.cpCustCode || ''],
      cpCustSysSeq: [this.gfilterDS.cpCustSysSeq || ''],

      maxTransAmntOptions: [this.gfilterDS.maxTransAmntOptions || ''],
      maxTransAmntValue: [this.gfilterDS.maxTransAmntValue || ''],
      maxTransAmntValue2: [this.gfilterDS.maxTransAmntValue2 || ''],

      maxTransExpOptions: [this.gfilterDS.maxTransExpOptions || ''],
      maxTransExpValue: [this.gfilterDS.maxTransExpValue || ''],
      maxTransExpValue2: [this.gfilterDS.maxTransExpValue2 || ''],

      siteSysSeqName: [this.gfilterDS.siteSysSeqName || ''],
      siteSysSeqValue: [this.gfilterDS.siteSysSeqValue || ''],
      siteSysSeqValueDisplay: [this.gfilterDS.siteSysSeqValueDisplay || ''], //for display purpose only
      siteSysSeqOptions: [this.gfilterDS.siteSysSeqOptions || ''],

      dateName: [this.gfilterDS.dateName || ''],
      dateValue: [this.gfilterDS.dateValue || ''],
      dateValue2: [this.gfilterDS.dateValue2 || ''],
      dateOptions: [this.gfilterDS.dateOptions || ''],
      distprnctOptions: [this.gfilterDS.distprnctOptions || ''],
      cpCustOptions: [this.gfilterDS.cpCustOptions || ''],

      statusValue: [this.gfilterDS.dateValue || ''],

      //   reportType: [this.gfilterDS.reportType || 'UserPrivilagesReport'],
      rptSysSeq: [this.gfilterDS.rptSysSeq || 16],
      distSysSeq: [this.gfilterDS.distSysSeq || 1],
      // distRefNoValue: [this.gfilterDS.distRefNoValue || ''],
      distRefNoValue2: [this.gfilterDS.distRefNoValue2 || ''],
      tblId: [this.gfilterDS.tblId || 3020],

      ctrySysSeq: [this.gfilterDS.ctrySysSeq || ''],
      ctryName: [this.gfilterDS.ctryName || '']
    });
  };

  getDistTypeList = () => {
    return [
      { id: -1, val: 'All' },
      { id: 0, val: 'INSURANCE' },
      { id: 1, val: 'PARTICIPATION' },
      { id: 2, val: 'INSTITUTIONAL GUARANTEE' },
      { id: 3, val: 'OTHER' },
      { id: 4, val: 'CONTINGENT RISK DISTRIBUTION' }
    ];
  };

  getDistRiskCovrList = () => {
    return [
      { id: 0, val: 'Comprehensive' },
      { id: 1, val: 'Country / Cross Border' },
      { id: 2, val: 'Customer / Commercial' }
    ];
  };

  getDistStatusList = () => {
    return [
      { id: 0, val: 'All' },
      { id: 1, val: 'Add' },
      { id: 2, val: 'Approve' },
      { id: 3, val: 'Pull Back' },
      { id: 4, val: 'Submit Distribution Request' },
      { id: 5, val: 'Pullback Distribution Request' },
      { id: 6, val: 'Lock' },
      { id: 7, val: 'Book' },
      { id: 8, val: 'Cancel' },
      { id: 9, val: 'Mature and Paid' },
      { id: 10, val: 'Declined' },
      { id: 11, val: 'Submit' },
      { id: 12, val: 'Resubmit' },
      { id: 13, val: 'First Approved' },
      { id: 14, val: 'First Decline' },
      { id: 15, val: 'Reserve Limit' },
      { id: 16, val: 'Rebound' },
      { id: 17, val: 'Unbound' },
      { id: 18, val: 'Pending Mature' }
    ];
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
    super.setDBfieldName();
    // if (this.gfilterForm.controls['reportTypeDisplay'].value == 1) {
    //   this.gfilterForm.controls['reportType'].setValue('pdf');
    // } else if (this.gfilterForm.controls['reportTypeDisplay'].value == 2) {
    //   this.gfilterForm.controls['reportType'].setValue('xls');
    // }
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
