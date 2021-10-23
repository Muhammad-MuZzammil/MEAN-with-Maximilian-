import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { CustomerGroup } from '../customer-group';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators, FormControl } from '@angular/forms';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';

@Component({
  selector: 'corr-customer-group-detail',
  templateUrl: './customer-group-detail-rx.component.html',
  styleUrls: []
})
export class CustomerGroupDetailComponent extends DetailComponent<CustomerGroup>
  implements OnInit, OnDestroy {
  @select(['common', 'csDetailData']) detailDSData$;

  id: number;

  allowed = [1, 2, 3];
  LeTargetControls: any;
  LeTargetFields: any;
  values: any;
  obsDetailDS: any;
  // objName: string;
  // objLookupName: string;
  textModeValue = 'ALPHA';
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

    this.gObjName = 'CustomerGroup';
    // this.obsDetailDS = this.detailDSData$.subscribe(data => {
    //   // //commentRemoved(data);
    //   if (data !== null) {
    //     this.gDetailDS = data;

    //     this.initializeDataSet();
    //   }
    // });
  }

  /** this function fiter action based on user privelege and current record status.
   *
   * @param status current record status like Entered, Modify, Verified etc.
   */

  getSelectActions(status) {
    // let stsFlag = false
    //commentRemoved(this.allowed, this.gDetailDS);
    if (
      this.allowed !== undefined &&
      this.allowed.includes(this.gDetailDS.sysSeq)
    ) {
      ////commentRemoved
      return [
        { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
        { prvValue: 10, action: this.corrLocalize(TaskConstant.CREATENEW) }
      ];
    }

    return super.getSelectActions(status);
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of CustomerGroup-component like initialize
   * Dataset and Fields.
   *
   */

  ngOnInit() {
    this.LeTargetControls = 'sysSeq, customerGroupCode, customerGroupName';
    this.LeTargetFields = 'sysSeq, customerGroupCode, customerGroupName';
    this.getDetail();

    this.initializeDataSet();

    //  this.gActionDS = this.getSelectActions(status);

    // Reading with snapshot but it will create problem because don't reload component it only changes route
    // params because we read from the initial snapshot and so we don’t have access to the update routed params.

    // const routeParams = this.route.snapshot.params.id;

    // Reading route params via subscribe
    // this.route.params.subscribe((rParams) => {
    //     this.id = rParams.id;
    //     });
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of CustomerGroup object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [
        this.gDetailDS.sysSeq || '',
        [Validators.max(99999), Validators.required, Validators.min(0)]
      ],
      customerGroupCode: [
        this.gDetailDS.customerGroupCode || '',
        [
          Validators.required,
          Validators.maxLength(16),
          Validators.pattern(this.regExpressions.alphaPattern)
        ]
      ],
      customerGroupName: [
        this.gDetailDS.customerGroupName || '',
        [Validators.required, Validators.maxLength(35)]
      ],
      status: [this.gDetailDS.status || ''],

      statusDescr: new FormControl({
        value:
          this.gDetailDS.statusModel && this.gDetailDS.statusModel.statusDescr
            ? this.gDetailDS.statusModel.statusDescr
            : null || '',
        disabled: true
      }),
      versionNo: [this.gDetailDS.versionNo || '']
    });
    //commentRemoved(this.gDetailDS.sysSeq + 'aaaaaaaaa');
  };
  /**
   * This method use to restrict input field ,Allow only intiger Values
   * @param event
   */
  keyPress(event: any) {
    const pattern = /[0-9\ ]/;

    let inputChar = String.fromCharCode(event.charCode);
    if (event.keyCode != 8 && !pattern.test(inputChar)) {
      event.preventDefault();
      // //commentRemoved(event.data.values);
    }
  }
  /**
   * This method use to convert string value to intiger value
   * @param event
   */
  onKey(event: any) {
    this.values = parseInt(event.target.value);
    //commentRemoved(this.values);
  }
}
