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
import { UserPin } from '../../user';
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
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { HttpErrorResponse } from '@angular/common/http';
import { DataService } from 'app/appstore/data.service';

@Component({
  selector: 'corr-change-pin-detail',
  templateUrl: './change-pin-detail.component.html',
  styleUrls: ['./change-pin-detail.component.scss']
})
export class ChangePinDetailComponent extends DetailComponent<UserPin>
  implements OnInit, OnDestroy {
  textModeValue = 'ALPHA';
  confirmOldPin: any;
  localActions: any;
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
    this.gObjName = 'UserPin';
  }

  ngOnInit() {
    this.route.params.subscribe(params => {
      this.setInputData('actionUrl', '/user/changepin');
    });
    //commentRemoved(this.gActionDS);
    this.actionList = this.getActionList();
    this.gDetailDS = '';
    this.initializeDataSet();
    // this.getDetail();
    this.gDetailForm.controls['pin'].setValue('');
    this.gDetailForm.controls['oldPin'].setValue('');
    this.gDetailForm.controls['confirmNewPin'].setValue('');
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

        oldPin: [
          this.gDetailDS.oldPin || '',
          [Validators.required, Validators.pattern(this.regExpressions.digit)]
        ],

        pin: [
          this.gDetailDS.pin || '',
          [Validators.required, Validators.pattern(this.regExpressions.digit)]
        ],

        confirmNewPin: [
          this.gDetailDS.confirmNewPin || '',
          [Validators.required, Validators.pattern(this.regExpressions.digit)]
        ]
      },
      {
        validator: MustMatch('pin', 'confirmNewPin')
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
      this.updateData(this.gDetailDS, '/user/changepin');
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
    this.gDetailForm.controls['pin'].setValue('');
    this.gDetailForm.controls['oldPin'].setValue('');
    this.gDetailForm.controls['confirmNewPin'].setValue('');
  };

  checkPin = (e): void => {
    if (this.gDetailDS.pin === '' || this.gDetailDS.pin === undefined) {
      return;
    }
    if (
      this.gDetailDS.confirmNewPin === '' ||
      this.gDetailDS.confirmNewPin === undefined
    ) {
      return;
    }

    if (this.gDetailDS.pin !== this.gDetailDS.confirmNewPin) {
      // notify({ message: 'Pin not match', width: 300, shading: true }, 'error', 1000);
      notify('Warning: Pin not match', 'error', 2000);
    }
  };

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
