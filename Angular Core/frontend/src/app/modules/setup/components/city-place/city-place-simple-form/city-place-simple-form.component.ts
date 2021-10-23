import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  AfterViewInit,
  OnDestroy
} from '@angular/core';
import {
  FormGroup,
  FormBuilder,
  Validators,
  FormControl
} from '@angular/forms';
import { SimpleComponent } from 'app/modules/common/components/CoreScripts/simple.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { CityPlace } from '../city-place';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';

import notify from 'devextreme/ui/notify';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';

@Component({
  selector: 'corr-city-place-simple-form',
  templateUrl: './city-place-simple-form.component.html',
  styleUrls: []
})
export class CityPlaceSimpleFormComponent extends LookupComponent<CityPlace>
  implements OnInit, AfterViewInit, OnDestroy {
  @select(['common', 'csChildDetailData']) childDetailDS$;
  gDetailDS: any = new Object() as CityPlace;

  cityPlaceForm: FormGroup;
  submitted = false;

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
  regExpressions: any = regExpressions;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    private formBuilder: FormBuilder
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      activatedRoute,
      'City / Place'
    );
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of CityPlace object simple-form component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.cityPlaceForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || 0],
      cpCode: [
        this.gDetailDS.cpCode || '',
        [
          Validators.required,
          Validators.maxLength(3),
          Validators.pattern(this.regExpressions.alphaPattern)
        ]
      ],
      cpName: [this.gDetailDS.cpName || '', Validators.required],
      province: [this.gDetailDS.province || ''],
      syctrySysSeqSeq: [this.gDetailDS.ctrySysSeq || ''],

      status: [this.gDetailDS.status || ''],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      // statusDescr: new FormControl({
      //   value: this.gDetailDS.statusDescr || '',
      //   disabled: true
      // }),

      versionNo: [this.gDetailDS.versionNo || '']
    });
  };
  // ngOnInit() {
  //   this.initializeDataSet();
  // }

  /**A lifecycle hook that is called after Angular has fully initialized all content of a directive.
   * A callback method that is invoked immediately after Angular has completed initialization of all of the directive's content.
   * It is invoked only once when the directive is instantiated.
   */

  ngAfterViewInit(): void {
    this.initializeDataSet();
    this.childDetailDS$.subscribe(data => {
      this.gDetailDS = data;
      //commentRemoved(data, 'dataaa');
      // this.cityPlaceForm.controls['cpCode'].setValue(data.cpCode);
      // this.cityPlaceForm.controls['cpName'].setValue(data.cpName);
      // this.cityPlaceForm.controls['province'].setValue(data.province);
      for (const key in data) {
        this.cityPlaceForm.controls[key].setValue(data[key]);
      }

      //   this.cityPlaceForm = this.formBuilder.group({

      //     sysSeq: [this.gDetailDS.sysSeq || 0],
      //   cpCode: [
      //     this.gDetailDS.cpCode || '',
      //     [Validators.required,  Validators.maxLength(3)]
      //   ],
      //   cpName: [this.gDetailDS.cpName || '', Validators.required],
      //   province: [this.gDetailDS.province || ''],
      //   syctrySysSeqSeq: [this.gDetailDS.ctrySysSeq || ''],

      //   status: [this.gDetailDS.status || ''],
      //   // statusDescr: [this.gDetailDS.statusDescr || ''],
      //   statusDescr: new FormControl({
      //     value: this.gDetailDS.statusDescr || '',
      //     disabled: true
      //   }),

      //   versionNo: [this.gDetailDS.versionNo || ''],

      //   statusModel: [this.gDetailDS.statusModel || '']

      //   });
    });
  }

  get f() {
    return this.cityPlaceForm.controls;
  }
  /** A closePopup function close the lookup component.
   * @param {e} Information about the event that caused the function's execution.
   */

  close = () => {
    // const lookupResultSet = this.store.getState().common.csLookupObject.lookupResultSet
    // this.store.dispatch<any>(this.commonActions.setLookupParamData(lookupResultSet, this.lookupDS));
    this.store.dispatch<any>(this.commonActions.hideLookup());
    this.store.dispatch<any>(
      this.commonActions.unloadedChildDetail(new Object() as CityPlace)
    );
  };

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    //commentRemoved(e + ' sshahid');

    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.cityPlaceForm.invalid) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));

      this.save();
      this.submitted = false;
      return;
    }
  }

  /**This action is enable after performing Create New / Modify action.
   * this function provide to Save the record
   */

  save = () => {
    // //commentRemoved(this.cityPlaceForm);
    // //commentRemoved("hu");

    //  this.gDetailDS.cpCode = this.cityPlaceForm.controls.cpCode.value;
    //  this.gDetailDS.cpName = this.cityPlaceForm.controls.cpName.value;
    //  this.gDetailDS.province = this.cityPlaceForm.controls.province.value;

    // this.gDetailDS.ctrySysSeq = this.store.getState().common.csDetailData.sysSeq;
    // this.gDetailDS.status = 10;
    // this.gDetailDS.versionNo = 0
    this.gDetailDS = this.cityPlaceForm.value;
    this.store.dispatch<any>(this.commonActions.addChildRecord(this.gDetailDS));
    // notify('Add successfully', 'success', 3000);
    this.close();
  };
}
