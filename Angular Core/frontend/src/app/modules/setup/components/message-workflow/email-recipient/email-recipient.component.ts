import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy,
  ViewChild,
  AfterViewInit
} from '@angular/core';
import { ListComponent } from 'app/modules/common/components/CoreScripts/list.component';

import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { Messageworkflow, EmailRecptPriv } from '../message-work';
import { GroupLookupComponent } from '../group-lookup/group-lookup.component';
import { DxDataGridComponent } from 'devextreme-angular';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { FormBuilder, Validators } from '@angular/forms';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { UserLookupComponent } from 'app/modules/security/components/user/user-lookup/user-lookup.component';
import { FormAndListComponent } from 'app/modules/common/components/CoreScripts/listAndForm';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import ArrayStore from 'devextreme/data/array_store';

@Component({
  selector: 'corr-email-recipient',
  templateUrl: './email-recipient.component.html',
  styleUrls: ['./email-recipient.component.scss']
})
export class EmailRecipientComponent
  extends FormAndListComponent<Messageworkflow>
  implements OnInit, AfterViewInit {
  @select(['common', 'csListData']) listData$;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  id: string;
  private listSubscribtion: any;
  private emailForm: any;
  private emailDetail = new Object() as Messageworkflow;
  groupBased: boolean = false;
  userBased: boolean = true;
  freeText: boolean = true;
  /**The constructor is feature of Typescript class, which is called when class is instantiated. 
*Constructor is used to create new instance of a class. It can’t be used to decide 
*when Angular has finished the initialization of component. In Angular, constructor can be 
*used to initialize the fields and angular DI [Dependency Injection] looks for 
*constructor parameters to find providers and resolve dependencies and passes them as 
*constructor arguments.
* @param {store} store store holds the whole state tree of your application. 
* The only way to change the state inside it is to dispatch an action on it.
* It's what you'll inject into your Angular application as a service

* @param {commonActions} commonActions are payloads of information that send data from your application to your store against any actions. 
* They are the only source to cache data / fetch in store. 

* @param {componentFactoryResolver} componentFactoryResolver simple registry that maps Components to generated
* ComponentFactory classes that can be used to create instances of components.

* @param {router} router is an optional service that presents a particular component view
* for a given URL. It is not part of the Angular core. It is in its own library package, 
* @angular/router

* @param {activatedRoute} activatedRoute carries the information about a route linked to a component 
* loaded into the Angular app template.

*Super
* @param {store}
* @param {commonActions} 
* @param {activatedRoute} 
* @param {router} 
* @param {route} 
*/
  // todoId: string;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    private formBuilder: FormBuilder,
    public route: ActivatedRoute,
    public subtabActions: SubtabActions,
    public emailRecptPriv: EmailRecptPriv
  ) {
    super(
      store,
      commonActions,
      subtabActions,
      componentFactoryResolver,
      router,
      route,
      7292,
      emailRecptPriv
    );

    this.obsListDetailDS = this.subtabDetailData$.subscribe(data => {
      debugger;
      if (data) {
        this.gformDS = data;
        this.initializeForListDataSet();
        this.secondRadioGroupOnreturnFunc();
        this.FirstRadioGroupOnreturnFunc();
        this.store.dispatch<any>(
          this.commonActions.setInputData('subtabversionNo', data.versionNo)
        );
        let statusOfData = data.status;
        ////commentRemoved
        if (statusOfData === undefined)
          statusOfData = this.store.getState().common.csDetailData[0].status;
        if (statusOfData === undefined) statusOfData = this.getVersionNo();
        ////commentRemoved

        this.gActionDS = this.getChileSelectActions(statusOfData);

        // //commentRemoved(data);
      }
    });
  }
  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of todo-list-component ,
   * Dispatch input data to store and initialize todo list
   */

  ngOnInit() {
    // this.gListURL = '/emailRecipient';
    // this.id = 'emailList';

    // this.store.dispatch<any>(
    //   this.commonActions.setInputData('listUrl', this.gListURL)
    // );
    this.lookupComponents = [
      new ComponentItem('grplookup', GroupLookupComponent, {
        additionalUrl: '/lookupForGroupsFromMessageTemplate',
        lookupUrl: '/messageworkflow',
        targetControls: 'grpSysSeq, groupName',
        targetFields: 'groupSysSeq, groupDescr'
      }),
      new ComponentItem('usrlookup', UserLookupComponent, {
        additionalUrl: '/lookupForUserFromMessageTemplate',
        lookupUrl: '/messageworkflow',
        targetControls: 'userSysSeq, username',
        targetFields: 'sysSeq, username'
      })
    ];

    this.create();
    //SSSSS  this.initializeDataSet();
    //  this.getDetail();
  }

  create = () => {
    debugger;
    // this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    // this.gIsNew = true;
    this.gformDS = new Object() as Messageworkflow;
    this.initializeForListDataSet();
    this.isUpdate = false;
    this.isSave = true;
    this.gActionDS = this.getChileSelectActions(undefined);
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    this.groupBased = false;
    this.userBased = true;
    this.freeText = true;
    this.gListDetailForm.controls['FirstRadioGroup'].setValue(1);
    this.gListDetailForm.controls['SecondRadioGroup'].setValue(1);
    this.gListDetailForm.controls['toAddress'].setValue(1);
    this.gListDetailForm.controls['ccAddress'].setValue(0);
    this.gListDetailForm.controls['bccAddress'].setValue(0);
    this.gListDetailForm.controls['groupBased'].setValue(1);
    this.gListDetailForm.controls['userBased'].setValue(0);
    this.gListDetailForm.controls['freeText'].setValue(0);

    this.gListDetailForm.controls['groupName'].setValidators([
      Validators.required
    ]);
    this.gListDetailForm.controls['username'].setValidators(null);
    this.gListDetailForm.controls['emailAddress'].setValidators(null);

    this.gListDetailForm.controls['groupName'].updateValueAndValidity();
    this.gListDetailForm.controls['username'].updateValueAndValidity();
    this.gListDetailForm.controls['emailAddress'].updateValueAndValidity();
  };

  ngAfterViewInit() {
    // debugger;
    this.store.dispatch<any>(this.subtabActions.getList());
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }
  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of Lgd object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeForListDataSet = () => {
    this.gListDetailForm = this.formBuilder.group({
      sysSeq: [this.gformDS.sysSeq || ''],

      msgTemplateSysSeq: [
        this.gformDS.msgTemplateSysSeq ||
          this.store.getState().common.inputData.sysSeq
      ],

      groupBased: [this.gformDS.groupBased],
      grpSysSeq: [this.gformDS.grpSysSeq || ''],
      groupName: [this.gformDS.groupName || ''],

      userBased: [this.gformDS.userBased],
      userSysSeq: [this.gformDS.userSysSeq || ''],
      username: [this.gformDS.username || ''],

      freeText: [this.gformDS.freeText],
      emailAddress: [this.gformDS.emailAddress || ''],

      toAddress: [this.gformDS.toAddress],
      ccAddress: [this.gformDS.ccAddress],
      bccAddress: [this.gformDS.bccAddress],

      FirstRadioGroup: [this.gformDS.FirstRadioGroup],
      SecondRadioGroup: [this.gformDS.SecondRadioGroup]
    });
  };
  ShowLookupGroup = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      // here the code is being set in lookupArgs object.
      // searchedText: this.gDetailForm.controls['groupCcy'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };
  ShowLookupUser = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      // here the code is being set in lookupArgs object.
      // searchedText: this.gDetailForm.controls['groupCcy'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };
  onSubmit(e) {
    switch (e.itemData.prvValue) {
      case -9999:
        //   this.gLocalListDS = this.gListDetailForm.value;

        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case 5005:
        this.submitted = true;
        if (this.gListDetailForm.invalid) {
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;
        //  //commentRemoved(this.gformDS)
        this.saveEmailRecpt();
        this.create();

        this.submitted = false;
        break;

      case 5010:
        if (this.gListDetailForm.invalid) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;

        this.update();

        this.create();
        break;

      case 5015:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;

        this.deleteDiss(this.gformDS.sysSeq);
        this.create();
        break;
      case -1:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;

        this.create();
        break;
      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.gActionDS = this.getChileSelectActions(undefined);
        break;
    }
  }

  FirstRadioGroupOnreturnFunc() {
    if (this.gListDetailForm.controls['groupBased'].value === 1) {
      this.gListDetailForm.controls['FirstRadioGroup'].setValue(1);

      this.gListDetailForm.controls['groupName'].setValidators([
        Validators.required
      ]);
      this.gListDetailForm.controls['username'].setValidators(null);
      this.gListDetailForm.controls['emailAddress'].setValidators(null);

      this.groupBased = false;
      this.userBased = true;
      this.freeText = true;
    } else if (this.gListDetailForm.controls['userBased'].value === 1) {
      this.gListDetailForm.controls['FirstRadioGroup'].setValue(2);

      this.gListDetailForm.controls['groupName'].setValidators(null);
      this.gListDetailForm.controls['username'].setValidators([
        Validators.required
      ]);
      this.gListDetailForm.controls['emailAddress'].setValidators(null);

      this.groupBased = true;
      this.userBased = false;
      this.freeText = true;
    } else if (this.gListDetailForm.controls['freeText'].value === 1) {
      this.gListDetailForm.controls['FirstRadioGroup'].setValue(3);

      this.gListDetailForm.controls['groupName'].setValidators(null);
      this.gListDetailForm.controls['username'].setValidators(null);
      this.gListDetailForm.controls['emailAddress'].setValidators([
        Validators.required
      ]);

      this.groupBased = true;
      this.userBased = true;
      this.freeText = false;
    }

    this.gListDetailForm.controls['groupName'].updateValueAndValidity();
    this.gListDetailForm.controls['username'].updateValueAndValidity();
    this.gListDetailForm.controls['emailAddress'].updateValueAndValidity();
  }

  FirstRadioGroup() {
    //commentRemoved(this.gListDetailForm.controls['FirstRadioGroup'].value);
    if (this.gListDetailForm.controls['FirstRadioGroup'].value === 1) {
      this.gListDetailForm.controls['groupBased'].setValue(1);
      this.gListDetailForm.controls['userBased'].setValue(0);
      this.gListDetailForm.controls['freeText'].setValue(0);

      this.gListDetailForm.controls['grpSysSeq'].setValue('');
      this.gListDetailForm.controls['groupName'].setValue('');
      this.gListDetailForm.controls['userSysSeq'].setValue('');
      this.gListDetailForm.controls['username'].setValue('');
      this.gListDetailForm.controls['emailAddress'].setValue('');

      this.gListDetailForm.controls['groupName'].setValidators([
        Validators.required
      ]);
      this.gListDetailForm.controls['username'].setValidators(null);
      this.gListDetailForm.controls['emailAddress'].setValidators(null);

      this.groupBased = false;
      this.userBased = true;
      this.freeText = true;
    } else if (this.gListDetailForm.controls['FirstRadioGroup'].value === 2) {
      this.gListDetailForm.controls['groupBased'].setValue(0);
      this.gListDetailForm.controls['userBased'].setValue(1);
      this.gListDetailForm.controls['freeText'].setValue(0);

      this.gListDetailForm.controls['grpSysSeq'].setValue('');
      this.gListDetailForm.controls['groupName'].setValue('');
      this.gListDetailForm.controls['userSysSeq'].setValue('');
      this.gListDetailForm.controls['username'].setValue('');
      this.gListDetailForm.controls['emailAddress'].setValue('');

      this.gListDetailForm.controls['groupName'].setValidators(null);
      this.gListDetailForm.controls['username'].setValidators([
        Validators.required
      ]);
      this.gListDetailForm.controls['emailAddress'].setValidators(null);

      this.groupBased = true;
      this.userBased = false;
      this.freeText = true;
    } else if (this.gListDetailForm.controls['FirstRadioGroup'].value === 3) {
      this.gListDetailForm.controls['groupBased'].setValue(0);
      this.gListDetailForm.controls['userBased'].setValue(0);
      this.gListDetailForm.controls['freeText'].setValue(1);

      this.gListDetailForm.controls['grpSysSeq'].setValue('');
      this.gListDetailForm.controls['groupName'].setValue('');
      this.gListDetailForm.controls['userSysSeq'].setValue('');
      this.gListDetailForm.controls['username'].setValue('');
      this.gListDetailForm.controls['emailAddress'].setValue('');

      this.gListDetailForm.controls['groupName'].setValidators(null);
      this.gListDetailForm.controls['username'].setValidators(null);
      this.gListDetailForm.controls['emailAddress'].setValidators([
        Validators.required
      ]);

      this.groupBased = true;
      this.userBased = true;
      this.freeText = false;
    } else {
      this.gListDetailForm.controls['groupBased'].setValue(0);
      this.gListDetailForm.controls['userBased'].setValue(0);
      this.gListDetailForm.controls['freeText'].setValue(0);

      this.gListDetailForm.controls['grpSysSeq'].setValue('');
      this.gListDetailForm.controls['groupName'].setValue('');
      this.gListDetailForm.controls['userSysSeq'].setValue('');
      this.gListDetailForm.controls['username'].setValue('');
      this.gListDetailForm.controls['emailAddress'].setValue('');

      this.groupBased = true;
      this.userBased = true;
      this.freeText = true;
    }

    this.gListDetailForm.controls['groupName'].updateValueAndValidity();
    this.gListDetailForm.controls['username'].updateValueAndValidity();
    this.gListDetailForm.controls['emailAddress'].updateValueAndValidity();
  }

  secondRadioGroupOnreturnFunc() {
    if (this.gListDetailForm.controls['toAddress'].value === 1) {
      this.gListDetailForm.controls['SecondRadioGroup'].setValue(1);
    } else if (this.gListDetailForm.controls['ccAddress'].value === 1) {
      this.gListDetailForm.controls['SecondRadioGroup'].setValue(2);
    } else if (this.gListDetailForm.controls['bccAddress'].value === 1) {
      this.gListDetailForm.controls['SecondRadioGroup'].setValue(3);
    }
  }
  SecondRadioGroup() {
    // debugger
    //commentRemoved(this.gListDetailForm.controls['SecondRadioGroup'].value);
    if (this.gListDetailForm.controls['SecondRadioGroup'].value === 1) {
      this.gListDetailForm.controls['toAddress'].setValue(1);
      this.gListDetailForm.controls['ccAddress'].setValue(0);
      this.gListDetailForm.controls['bccAddress'].setValue(0);
    } else if (this.gListDetailForm.controls['SecondRadioGroup'].value === 2) {
      this.gListDetailForm.controls['toAddress'].setValue(0);
      this.gListDetailForm.controls['ccAddress'].setValue(1);
      this.gListDetailForm.controls['bccAddress'].setValue(0);
    } else if (this.gListDetailForm.controls['SecondRadioGroup'].value === 3) {
      this.gListDetailForm.controls['toAddress'].setValue(0);
      this.gListDetailForm.controls['ccAddress'].setValue(0);
      this.gListDetailForm.controls['bccAddress'].setValue(1);
    } else {
      this.gListDetailForm.controls['toAddress'].setValue(0);
      this.gListDetailForm.controls['ccAddress'].setValue(0);
      this.gListDetailForm.controls['bccAddress'].setValue(0);
    }
    //commentRemoved(this.gListDetailForm.controls['toAddress'].value);
    //commentRemoved(this.gListDetailForm.controls['ccAddress'].value);
    //commentRemoved(this.gListDetailForm.controls['bccAddress'].value);
  }

  saveEmailRecpt() {
    this.store.dispatch<any>(
      this.subtabActions.addEmailRecipientRecord(this.gformDS)
    );
    this.initializeForListDataSet();
  }

  deleteDiss(id) {
    //debugger;
    this.store.dispatch<any>(this.subtabActions.deleteDissociateRecord(id));
  }

  gridAddressCol(e) {
    // debugger;
    if (e.data.groupName != null) {
      return e.data.groupName;
    } else if (e.data.username != null) {
      return e.data.username;
    } else if (e.data.emailAddress != null) {
      return e.data.emailAddress;
    } else {
      return null;
    }
  }
}
