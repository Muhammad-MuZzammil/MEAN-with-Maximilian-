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
import { GeneratedReportsGridComponent } from '../../generated-reports-grid/generated-reports-grid.component';
import { ReconciliationRepost } from './reconciliation-reports';
import { LegalentityLookupComponent } from 'app/modules/setup/components/legalentity/legalentity-lookup/legalentity-lookup.component';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';

@Component({
  selector: 'corr-reconciliation-report-detail',
  templateUrl: './reconciliation-report-detail.component.html',
  styleUrls: ['./reconciliation-report-detail.component.scss']
})
export class ReconciliationReportDetailComponent
  extends CoreMISComponent<ReconciliationRepost>
  implements OnInit {
  reportTypeList;
  limitTypeList;
  limitModeList;
  dateOptionList;
  leTargetControls: any;
  leTargetFields: any;

  ctryTargetControls: any;
  ctryTargetFields: any;
  statusList;

  userTargetControls;
  userTargetFields;

  siteTargetControls;
  siteTargetFields;

  date2Visible;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public formBuilder: FormBuilder,
    public misActions: MISActions,
    public misService: DataService,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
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
    // this.misActions.generateReportUrl('/user/generateReport');

    this.reportTypeList = this.getReportTypeList();
    this.limitTypeList = this.getLimitTypeList();
    this.limitModeList = this.getLimitModeList();
    this.dateOptionList = this.getDateOptionList();
    this.statusList = this.getStatusList();

    this.create();

    this.leTargetControls = 'leSysSeq,leCode,leName, cuCode, cuName';
    this.leTargetFields = 'sysSeq, leCode, leName, cuCode, cuName';
    this.lookupControlsMAp['leLookup'] = [
      this.leTargetControls,
      this.leTargetFields
    ];

    this.ctryTargetControls = 'ctrySysSeq,ctryCode,ctryName,ctryRiskType';
    this.ctryTargetFields = 'sysSeq, ctryCode, ctryName,ctryRiskType';
    this.lookupControlsMAp['CtryLookup'] = [
      this.ctryTargetControls,
      this.ctryTargetFields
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
      new ComponentItem('leLookup', LegalentityLookupComponent, {
        lookupUrl: '/legalentity',
        targetControls: this.leTargetControls,
        targetFields: this.leTargetFields
      }),

      /** Country */
      new ComponentItem('CtryLookup', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: this.ctryTargetControls,
        targetFields: this.ctryTargetFields
      }),

      new ComponentItem('site', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: this.siteTargetControls,
        targetFields: this.siteTargetFields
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
      userSysSeqName: [this.gfilterDS.userSysSeqName || ''],
      userSysSeqValue: [this.gfilterDS.userSysSeqValue || ''],
      userSysSeqValueDisplay: [this.gfilterDS.userSysSeqValueDisplay || ''], //for display purpose only
      userSysSeqOptions: [this.gfilterDS.userSysSeqOptions || ''],

      siteSysSeqName: [this.gfilterDS.siteSysSeqName || ''],
      siteSysSeqValue: [this.gfilterDS.siteSysSeqValue || ''],
      siteSysSeqValueDisplay: [this.gfilterDS.siteSysSeqValueDisplay || ''], //for display purpose only
      siteSysSeqOptions: [this.gfilterDS.siteSysSeqOptions || ''],

      ctrySysSeq: [this.gfilterDS.ctrySysSeq || null],
      ctryCode: [this.gfilterDS.ctryCode || '', Validators.required],
      ctryName: [this.gfilterDS.ctryName || ''],
      ctryRiskType: [this.gfilterDS.ctryRiskType || ''],

      dateName: [this.gfilterDS.dateName || ''],
      dateValue: [this.gfilterDS.dateValue || ''],
      dateValue2: [this.gfilterDS.dateValue2 || ''],
      dateOptions: [this.gfilterDS.dateOptions || ''],

      statusName: [this.gfilterDS.statusName || ''],
      statusValue: [this.gfilterDS.dateValue || ''],

      lmtType: [this.gfilterDS.lmtType || '0'],
      lmtMode: [this.gfilterDS.lmtMode || '0'],
      reportOutput: [this.gfilterDS.reportOutput || 1],
      reportType: [this.gfilterDS.reportType || 1],
      leSysSeq: [this.gfilterDS.leSysSeq || ''], // Validators.required],
      leCode: [this.gfilterDS.leCode || '', Validators.required],
      leName: [this.gfilterDS.leName || ''],
      cuCode: [this.gfilterDS.cuCode || ''],
      cuName: [this.gfilterDS.cuName || ''],
      cuSysSeq: [this.gfilterDS.cuSysSeq || ''],

      fileName: [this.gfilterDS.fileName || '', Validators.required],

      curentUserName: [this.gfilterDS.curentUserName || ''],
      currentSiteCode: [this.gfilterDS.currentSiteCode || '']
    });
  };

  getReportTypeList = () => {
    return [
      { id: 'UserPrivilagesReport', val: 'User Privilages Report' },
      {
        id: 'UserGroupsPrivilagesReport',
        val: 'User Groups Privilages Report'
      },
      { id: 'UserDetailReport', val: 'User Detail Report' }
    ];
  };
  getLimitModeList = () => {
    return [
      { id: '0', val: 'Utilized' },
      { id: '1', val: 'Blocked' },
      { id: '2', val: 'Mitigated' }
    ];
  };

  getLimitTypeList = () => {
    return [
      { id: '0', val: 'Country' },
      { id: '1', val: 'Customer' }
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

  ShowLookupUser = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['userSysSeqValueDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /** LE stands for Legal Entity */
  ShowLookupLegalEntity = (lookupId: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['leCode'].value
    };
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupCountry = (Id: string) => {
    /** setting the value to property of lookupArgs */

    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['ctryCode'].value
    };
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  ShowLookupSite = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['siteSysSeqValueDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  onselectStatusType(e) {
    this.gfilterForm.controls['statusValue'].setValue(null);

    for (let i = 0; i < e.target.selectedOptions.length; i++) {
      if (this.gfilterForm.controls['statusValue'].value === null) {
        this.gfilterForm.controls['statusValue'].setValue(
          e.target.selectedOptions[i].value
        );
      } else {
        this.gfilterForm.controls['statusValue'].setValue(
          this.gfilterForm.controls['statusValue'].value +
            ',' +
            e.target.selectedOptions[i].value
        );
      }

      // debugger;
      if (e.target.selectedOptions[i].value == '1') {
        this.gfilterForm.controls['statusValue'].setValue('1');
        break;
      }
    }

    console.log(this.gfilterForm.controls['statusValue'].value);
  }

  reportOutputType(e) {
    console.log(e);
    console.log(this.gfilterForm.value);
  }

  setDBfieldName() {
    if (this.gfilterForm.controls['userSysSeqValue'].value) {
      this.gfilterForm.controls['userSysSeqName'].setValue('ID');
    }
    if (this.gfilterForm.controls['siteSysSeqValue'].value) {
      this.gfilterForm.controls['siteSysSeqName'].setValue('SITE_SYS_SEQ');
    }
    if (this.gfilterForm.controls['dateValue'].value) {
      this.gfilterForm.controls['dateName'].setValue('LSTLOG_DATE');
    }
    if (this.gfilterForm.controls['statusValue'].value) {
      this.gfilterForm.controls['statusName'].setValue('STATUS');
    }

    if (this.gfilterForm.controls['reportOutput'].value == 1) {
      this.gfilterForm.controls['reportOutput'].setValue('pdf');
    } else if (this.gfilterForm.controls['reportOutput'].value == 2) {
      this.gfilterForm.controls['reportOutput'].setValue('xls');
    }
  }

  dateOptionChange() {
    console.log('dateOptionChange');

    if (this.gfilterForm.controls['dateOptions'].value === 'BW') {
      this.date2Visible = true;
    } else {
      this.date2Visible = false;
    }
  }

  viewGeneratedReport() {
    let reportGridPram = {
      userSysSeq: this.usersysseq,
      rptSysSeq: 1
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
