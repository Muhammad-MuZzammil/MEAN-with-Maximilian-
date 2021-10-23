import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { Collateral } from '../collateral';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import {
  FormBuilder,
  Validators,
  FormGroup,
  FormControl
} from '@angular/forms';
import ArrayStore from 'devextreme/data/array_store';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { collectExternalReferences } from '@angular/compiler';
import { NgIf } from '@angular/common';

@Component({
  selector: 'corr-collateral-detail',
  templateUrl: './collateral-detail-rx.component.html',
  styleUrls: []
})
export class CollateralDetailComponent extends DetailComponent<Collateral>
  implements OnInit, OnDestroy {
  id: number;

  textModeValue = 'ALPHA';
  gridControllingUnitDS: any;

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
    private formBuilder: FormBuilder,
    public dialogService: DialogService
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.gObjName = 'Collateral';
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of Collateral-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    this.detailDS$.subscribe(() => {
      this.gridControllingUnitDS = new ArrayStore({
        data: this.store.getState().common.csDetailData[0].controllingUnitsList,
        key: 'sysSeq'
      });
    });

    this.getDetail();
    this.initializeDataSet();
  }

  /**Not in Use
   */

  updateColReduceFromTransAmount = e => {
    this.gDetailDS.colReduceFromTransAmount = e.value ? 1 : 0;
  };

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of Collateral object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      colCode: [
        this.gDetailDS.colCode || '',
        [
          Validators.required,
          Validators.pattern(regExpressions.alphaPattern),
          Validators.maxLength(16)
        ]
      ],
      colName: [
        this.gDetailDS.colName || '',
        [Validators.required, Validators.maxLength(35)]
      ],
      colInterfaceCode: [this.gDetailDS.colInterfaceCode || ''],
      colReduceFromTransAmount: [this.gDetailDS.colReduceFromTransAmount || 0],
      colPercentColAmtToReduceFromTrans: [
        this.gDetailDS.colPercentColAmtToReduceFromTrans || '',
        [
          Validators.min(0),
          Validators.max(100),
          Validators.pattern(regExpressions.percentWithThreeFraction)
        ]
      ],

      versionNo: [this.gDetailDS.versionNo || ''],

      status: [this.gDetailDS.status || ''],

      // statusDescr: [this.gDetailDS.statusDescr || '']
      statusDescr: new FormControl({
        value:
          this.gDetailDS.statusModel && this.gDetailDS.statusModel.statusDescr
            ? this.gDetailDS.statusModel.statusDescr
            : null || '',
        disabled: true
      })
    });
  };

  // setConditionalValidation() {
  //   const dependant = this.gDetailForm.get('colReduceFromTransAmount').value;
  //   const depended = this.gDetailForm.get('colInterfaceCode');

  //   if (String(dependant) === 'true') {
  //     depended.setValidators([Validators.required]);
  //     depended.updateValueAndValidity();
  //   } else {
  //     depended.clearValidators();
  //     depended.updateValueAndValidity();
  //   }
  // }

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    if (e !== undefined && e === 'save') {
      // this.setConditionalValidation();
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      this.gDetailDS.colReduceFromTransAmount = this.gDetailDS
        .colReduceFromTransAmount
        ? 1
        : 0;

      this.save();
      this.submitted = false;
      return;
    }
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        // this.setConditionalValidation();
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.gDetailDS.colReduceFromTransAmount = this.gDetailDS
          .colReduceFromTransAmount
          ? 1
          : 0;

        this.save();
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        // this.setConditionalValidation();
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.gDetailDS.colReduceFromTransAmount = this.gDetailDS
          .colReduceFromTransAmount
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

  setReferrerRequired = (e): void => {
    this.gDetailDS.colReduceFromTransAmount = e.value ? 1 : 0;
  };
}
