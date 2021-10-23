import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChildren,
  QueryList,
  ViewChild
} from '@angular/core';
import { Beneficiary } from '../beneficiary';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { CountryLookupComponent } from '../../country/country-lookup/country-lookup.component';
import { UcrLookupComponent } from '../../ucr/ucr-lookup/ucr-lookup.component';
import { FormBuilder, Validators, FormControl } from '@angular/forms';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';
import { CityPlaceLookupComponent } from '../../city-place/city-place-lookup/city-place-lookup.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';
import { DxDataGridComponent } from 'devextreme-angular';

@Component({
  selector: 'corr-beneficiary-detail',
  templateUrl: './beneficiary-detail-rx.component.html',
  styleUrls: []
})
export class BeneficiaryDetailComponent extends DetailComponent<Beneficiary>
  implements OnInit, OnDestroy {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @ViewChildren(AccordianItemComponent) accordians: QueryList<
    AccordianItemComponent
  >; //accordian variable
  selectindex = '0'; //accordian variable
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = false; // accordian variable
  isCollapsible = false; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  isShowAccordianItem: boolean = false;
  id: number;
  isShowSitePolicy = true;

  gdsTargetControls: any;
  gdsTargetFields: any;

  siteTargetControls: any;
  siteTargetFields: any;
  lookupControlsMAp = {};
  ucrTargetControls: any;
  ucrTargetFields: any;
  @select(['common', 'isNewRecord']) isNewRecord$;

  gridControllingUnitDS: any;
  ctryTargetControls: any;
  ctryTargetFields: any;

  beneficiaryHOCountryControls: any;
  beneficiaryHOCountryFields: any;

  cityPlaceTargetControls: any;
  cityPlaceTargetFields: any;

  beneTypeList: any;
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
    this.gObjName = 'Beneficiary';
    this.isNewRecord$.subscribe(data => {
      if (data) {
        this.hideAccordians();
        this.createBubbleBar();
      } else {
        this.showAccordians();
      }
    });
  }

  ngAfterViewInit(): void {
    //debugger;
    //work for accordian

    this.createBubbleBar();
  }
  accordiansCreateNew() {
    setTimeout(() => {
      console.log(this.accordians, 'this.accordians');
      this.store.dispatch(
        this.commonActions.setInputData('accordianItemObj', this.accordians)
      );

      this.accordianCreateNew(
        new Object() as AccordianItemComponent,
        'createNew',
        '1'
      );
      // this.accordianClick(this.accordians.first,'createNew')
      // this.accordianCreateNew(new Object() as AccordianItemComponent,'resetAccordianCards',"1")
    }, 100);
  }
  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of Beneficiary-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    this.siteTargetControls = 'siteSysSeq,siteCode,siteName,cuCode,cuName';
    this.siteTargetFields = 'sysSeq, siteCode, siteName,cuCode,cuName';
    this.lookupControlsMAp['SiteLookup'] = [
      this.siteTargetControls,
      this.siteTargetFields
    ];

    this.ucrTargetControls = 'ucrSysSeq,ucrCode,ucrName';
    this.ucrTargetFields = 'sysSeq,ucrCode,ucrDescr';
    // this.lookupControlsMAp['UCRLookup'] = [this.ucrTargetControls,this.ucrTargetFields];

    this.ctryTargetControls = 'ctrySysSeq,ctryCode,ctryName';
    this.ctryTargetFields = 'sysSeq,ctryCode,ctryName';
    this.lookupControlsMAp['CtryLookup'] = [
      this.ctryTargetControls,
      this.ctryTargetFields
    ];

    this.cityPlaceTargetControls = 'cpSysSeq, cpCode, cpName, cpProvince';
    this.cityPlaceTargetFields = 'sysSeq, cpCode, cpName, province';
    this.lookupControlsMAp['CityPlaceLookup'] = [
      this.cityPlaceTargetControls,
      this.cityPlaceTargetFields
    ];

    this.beneficiaryHOCountryControls = 'hoCtrySysSeq, hoCtryName';
    this.beneficiaryHOCountryFields = 'sysSeq, ctryName';

    this.lookupComponents = [
      new ComponentItem('SiteLookup', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: this.siteTargetControls,
        targetFields: this.siteTargetFields
      }),
      new ComponentItem('CtryLookup', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: this.ctryTargetControls,
        targetFields: this.ctryTargetFields
      }),
      new ComponentItem('CtryLookup2', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: this.beneficiaryHOCountryControls,
        targetFields: this.beneficiaryHOCountryFields
      }),
      new ComponentItem('UCRLookup', UcrLookupComponent, {
        lookupUrl: '/ucr',
        targetControls: this.ucrTargetControls,
        targetFields: this.ucrTargetFields
      }),
      new ComponentItem('CityPlaceLookup', CityPlaceLookupComponent, {
        lookupUrl: '/cityplace',
        targetControls: this.cityPlaceTargetControls,
        targetFields: this.cityPlaceTargetFields
      })
    ];

    this.beneTypeList = this.getBeneType();
    this.getDetail();
    this.initializeDataSet();
    this.IsShowHidePolicySiteRow();
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of Beneficiary object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      beneCode: [
        this.gDetailDS.beneCode || '',
        [
          Validators.required,
          Validators.maxLength(16),
          Validators.pattern(regExpressions.alphaPattern)
        ]
      ],
      beneName: [
        this.gDetailDS.beneName || '',
        [Validators.required, Validators.maxLength(70)]
      ],

      interfaceCode: [this.gDetailDS.interfaceCode || ''],

      status: [this.gDetailDS.status || ''],

      statusDescr: [this.gDetailDS.statusDescr || ''],

      // statusDescr: new FormControl({
      //   value: this.gDetailDS.statusDescr || '',
      //   disabled: true
      // }),
      versionNo: [this.gDetailDS.versionNo || 0],

      beneType: [this.gDetailDS.beneType || 0],
      addr1: [this.gDetailDS.addr1 || '', Validators.maxLength(35)],
      addr2: [this.gDetailDS.addr2 || '', Validators.maxLength(35)],
      addr3: [this.gDetailDS.addr3 || '', Validators.maxLength(35)],
      comments: [this.gDetailDS.comments || '', Validators.maxLength(1000)],

      cuSysSeq: [this.gDetailDS.cuSysSeq || ''],
      cuCode: [this.gDetailDS.cuCode || ''],
      cuName: [this.gDetailDS.cuName || ''],

      // hoCtrySysSeq: [this.gDetailDS.hoCtrySysSeq || ''],
      // hoCtryName: [this.gDetailDS.hoCtryName || '', Validators.required],

      cpSysSeq: [this.gDetailDS.cpSysSeq || ''],
      cpCode: [this.gDetailDS.cpCode || null],
      cpName: [this.gDetailDS.cpName || ''],
      cpProvince: [this.gDetailDS.cpProvince || ''],

      ctrySysSeq: [this.gDetailDS.ctrySysSeq || ''],
      ctryCode: [this.gDetailDS.ctryCode || null, Validators.required],
      ctryName: [this.gDetailDS.ctryName || '', Validators.required],

      siteSysSeq: [this.gDetailDS.siteSysSeq || ''],
      siteCode: [this.gDetailDS.siteCode || ''],
      siteName: [this.gDetailDS.siteName || ''],

      ucrSysSeq: [this.gDetailDS.ucrSysSeq || ''],
      ucrCode: [this.gDetailDS.ucrCode || ''],
      ucrName: [this.gDetailDS.ucrName || ''],

      email: [
        this.gDetailDS.email || '',
        [Validators.pattern(this.regExpressions.emailFormat)]
      ],
      fax: [this.gDetailDS.fax || '', Validators.maxLength(16)],
      phone1: [
        this.gDetailDS.phone1 || '',
        [
          Validators.maxLength(15)
          // Validators.pattern(this.regExpressions.phonePak)
        ]
      ],
      phone2: [
        this.gDetailDS.phone2 || '',
        [
          Validators.maxLength(15)
          // Validators.pattern(this.regExpressions.phonePak)
        ]
      ],
      swiftCode: [this.gDetailDS.swiftCode || '', Validators.maxLength(11)],
      telex: [this.gDetailDS.telex || '', Validators.maxLength(16)],
      zipCode: [this.gDetailDS.zipCode || '', Validators.maxLength(16)]
    });
  };

  // Lookup methods starts from here

  showAutolookup = (lookupId: string, e) => {
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e
    );
    if (lookupId === 'country') {
      //commentRemoved(lookupId, 'idd');
      this.gDetailForm.controls['cpCode'].setValue('');
      this.gDetailForm.controls['cpName'].setValue('');
    }
  };

  showAutolookupCp = (lookupId: string, e) => {
    if (this.gDetailDS.ctrySysSeq === null) {
      alert('Please select country first.');
      return;
    }
    //commentRemoved(this.gDetailForm.get('ctrySysSeq'), 'ciiiityyyyy');

    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupArgs: { ctrySysSeq: this.gDetailForm.controls['ctrySysSeq'].value },
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e
    );
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Beneficiary detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */

  ShowLookupCountry = (Id: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['ctryCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  /** CP stands for cityPlace */

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Beneficiary detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */

  ShowLookupCP = (lookupId: string) => {
    /** cityplace has relation with country, checking ctrySysSeq exist or not */
    if (this.gDetailForm.controls['ctrySysSeq'].value === '') {
      alert('Please select country first.');
      return;
    }

    /** setting lookup args with ctrySysSeq */
    this.store.getState().common.csLookupObject.lookupArgs = {
      ctrySysSeq: this.gDetailDS.ctrySysSeq,
      searchedText: this.gDetailForm.controls['cpCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Beneficiary detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */

  ShowLookupUcr = (lookupId: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['ucrName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Beneficiary detail component.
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

  // Lookup methods end here
  /**
   * this method use to check beneficiary type , Show and hide field according to beneficiary type
   */
  showHidePolicySiteRow = e => {
    this.gDetailDS.beneType = e.value;
    if (e.value === 0) {
      this.isShowSitePolicy = true;
      this.gDetailForm.get('siteCode').setValidators([Validators.required]);
      this.gDetailForm.get('siteCode').updateValueAndValidity();

      this.gDetailForm.get('siteName').setValidators([Validators.required]);
      this.gDetailForm.get('siteName').updateValueAndValidity();
    } else {
      this.isShowSitePolicy = false;
      this.gDetailForm.controls['siteSysSeq'].setValue(null);
      this.gDetailForm.controls['siteCode'].setValue('');
      this.gDetailForm.controls['siteName'].setValue('');

      this.gDetailForm.get('siteCode').clearValidators();
      this.gDetailForm.get('siteCode').updateValueAndValidity();

      this.gDetailForm.get('siteName').clearValidators();
      this.gDetailForm.get('siteName').updateValueAndValidity();
    }
  };

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  cancel = () => {
    console.log('Cancel');

    this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
    this.submitted = false;
    this.store.dispatch<any>(this.commonActions.errormsg(null));

    if (this.gIsNew) {
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      this.showGrid();
      // this.gIsNew = false;

      /// This code is comment ref. to this Bug #490 by NK
      /*const firstSysSeq = this.getFirstSysSeq();

      if (firstSysSeq === 0) {
        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      } else {
        this.store.dispatch<any>(
          this.commonActions.setInputData('sysSeq', firstSysSeq)
        );
        this.getDetail();
      } */
    }
    this.showAccordians();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  hideAccordians() {
    if (this.dataGrid && this.dataGrid.instance) {
      this.dataGrid.instance.refresh();
    }
    // this.hideExposureAccordionBasedOnStatus = true;
    this.isShowAccordianItem = true;
  }
  //work for accordian
  showAccordians() {
    if (this.dataGrid && this.dataGrid.instance) {
      this.dataGrid.instance.refresh();
    }
    // this.hideExposureAccordionBasedOnStatus = false;
    this.isShowAccordianItem = false;

    this.selectindex = '0';
  }
  onSubmit(e) {
    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      this.showAccordians();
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

        this.showAccordians();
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
      case this.corrLocalize(TaskConstant.CREATENEW):
        //work for accordian
        this.selectindex = '0';
        this.hideAccordians();

        this.localCreate();

        //work for accordian
        this.accordiansCreateNew();
        // this.createBubbleBar();
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }
  }

  /**
   * this method use to check beneficiary type , Show and hide field according to beneficiary type
   */

  IsShowHidePolicySiteRow = () => {
    if (this.gDetailForm.controls['beneType'].value === 0) {
      this.isShowSitePolicy = true;
    } else {
      this.isShowSitePolicy = false;
    }
  };

  /**
   * Data source of Beneficiary type  List
   */

  getBeneType = (): any => {
    return [
      { id: 1, val: 'Global' },
      { id: 0, val: 'Local' }
    ];
  };
  localCreate = () => {
    this.gridControllingUnitDS = null;
    this.create();
  };
}
