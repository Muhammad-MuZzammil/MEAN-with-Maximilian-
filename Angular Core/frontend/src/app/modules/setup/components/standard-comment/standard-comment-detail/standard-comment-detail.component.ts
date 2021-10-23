import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { StandardComment } from '../standard-comment';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, Validators, FormControl } from '@angular/forms';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';

@Component({
  selector: 'corr-standard-comment-detail',
  templateUrl: './standard-comment-detail-rx.component.html',
  styleUrls: ['./standard-comment-detail.component.scss']
})
export class StandardCommentDetailComponent
  extends DetailComponent<StandardComment>
  implements OnInit, OnDestroy {
  id: number;
  isShowSitePolicy = true;
  lookupControlsMAp = {};
  siteTargetControls: any;
  siteTargetFields: any;
  textModeValue = 'ALPHA';
  standardCommentType: any;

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
*
*@param {DialogService}The DialogService is an Angular service that provides API calls 
*which are used to create Dialog instances dynamically.
*This means that the service helps create Dialog instances from TypeScript based on user 
*interactions and without the need to define the component in a template.
*
*@param {FormBuilder} Creates an AbstractControl from a user-specified configuration.
*The FormBuilder provides syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. 
*It reduces the amount of boilerplate needed to build complex forms.
*
*Super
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

    this.gObjName = 'standardcomment';
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of StandardComment-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    this.siteTargetControls = 'siteSysSeq,siteCode,siteName';
    this.siteTargetFields = 'sysSeq, siteCode, siteName';
    this.lookupControlsMAp['SiteLookup'] = [
      this.siteTargetControls,
      this.siteTargetFields
    ];
    this.lookupComponents = [
      new ComponentItem('SiteLookup', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: this.siteTargetControls,
        targetFields: this.siteTargetFields
      })
    ];

    this.standardCommentType = this.getCommentType();
    this.getDetail();
    this.initializeDataSet();
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of StandardComment object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      standardCommentCode: [
        this.gDetailDS.standardCommentCode || '',
        [
          Validators.required,
          Validators.pattern(regExpressions.alphaPattern),
          Validators.maxLength(16)
        ]
      ],
      standardCommentHeading: [
        this.gDetailDS.standardCommentHeading || '',
        [Validators.required, Validators.maxLength(35)]
      ],
      standardCommentDescription: [
        this.gDetailDS.standardCommentDescription || '',
        [Validators.maxLength(1000), Validators.required]
      ],
      siteSysSeq: [this.gDetailDS.siteSysSeq || ''],
      siteCode: [this.gDetailDS.siteCode || null],
      siteName: [this.gDetailDS.siteName || ''],
      standardCommentType: [this.gDetailDS.standardCommentType || 1],
      status: [this.gDetailDS.status || ''],
      versionNo: [this.gDetailDS.versionNo || ''],
      statusDescr: [this.gDetailDS.statusDescr || '']
    });
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from StandardComment detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */

  ShowLookupSite = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['siteCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /** This method use to return StandardComment type value
   */

  getCommentType = (): any => {
    return [
      { id: 1, val: 'Local Group' },
      { id: 2, val: 'Global Group' }
    ];
  };

  /**
   * This method use to check StandardComment type , Show and hide field according to StandardComment type
   */

  showHidePolicySiteRow = e => {
    this.gDetailDS.standardCommentType = e.value;
    if (e.value === 0) {
      this.isShowSitePolicy = false;
      this.gDetailDS.siteSysSeq = null;
      this.gDetailDS.siteCode = null;
      this.gDetailDS.siteName = null;
    } else {
      this.isShowSitePolicy = true;
    }
  };
}
