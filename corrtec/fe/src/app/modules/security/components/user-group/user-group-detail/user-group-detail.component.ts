import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { UserGroup } from '../user-group';
import { analyzeAndValidateNgModules } from '@angular/compiler';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { SiteLookupComponent } from '../../site/site-lookup/site-lookup.component';
import { PolicyLookupComponent } from '../../policy/policy-lookup/policy-lookup.component';
import { FormBuilder, Validators, FormControl } from '@angular/forms';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

@Component({
  selector: 'corr-user-group-detail',
  templateUrl: './user-group-detail-rx.component.html',
  styleUrls: []
})
export class UserGroupDetailComponent extends DetailComponent<UserGroup>
  implements OnInit, OnDestroy {
  id: number;

  gdsTargetControls: any;
  gdsTargetFields: any;
  lookupControlsMAp = {};
  isShowPolicy = false;
  GrpTypeList: any;

  policyTargetControls: any;
  policyTargetFields: any;
  siteTargetControls: any;
  siteTargetFields: any;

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

    this.gObjName = this.corrLocalize('userGroup');
  }

  ngOnInit() {
    this.policyTargetControls = 'policySysSeq, policyName,policyCode';
    this.policyTargetFields = 'sysSeq, policyName, policyCode';
    this.lookupControlsMAp['PolicyLookup'] = [
      this.policyTargetControls,
      this.policyTargetFields
    ];

    this.siteTargetControls = 'siteSysSeq,siteCode,siteName, policySysSeq';
    this.siteTargetFields = 'sysSeq, siteCode, siteName, policySysSeq';
    this.lookupControlsMAp['SiteLookup'] = [
      this.siteTargetControls,
      this.siteTargetFields
    ];

    this.lookupComponents = [
      new ComponentItem('SiteLookup', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: this.siteTargetControls,
        targetFields: this.siteTargetFields
      }),
      new ComponentItem('PolicyLookup', PolicyLookupComponent, {
        lookupUrl: '/policy',
        targetControls: this.policyTargetControls,
        targetFields: this.policyTargetFields
      })
    ];

    this.GrpTypeList = this.getGrpType();
    this.getDetail();
    this.initializeDataSet();
    ////commentRemoved=+++++', this.store.getState().common.csDetailData);
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      groupCode: [
        this.gDetailDS.groupCode || '',
        [
          Validators.required,
          Validators.maxLength(50),
          Validators.pattern(this.regExpressions.alphaPattern)
        ]
      ],
      groupName: [
        this.gDetailDS.groupName || '',
        [Validators.required, Validators.maxLength(50)]
      ],
      groupType: [this.gDetailDS.groupType || 0, Validators.required],
      siteSysSeq: [this.gDetailDS.siteSysSeq || ''],
      siteCode: [this.gDetailDS.siteCode || ''],
      siteName: [this.gDetailDS.siteName || ''],
      policySysSeq: [this.gDetailDS.policySysSeq || ''],
      policyName: [this.gDetailDS.policyName || ''],

      statusDescr: [this.gDetailDS.statusDescr || ''],
      versionNo: [this.gDetailDS.versionNo || ''],
      statusModel: [this.gDetailDS.statusModel || '']
    });
    this.IsShowHidePolicySiteRow();
    this.formControlValueChanged();
    // debugger;
    if (this.gDetailDS.policySysSeq)
      this.store.dispatch(
        this.commonActions.setInputData(
          'userGroupSysSeq',
          this.gDetailDS.policySysSeq
        )
      );
  };

  ShowLookupSite = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['siteName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  ShowLookupPolicy = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['policyName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  formControlValueChanged() {
    const RequiredPolicyName = this.gDetailForm.get('policyName');
    const RequiredSiteCode = this.gDetailForm.get('siteCode');
    const GlobalGroup = this.gDetailForm.get('groupType').value;

    RequiredPolicyName.clearValidators();
    RequiredSiteCode.clearValidators();
    if (GlobalGroup === 0) {
      RequiredSiteCode.setValidators([Validators.required]);
    } else {
      RequiredPolicyName.setValidators([Validators.required]);
    }
    RequiredPolicyName.updateValueAndValidity();
    RequiredSiteCode.updateValueAndValidity();
  }

  getGrpType = (): any => {
    return [
      { id: 0, val: 'Local Group' },
      { id: 1, val: 'Global Group' }
    ];
  };

  showHidePolicySiteRow = e => {
    this.gDetailDS.groupType = e.value;

    if (e.value === 0) {
      this.isShowPolicy = false;
      this.gDetailForm.controls['policySysSeq'].setValue(null);
      this.gDetailForm.controls['policyName'].setValue('');
    }
    if (e.value === 1) {
      this.isShowPolicy = true;
      this.gDetailForm.controls['siteSysSeq'].setValue(null);
      this.gDetailForm.controls['siteCode'].setValue('');
      this.gDetailForm.controls['siteName'].setValue('');
    }
  };

  IsShowHidePolicySiteRow = () => {
    if (this.gDetailForm.controls['groupType'].value === 1) {
      this.isShowPolicy = true;
    }
    if (this.gDetailForm.controls['groupType'].value === 0) {
      this.isShowPolicy = false;
    }
  };

  onSubmit(e) {
    if (e !== undefined && e === 'save') {
      this.formControlValueChanged();
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      this.save();
      this.submitted = false;
      return;
    }
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.UPDATE):
        this.formControlValueChanged();
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.update();
        this.submitted = false;
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }
  }
}
