import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { User } from '../user';
import notify from 'devextreme/ui/notify';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { FormBuilder, Validators, FormControl } from '@angular/forms';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { MustMatch } from 'app/modules/common/services/validation.service';
import { formatDate, DatePipe } from '@angular/common';
import { DxDataGridComponent } from 'devextreme-angular';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';

@Component({
  selector: 'corr-user-detail',
  templateUrl: './user-detail-rx.component.html',
  styleUrls: [],
  providers: [DatePipe]
})
export class UserDetailComponent extends DetailComponent<User>
  implements OnInit, OnDestroy {
  @select(['common', 'isNewRecord']) isNewRecord$;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  id: number;
  gridControllingUnitDS: any;
  selectindex = '0'; //accordian variable
  isShowAccordianItem: boolean = false;
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = false; // accordian variable
  isCollapsible = false; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  isOutOfOffice: false;
  disabledMaxDeal = 'false';
  lookupControlsMAp = {};
  siteTargetControls: any;
  siteTargetFields: any;
  rdActivatedFrom = new Date();
  hidePasswrdCntrls: boolean;
  // objName: string;
  // objLookupName: string;
  textModeValue = 'ALPHA';
  public ErrorForActivationDateCheckByCurrentBusinessDate = {
    isError: false,
    message: ''
  };

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dialogService: DialogService,
    private formBuilder: FormBuilder,
    private datePipe: DatePipe
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.gObjName = 'Users';
    this.isNewRecord$.subscribe(data => {
      if (data) {
        this.hideAccordians();
        this.createBubbleBar();
      } else {
        this.showAccordians();
      }
    });
  }

  ngAfterViewInit(): void {
    // debugger;
    //work for accordian

    this.createBubbleBar();
  }
  cancel = () => {
    console.log('Cancel');

    this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
    this.submitted = false;
    this.store.dispatch<any>(this.commonActions.errormsg(null));

    if (this.gIsNew) {
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      this.showGrid();
      // this.gIsNew = false;

      /// This code is comment ref. to this Bug #490 by NK
      /*const firstSysSeq = this.getFirstSysSeq();

      if (firstSysSeq === 0) {
        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      } else {
        this.store.dispatch<any>(
          this.commonActions.setInputData('sysSeq', firstSysSeq)
        );
        this.getDetail();
      } */
    }
    //work for accordian
    this.showAccordians();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  ngOnInit() {
    this.siteTargetControls =
      'siteSysSeq,siteCode,siteName,cuCode,cuName,city,address,country';
    this.siteTargetFields =
      'sysSeq, siteCode, siteName,cuCode,cuName,cpName,address,ctryName';
    this.lookupControlsMAp['SiteLookup'] = [
      this.siteTargetControls,
      this.siteTargetFields
    ];

    this.lookupComponents = [
      new ComponentItem('SiteLookup', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: this.siteTargetControls,
        targetFields: this.siteTargetFields
      })
    ];

    this.getDetail();
    // //commentRemoved(
    //   '----------------------------------' + this.gDetailDS.outOfOffice
    // );
    // acti = activ.substrng(0, 10)
    this.initializeDataSet();
    // this.displayOutOfOffice(this.gDetailDS.outOfOffice);
    // this.gActionDS = this.getSelectActions();
    this.isNewRecord$.subscribe(data => {
      ////commentRemoved!', data);
      this.hidePasswrdCntrls = data;
      this.conditionOnPassword();
    });
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group(
      {
        sysSeq: [this.gDetailDS.sysSeq || ''],
        username: [
          this.gDetailDS.username || '',
          [Validators.required, Validators.maxLength(16)]
        ],
        name: [
          this.gDetailDS.name || '',
          [Validators.required, Validators.maxLength(35)]
        ],

        interfaceCode: [
          this.gDetailDS.interfaceCode || '',
          Validators.pattern(this.regExpressions.AlpNumMand)
        ],

        lastLoginDate: new FormControl({
          value: this.gDetailDS.lastLoginDate = this.datePipe.transform(
            this.gDetailDS.lastLoginDate,
            'yyyy-MM-dd'
          ),
          disabled: true
        }),

        email: [
          this.gDetailDS.email || '',
          [
            Validators.required,
            Validators.pattern(this.regExpressions.emailFormat)
          ]
        ], // ,Validators.pattern(this.regExpressions.emailFormat)
        password: [this.gDetailDS.password || ''],
        confirmPassword: [
          this.gDetailDS.confirmPassword || this.gDetailDS.password
        ],
        pin: [
          this.gDetailDS.pin || '',
          [Validators.required, Validators.pattern(this.regExpressions.digit)]
        ], // , Validators.pattern('this.regExpressions.digit')
        cuSysSeq: [this.gDetailDS.cuSysSeq || ''],
        cuCode: [this.gDetailDS.cuCode || ''],
        cuName: [this.gDetailDS.cuName || ''],

        isSysUser: [this.gDetailDS.isSysUser || ''],
        activeFrom: [
          (this.gDetailDS.activeFrom = this.datePipe.transform(
            this.gDetailDS.activeFrom,
            'yyyy-MM-dd'
          ))
        ],
        activeTo: [
          (this.gDetailDS.activeTo = this.datePipe.transform(
            this.gDetailDS.activeTo,
            'yyyy-MM-dd'
          ))
        ],
        activeNoDays: [this.gDetailDS.activeNoDays, Validators.required],
        invalidAttempDuration: [this.gDetailDS.invalidAttempDuration || ''],
        invalidAttempCrt: [this.gDetailDS.invalidAttempCrt || ''],
        lastInvalidAttemp: [this.gDetailDS.lastInvalidAttemp || ''],
        phoneNo1: [this.gDetailDS.phoneNo1 || ''],
        phoneNo2: [this.gDetailDS.phoneNo2 || ''],
        mobileNo: [this.gDetailDS.mobileNo || ''],
        fax: [this.gDetailDS.fax || ''],
        canAssignGlobalAdmin: [this.gDetailDS.canAssignGlobalAdmin || ''],
        isLogin: [this.gDetailDS.isLogin || 0],
        isFirstLogin: [this.gDetailDS.isFirstLogin || 0],
        outOfOffice: [this.gDetailDS.outOfOffice || 0],
        isGlobalAdmin: [this.gDetailDS.isGlobalAdmin || 0],
        isUnlimitedUser: [this.gDetailDS.isUnlimitedUser || 0],
        isLimitAdmin: [this.gDetailDS.isLimitAdmin || 0],
        approveAmountCcy: [this.gDetailDS.approveAmountCcy || ''],
        dealApproveAmount: [this.gDetailDS.dealApproveAmount || ''],

        siteSysSeq: [this.gDetailDS.siteSysSeq || ''],
        // siteCode: [this.gDetailDS.siteCode || '',Validators.required],
        siteCode: [this.gDetailDS.siteCode || '', Validators.required],
        siteName: [this.gDetailDS.siteName || ''],
        city: [this.gDetailDS.city || ''],
        address: [this.gDetailDS.address || ''],
        country: [this.gDetailDS.country || ''],
        returningOn: [this.gDetailDS.returningOn || ''],

        status: [this.gDetailDS.status || 0],

        statusDescr: [this.gDetailDS.statusDescr || ''],

        // statusDescr: new FormControl({
        //   value: this.gDetailDS.statusDescr || '',
        //   disabled: true
        // }),
        versionNo: [this.gDetailDS.versionNo || 0]
      },
      {
        validator: MustMatch('password', 'confirmPassword')
      }
    );
  };

  create = () => {
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    this.gDetailDS = new Object() as User;
    this.gDetailDS.outOfOffice = 0;
    this.gDetailDS.isLogin = 0;
    this.gDetailDS.isFirstLogin = 0;
    this.gDetailDS.isSysUser = 0;
    this.gDetailDS.isGlobalAdmin = 0;
    this.gDetailDS.canAssignGlobalAdmin = 0;
    this.gDetailDS.isUnlimitedUser = 0;
    this.disabledMaxDeal = 'false';
    this.gDetailDS.isLimitAdmin = 0;
    this.gDetailDS.approveAmountCcy = 'USD';
    this.gDetailDS.activeFrom = this.rdActivatedFrom;

    this.initializeDataSet();
  };

  ShowLookupSite = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['siteName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  setGlobalAdministrator = (e): void => {
    this.gDetailDS.isGlobalAdmin = e.target.checked ? 1 : 0;
  };

  setCanCreateGlobalAdministrator = (e): void => {
    this.gDetailDS.canAssignGlobalAdmin = e.target.checked ? 1 : 0;
  };

  setOutOfOffice = (e): void => {
    // //commentRemoved(e.target.checked);
    this.gDetailDS.outOfOffice = e.target.checked ? 1 : 0;
    this.displayOutOfOffice(e.target.checked);
  };

  displayOutOfOffice = (pIsChecked): void => {
    this.isOutOfOffice = pIsChecked;
  };

  setIsLimitAdmin = (e): void => {
    this.gDetailDS.isLimitAdmin = e.target.checked ? 1 : 0;
  };

  setIsUnlimitedUser = (): void => {
    //commentRemoved(this.gDetailForm.controls['isUnlimitedUser'].value);
    this.gDetailDS.isUnlimitedUser = this.gDetailForm.controls[
      'isUnlimitedUser'
    ].value
      ? 1
      : 0;

    //commentRemoved(this.gDetailDS.isUnlimitedUser);

    this.gDetailForm.controls['dealApproveAmount'].enable();
    if (this.gDetailForm.controls['isUnlimitedUser'].value) {
      this.gDetailForm.controls['dealApproveAmount'].disable();
      this.gDetailForm.controls['dealApproveAmount'].setValue('');
    }
  };

  passwordCheckWithBussinessDte(activateFrom: any, msg: string) {
    const bussinessDate = new Date();
    let currentDate =
      new Date(activateFrom.valueOf() - bussinessDate.valueOf()).valueOf() /
      (1000 * 60 * 60 * 24);
    currentDate = Math.ceil(currentDate);
    //commentRemoved(currentDate);
    this.ErrorForActivationDateCheckByCurrentBusinessDate.isError = false;
    if (currentDate < 0) {
      this.ErrorForActivationDateCheckByCurrentBusinessDate.isError = true;
      this.ErrorForActivationDateCheckByCurrentBusinessDate.message = msg;

      return true;
    }

    return false;
  }
  updateExpiry = (): void => {
    const message =
      'Password activated should not be less than bussiness date.';
    const activateFrom = new Date(
      this.gDetailForm.controls['activeFrom'].value
    );
    this.passwordCheckWithBussinessDte(activateFrom, message);

    this.gDetailDS = this.gDetailForm.value;
    if (
      (this.gDetailDS.activeNoDays !== undefined &&
        this.gDetailDS.activeFrom !== undefined) ||
      (this.gDetailDS.activeNoDays !== null &&
        this.gDetailDS.activeFrom !== null)
    ) {
      this.gDetailForm.controls['activeTo'].setValue(
        this.datePipe.transform(
          this.addDays(activateFrom, this.gDetailDS.activeNoDays),
          'yyyy-MM-dd'
        )
      );
    }
  };

  addDays(date: Date, days: number): Date {
    date.setDate(date.getDate() + days);
    return date;
  }
  calDays = (): void => {
    this.gDetailDS = this.gDetailForm.value;
    this.gDetailForm.controls['activeNoDays'].setValue(0);
    if (
      (this.gDetailDS.activeTo !== undefined &&
        this.gDetailDS.activeFrom !== undefined) ||
      (this.gDetailDS.activeTo !== null && this.gDetailDS.activeFrom !== null)
    ) {
      const days =
        new Date(this.gDetailDS.activeTo).getDate() -
        new Date(this.gDetailDS.activeFrom).getDate();
      if (days >= 0) {
        this.gDetailForm.controls['activeNoDays'].setValue(days);
      } else {
        this.gDetailForm.controls['activeTo'].setValue(null);
      }
    }
  };
  checkPassword = (e): void => {
    if (
      this.gDetailDS.password === '' ||
      this.gDetailDS.password === undefined
    ) {
      return;
    }
    if (
      this.gDetailDS.confirmPassword === '' ||
      this.gDetailDS.confirmPassword === undefined
    ) {
      return;
    }

    if (
      this.gDetailForm.controls['password'].value !==
      this.gDetailForm.controls['confirmPassword'].value
    ) {
      // notify({ message: 'Password not match', width: 300, shading: true }, 'error', 1000);
      notify('Warning: Password not match', 'error', 2000);
    }
  };
  conditionOnPassword() {
    const pass = this.gDetailForm.get('password');
    const cnfrmPass = this.gDetailForm.get('confirmPassword');
    // [
    //   Validators.required,
    //   Validators.pattern(this.regExpressions.alphaPattern)
    // ]
    ////commentRemoved!!!', this.hidePasswrdCntrls);
    if (this.hidePasswrdCntrls) {
      ////commentRemoved!!!');
      pass.setValidators([
        Validators.required,
        Validators.pattern(this.regExpressions.alphaPattern)
      ]);
      //pass.setValidators([Validators.pattern(this.regExpressions.alphaPattern)]);
      pass.updateValueAndValidity();
      cnfrmPass.setValidators([
        Validators.required,
        Validators.pattern(this.regExpressions.alphaPattern)
      ]);
      //  cnfrmPass.setValidators([]);
      cnfrmPass.updateValueAndValidity();
      // if (this.gDetailForm.invalid) {
      //   return true;-
      // }
    } else {
      ////commentRemoved!!!');
      pass.clearValidators();
      pass.updateValueAndValidity();
      cnfrmPass.clearValidators();
      cnfrmPass.setValidators(null);
      cnfrmPass.updateValueAndValidity();
      cnfrmPass.setErrors({ mustMatch: false });
      cnfrmPass.setErrors(null);
    }
  }
  onSubmit(e) {
    if (e !== undefined && e === 'save') {
      this.submitted = true;

      if (this.gDetailForm.invalid) {
        this.conditionOnPassword();
        return;
      }
      if (this.ErrorForActivationDateCheckByCurrentBusinessDate.isError) {
        this.conditionOnPassword();
        return;
      }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      this.gDetailDS.outOfOffice = this.gDetailDS.outOfOffice ? 1 : 0;
      this.gDetailDS.isLogin = this.gDetailDS.isLogin ? 1 : 0;
      this.gDetailDS.isFirstLogin = this.gDetailDS.isFirstLogin ? 1 : 0;
      this.gDetailDS.isSysUser = this.gDetailDS.isSysUser ? 1 : 0;
      this.gDetailDS.isGlobalAdmin = this.gDetailDS.isGlobalAdmin ? 1 : 0;
      this.gDetailDS.canAssignGlobalAdmin = this.gDetailDS.canAssignGlobalAdmin
        ? 1
        : 0;
      this.gDetailDS.isUnlimitedUser = this.gDetailDS.isUnlimitedUser ? 1 : 0;
      this.gDetailDS.isLimitAdmin = this.gDetailDS.isLimitAdmin ? 1 : 0;

      this.gDetailDS.username = this.gDetailForm.controls[
        'username'
      ].value.toUpperCase();
      this.conditionOnPassword();
      this.showAccordians();
      this.save();
      this.submitted = false;
      return;
    }
    switch (this.gActionSelected) {
      // case this.corrLocalize(TaskConstant.SAVE):
      //     this.submitted = true;
      //     if (this.gDetailForm.invalid) {
      //       return;
      //     }
      //     this.gDetailDS = this.gDetailForm.value;

      //     this.gDetailDS.isReferrerRequired = this.gDetailDS.isReferrerRequired ? 1 : 0;
      //     this.gDetailDS.dayLightSaving = this.gDetailDS.dayLightSaving ? 1 : 0;

      // this.showAccordians();
      //     this.save();
      //     this.submitted = false;
      //     break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        this.updateExpiry();
        this.conditionOnPassword();
        if (this.gDetailForm.invalid) {
          this.conditionOnPassword();
          return;
        }
        if (this.ErrorForActivationDateCheckByCurrentBusinessDate.isError) {
          this.conditionOnPassword();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.gDetailDS.outOfOffice = this.gDetailDS.outOfOffice ? 1 : 0;
        this.gDetailDS.isLogin = this.gDetailDS.isLogin ? 1 : 0;
        this.gDetailDS.isFirstLogin = this.gDetailDS.isFirstLogin ? 1 : 0;
        this.gDetailDS.isSysUser = this.gDetailDS.isSysUser ? 1 : 0;
        this.gDetailDS.isGlobalAdmin = this.gDetailDS.isGlobalAdmin ? 1 : 0;
        this.gDetailDS.canAssignGlobalAdmin = this.gDetailDS
          .canAssignGlobalAdmin
          ? 1
          : 0;
        this.gDetailDS.isUnlimitedUser = this.gDetailDS.isUnlimitedUser ? 1 : 0;
        this.gDetailDS.isLimitAdmin = this.gDetailDS.isLimitAdmin ? 1 : 0;

        this.gDetailDS.username = this.gDetailForm.controls[
          'username'
        ].value.toUpperCase();

        this.update();
        this.submitted = false;

        break;
      case this.corrLocalize(TaskConstant.CREATENEW):
        //work for accordian
        this.selectindex = '0';
        this.hideAccordians();

        this.localCreate();

        //work for accordian
        this.accordiansCreateNew();
        // this.createBubbleBar();
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }

    //   onExpiryDateChange = (e): void => {};
  }
  localCreate = () => {
    this.gridControllingUnitDS = null;
    this.create();
  };
  //work for accordian
  hideAccordians() {
    if (this.dataGrid && this.dataGrid.instance) {
      this.dataGrid.instance.refresh();
    }
    // this.hideExposureAccordionBasedOnStatus = true;
    this.isShowAccordianItem = true;
  }
  //work for accordian
  showAccordians() {
    if (this.dataGrid && this.dataGrid.instance) {
      this.dataGrid.instance.refresh();
    }
    // this.hideExposureAccordionBasedOnStatus = false;
    this.isShowAccordianItem = false;

    this.selectindex = '0';
  }
  //work for accordian
  accordiansCreateNew() {
    setTimeout(() => {
      console.log(this.accordians, 'this.accordians');
      this.store.dispatch(
        this.commonActions.setInputData('accordianItemObj', this.accordians)
      );

      this.accordianCreateNew(
        new Object() as AccordianItemComponent,
        'createNew',
        '1'
      );
      // this.accordianClick(this.accordians.first,'createNew')
      // this.accordianCreateNew(new Object() as AccordianItemComponent,'resetAccordianCards',"1")
    }, 100);
  }
}
