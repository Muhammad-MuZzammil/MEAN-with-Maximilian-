import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { CounterPartyTier } from '../counterparty-tier';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators, FormControl } from '@angular/forms';
import { MustMatch } from 'app/modules/common/services/validation.service';

@Component({
  selector: 'corr-counterparty-tier-detail',
  templateUrl: './counterparty-tier-detail-rx.component.html',
  styleUrls: []
})
export class CounterpartyTierDetailComponent
  extends DetailComponent<CounterPartyTier>
  implements OnInit {
  id: number;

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

    this.gObjName = 'Cptype';
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of CounterPartyTier-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    this.LeTargetControls = 'sysSeq,cptierCode, cptierName';
    this.LeTargetFields = 'sysSeq,cptierCode, cptierName';

    this.getDetail();
    this.initializeDataSet();
    // this.gActionDS = this.getSelectActions();
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of CounterPartyTier object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group(
      {
        sysSeq: [this.gDetailDS.sysSeq || ''],
        cptierCode: [
          this.gDetailDS.cptierCode || '',
          [
            Validators.required,
            Validators.maxLength(16),
            Validators.pattern(this.regExpressions.alphaPattern)
          ]
        ],
        cptierName: [
          this.gDetailDS.cptierName || '',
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
      }

      // ,
      // {
      //   validator: MustMatch('password', 'confirmPassword')
      // }
    );
  };
}
