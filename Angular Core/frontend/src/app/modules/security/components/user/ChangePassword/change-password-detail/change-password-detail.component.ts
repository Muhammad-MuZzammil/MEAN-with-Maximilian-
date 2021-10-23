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
import { UserPassword } from '../../user';
import notify from 'devextreme/ui/notify';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import {
  FormBuilder,
  Validators,
  FormControl,
  FormGroup
} from '@angular/forms';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { MustMatch } from 'app/modules/common/services/validation.service';
import { DataService } from '../../../../../../appstore/data.service';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'corr-change-password-detail',
  templateUrl: './change-password-detail.component.html',
  styleUrls: ['./change-password-detail.component.scss']
})
export class ChangePasswordDetailComponent extends DetailComponent<UserPassword>
  implements OnInit, OnDestroy {
  textModeValue = 'ALPHA';
  confirmOldPassword: any;
  localActions: any;
  isValidPin: any;
  pinResponse: any;
  actionList: any;
  selectForm: FormGroup;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dialogService: DialogService,
    private dataService: DataService,
    private formBuilder: FormBuilder
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.gObjName = 'UserPassword';
  }

  ngOnInit() {
    //   this.route.params.subscribe(params => {
    //   this.setInputData('actionUrl', '/user/changepassword');
    // });

    //commentRemoved(this.gActionDS);
    this.isValidPin = false;
    this.actionList = this.getActionList();
    this.gDetailDS = '';
    this.initializeDataSet();
    // this.getDetail();
    this.gDetailForm.controls['password'].setValue('');
    this.gDetailForm.controls['oldPassword'].setValue('');
    this.gDetailForm.controls['confirmNewPassword'].setValue('');
  }

  getActionList = (): any => {
    return [
      { prvValue: 1, action: this.corrLocalize(TaskConstant.Change) },
      { prvValue: 2, action: this.corrLocalize(TaskConstant.CANCEL) }
    ];
  };

  initializeDataSet = () => {
    // this.selectForm = this.formBuilder.group({
    //   actionSelect: [this.gDetailDS.actionSelect || 0]
    // });
    this.gDetailForm = this.formBuilder.group(
      {
        sysSeq: [this.gDetailDS.sysSeq || ''],

        pin: [
          this.gDetailDS.pin || '',
          [Validators.required, Validators.pattern(this.regExpressions.digit)]
        ],

        resp: [this.gDetailDS.resp || ''],

        oldPassword: [this.gDetailDS.oldPassword || '', [Validators.required]],

        password: [this.gDetailDS.password || '', [Validators.required]],

        confirmNewPassword: [
          this.gDetailDS.confirmNewPassword || '',
          [Validators.required]
        ]
      },
      {
        validator: MustMatch('password', 'confirmNewPassword')
      }
    );
  };

  selectAction = e => {
    // this.gDetailDS.actionSelect = e.itemData.prvValue;
    if (
      e.itemData.prvValue === 1 ||
      e.itemData.action === this.corrLocalize(TaskConstant.Change)
    ) {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        return;
      }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;
      this.updateData(this.gDetailDS, '/user/changepassword');
      this.submitted = false;
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    }

    if (
      e.itemData.prvValue === 2 ||
      e.itemData.action === this.corrLocalize(TaskConstant.CANCEL)
    ) {
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      this.router.navigate([AppLinks.BASE_APP_URL], {
        skipLocationChange: false
      });
    }

    this.gDetailForm.controls['password'].setValue('');
    this.gDetailForm.controls['oldPassword'].setValue('');
    this.gDetailForm.controls['confirmNewPassword'].setValue('');
  };

  checkPassword = (e): void => {
    if (
      this.gDetailDS.password === '' ||
      this.gDetailDS.password === undefined
    ) {
      return;
    }
    if (
      this.gDetailDS.confirmNewPassword === '' ||
      this.gDetailDS.confirmNewPassword === undefined
    ) {
      return;
    }

    if (this.gDetailDS.password !== this.gDetailDS.confirmNewPassword) {
      notify('Warning: Password not match', 'error', 2000);
    }
  };

  validate() {
    // this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    this.dataService
      .getPinValidationResponse('/user/validatepin', this.gDetailForm.value)
      .subscribe(data => {
        //commentRemoved(data.data);
        if (data.data === true) {
          this.isValidPin = true;
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        }
        if (data.data === false) {
          this.isValidPin = false;
          this.router.navigate([AppLinks.BASE_APP_URL], {
            skipLocationChange: false
          });
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        } else {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      });
  }

  updateData(record: any, actionUrl: any) {
    this.store.dispatch(<any>this.commonActions.resetTimer());
    ////commentRemoved
    return this.dataService.updateData(actionUrl, record).subscribe(
      (data: any) => {
        notify(data.msg, 'success', 3000);
        this.store.dispatch(<any>this.commonActions.addedRecord(data.corrdata));
        this.store.dispatch(<any>this.commonActions.errormsg(data.msg));
        this.store.dispatch(<any>this.commonActions.setLoadVisible(false));
      },
      (err: HttpErrorResponse) => {
        this.store.dispatch(<any>this.commonActions.setLoadVisible(false));
        if (err.error instanceof Error) {
          ////commentRemoved
        } else {
          if (err.status === 401) {
            this.store.dispatch(<any>this.commonActions.unauthorizedAccess());
          }
          this.store.dispatch(
            <any>(
              this.commonActions.errormsg(
                err.error.apierror !== undefined
                  ? err.error.apierror.message
                  : err.error.message
              )
            )
          );
          notify(
            err.error.apierror !== undefined
              ? err.error.apierror.message
              : err.error.message
          );
        }
      }
    );
  }
}
