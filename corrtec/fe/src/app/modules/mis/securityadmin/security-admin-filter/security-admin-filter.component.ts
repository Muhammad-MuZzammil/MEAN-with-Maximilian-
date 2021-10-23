import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux } from '@angular-redux/store/lib/src/components/ng-redux';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CoreMISComponent } from 'app/modules/common/components/CoreScripts/core-mis.component';
import { SecurityAdmin } from '../security-admin-filter/securityAdmin';

import { from } from 'rxjs';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { UserLookupComponent } from 'app/modules/security/components/user/user-lookup/user-lookup.component';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { MISActions } from 'app/appstore/mis/mis.actions';
import { MisService } from 'app/appstore/mis/mis.service';
import { DataService } from 'app/appstore/data.service';
import { GeneratedReportsGridComponent } from '../../generated-reports-grid/generated-reports-grid.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
@Component({
  selector: 'corr-security-admin-filter',
  templateUrl: './security-admin-filter.component.html',
  styleUrls: ['./security-admin-filter.component.scss']
})
export class SecurityAdminFilterComponent
  extends CoreMISComponent<SecurityAdmin>
  implements OnInit {
  reportTypeList;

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

    this.store.dispatch<any>(
      this.commonActions.setInputData('reportURL', '/security/userdetailreport')
    );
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
      new ComponentItem('site', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: this.siteTargetControls,
        targetFields: this.siteTargetFields
      }),
      new ComponentItem('generatedReportsGrid', GeneratedReportsGridComponent, {
        lookupUrl: '',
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

      statusName: [this.gfilterDS.statusName || ''],
      statusValue: [this.gfilterDS.statusValue || ''],

      //   reportType: [this.gfilterDS.reportType || 'UserPrivilagesReport'],
      rptSysSeq: [this.gfilterDS.rptSysSeq || 32],
      tblId: [this.gfilterDS.tblId || 6570],

      reportOutputdisplay: [this.gfilterDS.reportOutputdisplay || 1],
      reportOutput: [this.gfilterDS.reportOutput || 1],

      fileName: [this.gfilterDS.fileName || '', Validators.required],

      curentUserName: [this.gfilterDS.curentUserName || ''],
      currentUserSysSeq: [this.gfilterDS.currentUserSysSeq || ''],
      currentSiteCode: [this.gfilterDS.currentSiteCode || '']
    });
  };

  getReportTypeList = () => {
    return [
      { id: 3, val: 'User Privilages Report' },
      {
        id: 2,
        val: 'User Groups Privilages Report'
      },
      { id: 1, val: 'User Detail Report' }
    ];
  };

  // getDateOptionList = () => {
  //   return [
  //     { id: 'ET', val: 'Equal To' },
  //     { id: 'BW', val: 'Between' },
  //     { id: 'LT', val: '<' },
  //     { id: 'GT', val: '>' }
  //   ];
  // };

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

  // reportOutputType(e) {
  //   console.log(e);
  //   console.log(this.gfilterForm.value);
  // }

  setDBfieldName() {
    super.setDBfieldName();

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
  }

  // dateOptionChange() {
  //   if (this.gfilterForm.controls['dateOptions'].value === 'BW') {
  //     this.date2Visible = true;
  //   } else {
  //     this.date2Visible = false;
  //   }
  // }

  viewGeneratedReport() {
    let reportGridPram = {
      userSysSeq: this.usersysseq,
      rptSysSeq: this.gfilterForm.controls['rptSysSeq'].value
    };

    this.store.dispatch<any>(
      this.commonActions.setInputData('reportGridPram', reportGridPram)
    );

    // this.store.dispatch<any>(
    //   this.commonActions.setInputData(
    //     'viewReportGridURL',
    //     '/report/type/grid'
    //   )
    // );

    super.viewGeneratedReport();
  }

  create() {
    this.statuslistID.nativeElement.selectedIndex = -1;
    super.create();
  }
}
