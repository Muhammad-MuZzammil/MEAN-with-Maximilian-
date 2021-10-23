import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChild,
  ElementRef
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import {
  FormGroup,
  FormBuilder,
  Validators,
  FormControl
} from '@angular/forms';
import { element } from '@angular/core/src/render3';

import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';

import { DxDataGridComponent, DxTextAreaComponent } from 'devextreme-angular';

import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';

import { from } from 'rxjs';

import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

import { Messageworkflow } from '../message-work';
import { DealActionLookupComponent } from '../deal-action-lookup/deal-action-lookup.component';
import { MessagetokenLookupComponent } from '../messagetoken-lookup/messagetoken-lookup.component';

@Component({
  selector: 'corr-message-workflow-detail',
  templateUrl: './message-workflow-detail.component.html',
  styleUrls: ['./message-workflow-detail.component.scss']
})
export class MessageWorkflowDetailComponent
  extends DetailComponent<Messageworkflow>
  implements OnInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @ViewChild('msgSubject') msgSubject: DxTextAreaComponent;
  @ViewChild('msgDetail') msgDetail: DxTextAreaComponent;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  @select(['common', 'isNewRecord']) isNewRecord$;
  // @select(['common', 'csDetailData']) csDetaildata$;
  @select(['common', 'csDetailData']) childDetailDS$;
  dealTypeTargetControls: any;
  dealTypeTargetFields: any;
  slectLeError: boolean;
  msgTokenTargetControls: any;
  msgTokenTargetFields: any;
  lookupControlsMAp = {};
  msgTokenSubTargetControls: any;
  msgTokenSubTargetFields: any;
  prevData = '';
  prevMsgData = '';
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

*@param {DialogService}The DialogService is an Angular service that provides API calls 
*which are used to create Dialog instances dynamically.
*This means that the service helps create Dialog instances from TypeScript based on user 
*interactions and without the need to define the component in a template.
*
*@param {FormBuilder} Creates an AbstractControl from a user-specified configuration.
*The FormBuilder provides syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. 
*It reduces the amount of boilerplate needed to build complex forms.
*
  Super
 * @param {store}
*@param {commonActions} 
 * @param {activatedRoute} 
 * @param {router} 
 * @param {route} 
 */

  DealTypeList: any;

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
    this.gObjName = 'Messageworkflow';

    this.childDetailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      if (data) {
        this.gDetailDS = data;
        this.initializeDataSet();
      }
    });

    this.obsLookupResultSet = this.lookupResultSet$.subscribe(data => {
      // ////commentRemoved
      if (data === 'lookupResultSet' || data === undefined) {
        return;
      }
      if (data.msgSubject) {
        this.gDetailDS.msgSubject =
          this.prevData + ' [' + data.msgSubject + ']';
        this.gDetailForm.controls['msgSubject'].setValue(
          this.gDetailDS.msgSubject
        );

        this.msgSubject.instance.focus();
      } else if (data.msgDetail) {
        this.gDetailDS.msgDetail =
          this.prevMsgData + ' [' + data.msgDetail + ']';
        this.gDetailForm.controls['msgDetail'].setValue(
          this.gDetailDS.msgDetail
        );

        this.msgDetail.instance.focus();
      }
    });
  }

  ngOnInit() {
    this.dealTypeTargetControls =
      'dealActionSysSeq,taskDesc,taskId,dlType,fromStatus,toStatus';
    this.dealTypeTargetFields =
      'sysSeq,taskDesc,dlType,taskId,fromStatus,toStatus';
    this.lookupControlsMAp['dealtype'] = [
      this.dealTypeTargetControls,
      this.dealTypeTargetFields
    ];

    this.msgTokenSubTargetControls = 'tokenSysSeq, msgSubject , tokenDescr';
    this.msgTokenSubTargetFields = 'sysSeq, tokenCode ,tokenDescr';
    this.lookupControlsMAp['msgtoken'] = [
      this.msgTokenSubTargetControls,
      this.msgTokenSubTargetFields
    ];

    this.msgTokenTargetControls = 'tokenSysSeq, msgDetail , tokenDescr';
    this.msgTokenTargetFields = 'sysSeq, tokenCode ,tokenDescr';
    this.lookupControlsMAp['msgtoken1'] = [
      this.msgTokenTargetControls,
      this.msgTokenTargetFields
    ];

    this.lookupComponents = [
      new ComponentItem('dealtype', DealActionLookupComponent, {
        additionalUrl: '/lookupForDealAction',
        lookupUrl: '/messageworkflow',
        targetControls: this.dealTypeTargetControls,
        targetFields: this.dealTypeTargetFields
      }), // This should be dealtype Lookup
      new ComponentItem('msgtoken', MessagetokenLookupComponent, {
        additionalUrl: '/lookupForMsgTkn',
        lookupUrl: '/messageworkflow',
        targetControls: this.msgTokenSubTargetControls,
        targetFields: this.msgTokenSubTargetFields
      }),
      new ComponentItem('msgtoken1', MessagetokenLookupComponent, {
        additionalUrl: '/lookupForMsgTkn',
        lookupUrl: '/messageworkflow',
        targetControls: this.msgTokenTargetControls,
        targetFields: this.msgTokenTargetFields
      })
    ];

    this.DealTypeList = this.getDealTypeList();
    this.getDetail();
    this.initializeDataSet();
  }
  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of Lgd object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      templateCode: [
        this.gDetailDS.templateCode || '',
        [Validators.required, Validators.maxLength(16)]
      ],
      templateDesc: [
        this.gDetailDS.templateDesc || '',
        [Validators.required, Validators.maxLength(35)]
      ],
      dealTypeName: [this.gDetailDS.dealTypeName || 0],

      dealActionSysSeq: [this.gDetailDS.dealActionSysSeq || ''],

      dealTypeSysSeq: [
        this.gDetailDS.dealTypeSysSeq || '',
        Validators.required
      ],

      dealTypeCode: [this.gDetailDS.dealTypeCode || ''],

      dlTypeSysSeq: [this.gDetailDS.dlTypeSysSeq || ''],

      // fromStatusDescr: [
      //   this.gDetailDS.fromStatusDescr || '',
      //   Validators.required
      // ],
      taskDesc: [this.gDetailDS.taskDesc || '', Validators.required],
      taskId: [this.gDetailDS.taskId || ''],
      // toStatusDescr: [this.gDetailDS.toStatusDescr || '', Validators.required],

      disabled: [this.gDetailDS.disabled || 0],

      fromStatus: [this.gDetailDS.fromStatus || ''],

      toStatus: [this.gDetailDS.toStatus || ''],

      tokenSysSeq: [this.gDetailDS.tokenSysSeq || ''],

      tokenCode: [this.gDetailDS.tokenCode || ''],

      tokenDescr: [this.gDetailDS.tokenDescr || ''],

      msgSubject: [this.gDetailDS.msgSubject || '', Validators.required],

      msgDetail: [this.gDetailDS.msgDetail || '', Validators.required],

      status: [this.gDetailDS.status || 10],

      generateEmail: [this.gDetailDS.generateEmail || 0],

      versionNo: [this.gDetailDS.versionNo || ''],

      statusDescr: [this.gDetailDS.statusDescr || '']

      // statusDescr: new FormControl({
      //   value: this.gDetailDS.statusDescr || '',
      //   disabled: true
      // })
    });
  };
  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    if (e !== undefined && e === 'save') {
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
      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.save();
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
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

  setGenerateEmail = (e): void => {
    // this.gDetailDS.generateEmail =
    this.gDetailForm.controls['generateEmail'].setValue(e.value ? 1 : 0);
  };
  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Message detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupDealType = (Id: string) => {
    this.slectLeError = false;
    if (this.gDetailForm.controls['dealTypeSysSeq'].value === '') {
      // ////commentRemoved
      this.slectLeError = true;
      return;
    }
    //commentRemoved(this.gDetailForm.controls['dealTypeSysSeq'].value, 'valueee');
    this.store.getState().common.csLookupObject.lookupArgs = {
      // here the code is being set in lookupArgs object.
      searchedText: this.gDetailForm.controls['taskDesc'].value,
      dlType: this.gDetailForm.controls['dealTypeSysSeq'].value
      // this.gDetailForm.controls[''].setValue
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Message detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */
  ShowLookupMsgToken = (Id: string) => {
    this.prevData = this.gDetailForm.controls['msgSubject'].value;

    this.slectLeError = false;
    if (this.gDetailForm.controls['dealTypeSysSeq'].value === '') {
      // ////commentRemoved
      this.slectLeError = true;
      return;
    }
    //commentRemoved(this.gDetailForm.controls['dealTypeName']);
    this.store.getState().common.csLookupObject.lookupArgs = {
      // here the code is being set in lookupArgs object.
      // searchedText: this.gDetailForm.controls['fromStatusDescr'].value

      dealTypeSysSeq: this.gDetailForm.controls['dealTypeSysSeq'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };
  ShowLookupMsgDetailToken = (Id: string) => {
    this.prevMsgData = this.gDetailForm.controls['msgDetail'].value;

    this.slectLeError = false;
    if (this.gDetailForm.controls['dealTypeSysSeq'].value === '') {
      // ////commentRemoved
      this.slectLeError = true;
      return;
    }
    //commentRemoved(this.gDetailForm.controls['dealTypeName']);
    this.store.getState().common.csLookupObject.lookupArgs = {
      // here the code is being set in lookupArgs object.
      // searchedText: this.gDetailForm.controls['fromStatusDescr'].value

      dealTypeSysSeq: this.gDetailForm.controls['dealTypeSysSeq'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  selectRecord(event) {
    //commentRemoved(event.itemData, 'Event');
    // dealTypeName:event.
    this.gDetailForm.controls['dealTypeName'].setValue(event.itemData.val);
    this.gDetailForm.controls['dealTypeCode'].setValue(event.itemData.value);
  }

  /**
   * getDealTypeList() contains all deal Type select box values
   */
  getDealTypeList = (): any => {
    return [
      { id: 1, val: 'Transaction', value: 'T' },
      { id: 2, val: 'Transaction Amendment', value: 'TA' },
      { id: 3, val: 'Participation Bought', value: 'PB' },
      { id: 4, val: 'Participation Bought Amendment', value: 'PBA' },
      { id: 5, val: 'Distribution', value: 'D' },
      { id: 6, val: 'Distribution Amendment', value: 'DA' },
      { id: 13, val: 'Maturity Schedule', value: 'MS' }
    ];
  };
}
