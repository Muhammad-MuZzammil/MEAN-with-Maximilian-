import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { ProductType } from '../product-type';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators, FormControl } from '@angular/forms';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

@Component({
  selector: 'corr-product-type-detail',
  templateUrl: './product-type-detail-rx.component.html',
  styleUrls: []
})
export class ProductTypeDetailComponent extends DetailComponent<ProductType>
  implements OnInit {
  id: number;
  isReadonly: boolean = true;
  // checkValue = false;
  LeTargetControls: any;
  LeTargetFields: any;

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

    this.gObjName = 'Producttype';
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of Producttype-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    this.initializeDataSet();

    this.getDetail();
    // this.gActionDS = this.getSelectActions();
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of Producttype object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      productTypeCode: [
        this.gDetailDS.productTypeCode || '',
        [
          Validators.required,
          Validators.maxLength(16),
          Validators.pattern(regExpressions.alphaPattern)
        ]
      ],
      productTypeName: [
        this.gDetailDS.productTypeName || '',
        [Validators.required, Validators.maxLength(50)]
      ],
      isApplyTenorExt: [this.gDetailDS.isApplyTenorExt || 0],
      noDyzToExtTenor: [this.gDetailDS.noDyzToExtTenor || ''],
      isMadtryDealTenorPeriod: [this.gDetailDS.isMadtryDealTenorPeriod || 0],

      status: [this.gDetailDS.status || ''],

      statusDescr: new FormControl({
        value:
          (this.gDetailDS.statusModel && this.gDetailDS.statusModel.statusDescr
            ? this.gDetailDS.statusModel.statusDescr
            : null) || '',
        disabled: true
      }),
      versionNo: [this.gDetailDS.versionNo || '']
    });
  };

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    // //commentRemoved(e + ' sshahid');

    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      this.gDetailDS.isApplyTenorExt = this.gDetailDS.isApplyTenorExt ? 1 : 0;
      this.gDetailDS.isMadtryDealTenorPeriod = this.gDetailDS
        .isMadtryDealTenorPeriod
        ? 1
        : 0;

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

        this.gDetailDS.isApplyTenorExt = this.gDetailDS.isApplyTenorExt ? 1 : 0;
        this.gDetailDS.isMadtryDealTenorPeriod = this.gDetailDS
          .isMadtryDealTenorPeriod
          ? 1
          : 0;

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

        this.gDetailDS.isApplyTenorExt = this.gDetailDS.isApplyTenorExt ? 1 : 0;
        this.gDetailDS.isMadtryDealTenorPeriod = this.gDetailDS
          .isMadtryDealTenorPeriod
          ? 1
          : 0;

        this.update();
        this.submitted = false;
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }
  }

  /**
   * Checks for No. of Days To Extend Deal Tenor
   * if Condition is ture then No.of Days To Extend Deal Tenor field is editable
   * else its read only
   */

  setConditionalReadonly() {
    const checkCondition = this.gDetailForm.get('isApplyTenorExt').value;
    if (String(checkCondition) === 'true') {
      this.isReadonly = false;
    } else {
      this.isReadonly = true;
      this.gDetailForm.controls['noDyzToExtTenor'].setValue('');
    }
  }

  /**
   * Checks for isApplyTenorExt is 1 or 0
   * if 1 then noDyzToExtTenor is mandatory to be > 0
   * else its not mandatory
   */

  isApplyTenorExt = (e): void => {
    this.setConditionalReadonly();
    this.gDetailDS.isApplyTenorExt = e.value ? 1 : 0;
    // //commentRemoved("1111111111111111111111111   " + this.checkValue);
    // if(this.checkValue === true)
    // {
    //   //commentRemoved("aaaaaaaa");

    // }
    // if(this.checkValue === false)
    // {
    //   //commentRemoved("bbbbbbbb");
    // }
    // if (e.value === 0) {
    //   this.isReadonly= false;
    //   this.gDetailDS.noDyzToExtTenor = null;
    // } else {
    //   this.isReadonly = true;
    // }
  };

  /**
   * Checks for isMadtryDealTenorPeriod is 1 or 0
   * if 1 then tenor period is mandatory to be > 0
   * else its not mandatory to be > 0
   */

  isMadtryDealTenorPeriod = (e): void => {
    this.gDetailDS.isMadtryDealTenorPeriod = e.value ? 1 : 0;
  };
}
