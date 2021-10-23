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
import { CU } from '../cu';
import {
  FormGroup,
  FormBuilder,
  Validators,
  FormControl
} from '@angular/forms';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { LegalentityLookupComponent } from '../../legalentity/legalentity-lookup/legalentity-lookup.component';
/**
 * CU = Controlling Unit
 */

@Component({
  selector: 'corr-cu-detail',
  templateUrl: './cu-detail-rx.component.html',
  styleUrls: []
})
export class CuDetailComponent extends DetailComponent<CU>
  implements OnInit, OnDestroy {
  id: number;
  lookupControlsMAp = {};
  leTargetControls: any;
  leTargetFields: any;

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
    private formBuilder: FormBuilder,
    public dialogService: DialogService
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.gObjName = 'CU';
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of CU-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    this.leTargetControls = 'leSysSeq,leCode,leName';
    this.leTargetFields = 'sysSeq,leCode,leName';
    this.lookupControlsMAp['LELookup'] = [
      this.leTargetControls,
      this.leTargetFields
    ];

    this.lookupComponents = [
      new ComponentItem('LELookup', LegalentityLookupComponent, {
        lookupUrl: '/legalentity',
        targetControls: this.leTargetControls,
        targetFields: this.leTargetFields
      })
    ];

    this.getDetail();
    this.initializeDataSet();
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of CU object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      cuCode: [
        this.gDetailDS.cuCode || '',
        [
          Validators.required,
          Validators.pattern(regExpressions.alphaPattern),
          Validators.maxLength(16)
        ]
      ],
      cuName: [
        this.gDetailDS.cuName || '',
        [Validators.required, Validators.maxLength(35)]
      ],

      versionNo: [this.gDetailDS.versionNo || ''],

      leSysSeq: [this.gDetailDS.leSysSeq || ''],
      leCode: [this.gDetailDS.leCode || '', Validators.required],
      leName: [this.gDetailDS.leName || '', Validators.required],
      status: [this.gDetailDS.status || ''],
      statusDescr: [this.gDetailDS.statusDescr || '']
      // statusDescr: new FormControl({
      //   value: this.gDetailDS.statusDescr || '',
      //   disabled: true
      // })
    });
  };

  /** LE stands for Legal Entity */
  ShowLookupLegalEntity = (lookupId: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['leCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };
}
