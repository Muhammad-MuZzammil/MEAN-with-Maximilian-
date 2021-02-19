import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy
} from '@angular/core';
import notify from 'devextreme/ui/notify';
import { ListComponent } from 'app/modules/common/components/CoreScripts/list.component';
import { ApplicableFee } from './applicable-fee';
import { select, NgRedux } from '@angular-redux/store';
import { FormGroup, FormBuilder, Validators } from '@angular/forms';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { RiskFeeTypeLookupComponent } from '../../risk-fee-type/risk-fee-type-lookup/risk-fee-type-lookup.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { ListDetailComponent } from 'app/modules/common/components/CoreScripts/list-detail.component';

@Component({
  selector: 'corr-applicable-fee',
  templateUrl: './applicable-fee-rx.component.html',
  styleUrls: []
  // providers: [ FormBuilder ]
})
export class ApplicableFeeComponent extends ListDetailComponent<ApplicableFee>
  implements OnInit, OnDestroy {
  @select(['common', 'csListData']) addlistDS$;
  @select(['common', 'csLookupObject', 'listResultSet']) DetaillookupResultSet$;
  // listActions: any;
  gActionDS: any;

  submitted = false;
  riskFeeTargetControls: any;
  riskFeeTargetFields: any;
  lookupControlsMAp = {};
  id: number;

  j: number;
  isUpdate: boolean;
  isInterestFee: any;
  isMandatory: any;
  gLocalListDS: any = new Object() as ApplicableFee;
  gAddLocalListDS: any = new Object() as ApplicableFee;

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
 * @param {commonActions} 
 * @param {activatedRoute} 
 * @param {router} 
 * @param {route} 
 */

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    private listFormBuilder: FormBuilder
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.lookupResultSet$.subscribe(data => {
      this.gLocalListDS = this.UpdateDetailDataSet(this.gLocalListDS, data);
      this.initializeListDataSet();
      ////commentRemoved
    });
    // this.addlistDS$.subscribe((data) => {
    // this.gAddListDS = data;
    // });
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of ApplicableFee-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    this.riskFeeTargetControls =
      'riskFeeTypeSysSeq,riskFeeTypeName,riskFeeTypeCode,isInterestFee';
    this.riskFeeTargetFields =
      'sysSeq,riskFeeTypeName,riskFeeTypeCode,isInterestFee';
    this.lookupControlsMAp['riskfeetypelookup'] = [
      this.riskFeeTargetControls,
      this.riskFeeTargetFields
    ];
    this.gActionDS = this.getSelectActions();

    this.isUpdate = false;
    this.gListURL = '/applicablefee';

    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
    this.lookupComponents = [
      new ComponentItem('riskfeetypelookup', RiskFeeTypeLookupComponent, {
        lookupUrl: '/riskfeetype',
        targetControls: this.riskFeeTargetControls,
        targetFields: this.riskFeeTargetFields
      })
    ];

    this.gLocalListDS.isMandatory = 0;

    //   this.initializeListDataSet();
  }

  get l() {
    return this.gListDetailForm.controls;
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of ApplicableFee object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeListDataSet = () => {
    this.gListDetailForm = this.listFormBuilder.group({
      sysSeq: [this.gLocalListDS.sysSeq || ''],
      recSysSeq: [this.gLocalListDS.recSysSeq || ''],

      riskFeeTypeSysSeq: [this.gLocalListDS.riskFeeTypeSysSeq || ''],
      riskFeeTypeCode: [this.gLocalListDS.riskFeeTypeCode || ''],
      riskFeeTypeName: [
        this.gLocalListDS.riskFeeTypeName || '',
        Validators.required
      ],
      isInterestFee: [this.gLocalListDS.isInterestFee || ''],
      isMandatory: [this.gLocalListDS.isMandatory || 0]
    });
  };

  /*----------------List Component Actions------------------*/
  /** this function fiter action based on user privelege and current record status.
   *
   * @param status current record status like Entered, Modify, Verified etc.
   */

  getSelectActions = (): any => {
    return [
      { id: 1, val: this.corrLocalize(TaskConstant.BACK) },
      { id: 2, val: this.corrLocalize(TaskConstant.UPDATE) },
      { id: 3, val: this.corrLocalize(TaskConstant.SAVE) },
      { id: 4, val: this.corrLocalize(TaskConstant.CLEAR) }
    ];
  };

  // onSubmit(e) {
  //   ////commentRemoved

  //   switch (e.itemData.id) {
  //     case 1:
  //       //this.gLocalListDS = this.gDetailForm.value;
  //       this.showGrid();
  //       break;

  //     case 2:
  //       if (this.isUpdate === true) {
  //         ////commentRemoved
  //         // this.gLocalListDS = this.gDetailForm.value;
  //         this.update();
  //       }
  //       break;

  //     case 3:
  //       if (this.isUpdate === false) {
  //         ////commentRemoved
  //         //////commentRemoved
  //         // this.gLocalListDS = this.gDetailForm.value;
  //         this.save();
  //       }
  //       break;

  //     case 4:
  //       // this.gLocalListDS = this.gDetailForm.value;
  //       this.clear();
  //       break;

  //     default:
  //       this.getSelectActions();
  //       break;
  //   }
  // }

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gListDetailForm.invalid) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gLocalListDS = this.gListDetailForm.value;

      this.gLocalListDS.isInterestFee = this.gLocalListDS.isInterestFee ? 1 : 0;
      this.gLocalListDS.isMandatory = this.gLocalListDS.isMandatory ? 1 : 0;

      this.save();
      this.initializeListDataSet();
      this.submitted = false;
      return;
    }
    ////commentRemoved

    switch (e.itemData.id) {
      case 1:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gLocalListDS = this.gListDetailForm.value;
        this.gLocalListDS.isInterestFee = this.gLocalListDS.isInterestFee
          ? 1
          : 0;
        this.gLocalListDS.isMandatory = this.gLocalListDS.isMandatory ? 1 : 0;
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case 2:
        if (this.isUpdate === true) {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          ////commentRemoved
          this.gLocalListDS = this.gListDetailForm.value;
          this.gLocalListDS.isInterestFee = this.gLocalListDS.isInterestFee
            ? 1
            : 0;
          this.gLocalListDS.isMandatory = this.gLocalListDS.isMandatory ? 1 : 0;
          this.update();
          this.initializeListDataSet();
        } else {
          notify(
            'New Record. Record is not present in the list',
            'success',
            3000
          );
        }
        break;

      case 3:
        if (this.isUpdate === false) {
          ////commentRemoved
          ////commentRemoved
          this.submitted = true;
          if (this.gListDetailForm.invalid) {
            return;
          }
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gLocalListDS = this.gListDetailForm.value;
          this.gLocalListDS.isInterestFee = this.gLocalListDS.isInterestFee
            ? 1
            : 0;
          this.gLocalListDS.isMandatory = this.gLocalListDS.isMandatory ? 1 : 0;
          this.save();
          this.initializeListDataSet();
          this.submitted = false;
        } else {
          notify('Existing record', 'success', 3000);
        }
        break;

      case 4:
        this.gLocalListDS = this.gListDetailForm.value;
        this.gLocalListDS.isInterestFee = this.gLocalListDS.isInterestFee
          ? 1
          : 0;
        this.gLocalListDS.isMandatory = this.gLocalListDS.isMandatory ? 1 : 0;
        this.clear();
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.getSelectActions();
        break;
    }
  }
  /*----------------List Component Actions End------------------*/
  /**
   * Data source of mandatoryFee
   */

  displayValue = id => {
    switch (id) {
      case '0':
        return 'No';
      case '1':
        return 'Yes';

      default:
        return 'null';
    }
  };

  mandatoryFee = (e): void => {
    this.gLocalListDS.isMandatory = e.value ? 1 : 0;
  };

  ShowLookupRiskFee = (lookupId: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gListDetailForm.controls['riskFeeTypeName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide to Save the record
   *
   */

  save = () => {
    this.j = 0;
    for (let i in this.gListDS) {
      if (
        this.gLocalListDS.riskFeeTypeCode == this.gListDS[i].riskFeeTypeCode
      ) {
        this.j = 1;
        //this.gLocalListDS= null;
        this.initializeListDataSet();
        break;
      }
    }

    if (this.j === 0) {
      this.gAddLocalListDS.riskFeeTypeSysSeq = this.gLocalListDS.riskFeeTypeSysSeq;
      this.gAddLocalListDS.isMandatory = this.gLocalListDS.isMandatory;
      this.store.dispatch<any>(
        this.commonActions.addChildRecord(this.gAddLocalListDS)
      );
      //  this.gLocalListDS=null;
      this.initializeListDataSet();
      /// this.store.dispatch<any>(this.commonActions.addRecord(this.gListDS));
      // notify('Add successfully', 'success', 3000);
      ////commentRemoved

      this.gListDS = null;
    } else {
      ////commentRemoved

      notify('Already Exist', 'success', 3000);
    }
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide  to Delete the record
   */

  delete = e => {
    // const currentRecord = this.dxDataList.instance.getSelectedRowsData();
    // if (
    //   currentRecord === null ||
    //   currentRecord === undefined ||
    //   currentRecord[0] === undefined
    // ) {
    //   return;
    // }

    // this.store.dispatch<any>(
    //   this.commonActions.deleteChildRecord(currentRecord[0].sysSeq)
    // );
    if (e.data.sysSeq === null || e.data.sysSeq === undefined) {
      return;
    }
    this.store.dispatch<any>(
      this.commonActions.deleteChildRecord(e.data.sysSeq)
    );
    // notify('Deleted successfully', 'success', 3000);
  };

  deleteAll = () => {};

  /**This action is enable after performing  Modify / verified action.
   * this function provide  to Update the record
   */

  update = () => {
    this.store.dispatch<any>(
      this.commonActions.updateChildRecord(this.gLocalListDS)
    );
    // notify('Updated successfully', 'success', 3000);
    this.isUpdate = false;
  };

  /**A loadData function that is executed after a record  is updated in List.
   * this function provide us to loadData in list.
   */

  loadData = (e): void => {
    this.isUpdate = true;
    //commentRemoved(e);
    this.gLocalListDS = e.key;
    this.initializeListDataSet();
    // dataSet = this.gListDetailForm.value;

    //commentRemoved(this.gLocalListDS);
  };

  /**This action is enable after performing Create New / Modify action.
   * its check if there is any record exist then load first record of current list, otherwise
   * move to list Component
   */

  clear = () => {
    //  this.gLocalListDS.riskFeeTypeSysSeq = null;
    // this.gLocalListDS = new Object() as RiskFeeType;

    this.gLocalListDS.riskFeeTypeName = null;
    this.gLocalListDS.isInterestFee = 0;
    this.gLocalListDS.isMandatory = 0;

    this.isUpdate = false;
  };

  InterestFee = (e): void => {
    this.gLocalListDS.isInterestFee = e.value ? 1 : 0;

    //commentRemoved(this.gLocalListDS.isInterestFee);
  };
}
