import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux } from '@angular-redux/store/lib/src/components/ng-redux';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CoreMISComponent } from 'app/modules/common/components/CoreScripts/core-mis.component';
import { RegionWiseBankExposureReport } from '../region-wise-bank-exposure-report/region-wise-bank-exposure-report';

import { from } from 'rxjs';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { UserLookupComponent } from 'app/modules/security/components/user/user-lookup/user-lookup.component';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { MISActions } from 'app/appstore/mis/mis.actions';
import { MisService } from 'app/appstore/mis/mis.service';
import { DataService } from 'app/appstore/data.service';
import { GeneratedReportsGridComponent } from '../../generated-reports-grid/generated-reports-grid.component';
import { RegionLookupComponent } from 'app/modules/setup/components/region/region-lookup/region-lookup.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
@Component({
  selector: 'corr-region-wise-bank-exposure-report',
  templateUrl: './region-wise-bank-exposure-report.component.html',
  styleUrls: ['./region-wise-bank-exposure-report.component.scss']
})
export class RegionWiseBankExposureReportComponent
  extends CoreMISComponent<RegionWiseBankExposureReport>
  implements OnInit {
  reportTypeList;
  dateOptionList;

  statusList;

  userTargetControls;
  userTargetFields;

  siteTargetControls;
  siteTargetFields;

  regionTargetControls;
  regiionTargetFields;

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
    this.dateOptionList = this.getDateOptionList();
    this.statusList = this.getStatusList();

    this.create();

    this.userTargetControls = 'userSysSeqValue, userSysSeqValueDisplay';
    this.userTargetFields = 'sysSeq, username';
    this.lookupControlsMAp['UserLookup'] = [
      this.userTargetControls,
      this.userTargetFields
    ];

    this.regionTargetControls = 'regionSysSeq, regionCode, regionName';
    this.regiionTargetFields = 'sysSeq, regionCode, regionName';
    this.lookupControlsMAp['RegionLookup'] = [
      this.regionTargetControls,
      this.regiionTargetFields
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
      new ComponentItem('region', RegionLookupComponent, {
        lookupUrl: '/region',
        targetControls: this.regionTargetControls,
        targetFields: this.regiionTargetFields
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

      dateName: [this.gfilterDS.dateName || ''],
      dateValue: [this.gfilterDS.dateValue || ''],
      dateValue2: [this.gfilterDS.dateValue2 || ''],
      dateOptions: [this.gfilterDS.dateOptions || ''],

      regionSysSeq: [this.gfilterDS.regionSysSeq || ''],
      regionCode: [this.gfilterDS.regionCode || ''],
      regionName: [this.gfilterDS.regionName || ''],

      statusName: [this.gfilterDS.statusName || ''],
      statusValue: [this.gfilterDS.dateValue || ''],

      reportType: [this.gfilterDS.reportType || 'UserPrivilagesReport'],
      reportOutput: [this.gfilterDS.reportOutput || 1],
      reportOutputdisplay: [this.gfilterDS.reportOutputdisplay || 1],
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

  ShowLookupRegion = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['regionCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  ShowLookupUser = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['userSysSeqValueDisplay'].value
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
