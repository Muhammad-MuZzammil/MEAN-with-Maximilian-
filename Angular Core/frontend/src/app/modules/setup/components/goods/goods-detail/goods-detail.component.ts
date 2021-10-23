import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';

import { NgRedux } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, FormControl, Validators } from '@angular/forms';

import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { StatusModel } from 'app/modules/common/models/status';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

import { delay } from 'rxjs/operators';

import { Goods } from '../goods';

@Component({
  selector: 'corr-goods-detail',
  templateUrl: './goods-detail.component-rx.html',
  styleUrls: []
})
export class GoodsDetailComponent extends DetailComponent<Goods>
  implements OnInit, OnDestroy {
  id: number;

  gdsTargetControls: any;
  gdsTargetFields: any;

  // bjName: string;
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

    this.gObjName = 'Goods';
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of Goods-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    this.getDetail();
    this.initializeDataSet();
    this.gActionDS.gdsIsRequiredComments = 0;
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of Goods object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      gdsCode: [
        this.gDetailDS.gdsCode || '',
        [
          Validators.required,
          Validators.pattern(this.regExpressions.alphaPattern)
        ]
      ],
      gdsName: [this.gDetailDS.gdsName || '', Validators.required],
      gdsInterfaceCode: [this.gDetailDS.gdsInterfaceCode || ''],
      gdsIsRequiredComments: [this.gDetailDS.gdsIsRequiredComments || 0],
      status: [this.gDetailDS.status || ''],
      // statusDescr: [this.gDetailDS.statusDescr || ''],
      statusDescr: new FormControl({
        value:
          this.gDetailDS.statusModel && this.gDetailDS.statusModel.statusDescr
            ? this.gDetailDS.statusModel.statusDescr
            : null || '',
        disabled: true
      }),
      versionNo: [this.gDetailDS.versionNo || 0]
    });
  };
  InvalidControlsInForm() {
    //delay(300);
    const invalid = [];
    const erroMessages = [];
    const controls = this.gDetailForm.controls;

    for (const name in controls) {
      if (controls[name].invalid) {
        //
        //erroMessages.push(controls[name].errors)
        invalid.push(name);
        //commentRemoved(document.getElementById('div' + name));
      }
    }
    ////commentRemoved(erroMessages.push(controls[name].errors))
    return invalid;
  }
  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        //commentRemoved(this.f.gdsCode.errors);
        //commentRemoved(this.InvalidControlsInForm());
        ////commentRemoved(document.getElementById("divgdsName"))
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      this.gDetailDS.gdsIsRequiredComments = this.gDetailDS
        .gdsIsRequiredComments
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
          //commentRemoved(this.InvalidControlsInForm());
          //  //commentRemoved(document.getElementById("divgdsName"))
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.gDetailDS.gdsIsRequiredComments = this.gDetailDS
          .gdsIsRequiredComments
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

        this.gDetailDS.gdsIsRequiredComments = this.gDetailDS
          .gdsIsRequiredComments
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

  updateGdsIsRequiredComments = e => {
    this.gDetailDS.gdsIsRequiredComments = e.value ? 1 : 0;
  };
}
