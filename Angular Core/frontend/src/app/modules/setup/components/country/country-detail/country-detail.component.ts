import {
  Component,
  enableProdMode,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy,
  ViewChild
} from '@angular/core';
import { DetailComponent } from '../../../../common/components/CoreScripts/detail.component';
import { ComponentItem } from '../../../../common/components/Host/component-host-item';
import { Router, ActivatedRoute } from '@angular/router';
import { NgRedux, select } from '@angular-redux/store';
import { Observable } from 'rxjs';
import { DialogService } from '../../../../common/services/dialog.service';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Country } from '../country';
import { DxDataGridComponent } from 'devextreme-angular';
import ArrayStore from 'devextreme/data/array_store';
import { CountryActions } from 'app/appstore/setup/country/country.actions';
import { UcrLookupComponent } from '../../ucr/ucr-lookup/ucr-lookup.component';
import { DatePipe } from '@angular/common';
import {
  FormGroup,
  FormBuilder,
  Validators,
  FormControl,
  Form
} from '@angular/forms';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { UserLookupComponent } from 'app/modules/security/components/user/user-lookup/user-lookup.component';
import { element } from '@angular/core/src/render3';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';

if (!/localhost/.test(document.location.host)) {
  enableProdMode();
}

@Component({
  // tslint:disable-next-line:component-selector
  selector: 'country-detail-template',
  templateUrl: './country-detail-rx.component.html',
  styleUrls: [],
  providers: [DatePipe]
})
export class CountryDetailComponent extends DetailComponent<Country>
  implements OnInit, OnDestroy {
  // @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  @ViewChild('dxDGCU') dataGridCU: DxDataGridComponent;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @select(['country', 'controllingUnitsList']) cuList$;
  // @select(['common', 'isShowLookup']) isLookup$;
  gridControllingUnitDS: any;
  GMTList: any;
  WeekDaysList: any;
  radioGroupRiskType: any;
  isChanged: any = false;
  rdMinDate: any = new Date();
  rdMaxDate: any = new Date();

  isShowAccordianItem: boolean = false;
  @select(['common', 'isNewRecord']) isNewRecord$;
  riskRatingTargetControls: any;
  riskRatingTargetFields: any;

  userRelationManagerTargetControls: any;
  userRelationManagerTargetFields: any;

  userAccountManagerTargetControls: any;
  userAccountManagerTargetFields: any;
  lookupControlsMAp = {};
  id: number;
  selectedValue: number;
  initialControlingUnitsSelected: any;

  objName: string;
  objLookupName: string;
  textModeValue = 'ALPHA';

  keys: any = [];
  minDate = new Date();

  ErrorForReviewDateValidation = {
    isError: false,
    message: ''
  };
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
    public countryActions: CountryActions,
    public dialogService: DialogService,
    private formBuilder: FormBuilder,
    private datePipe: DatePipe
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.objName = 'Country';
    this.lookupLevel = 1;
    this.isNewRecord$.subscribe(data => {
      if (data) {
        this.hideAccordians();
        this.createBubbleBar();
      } else {
        this.showAccordians();
      }
    });
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of Countery-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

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
  ngOnInit() {
    this.riskRatingTargetControls = 'ucrSysSeq,ucrDescr';
    this.riskRatingTargetFields = 'sysSeq,  ucrCode';
    this.lookupControlsMAp['UcrLookup'] = [
      this.riskRatingTargetControls,
      this.riskRatingTargetFields
    ];

    // let test = this.isLookup$.subscribe((data)=> {
    //   if(data)
    //   {

    //   }
    //   else
    //   {
    //     this.hideShowLookup = false;
    //     //commentRemoved("FALSE");
    //   }
    // })

    // let test = document.getElementById("test");
    // //commentRemoved(test.innerText,test ? test.innerHTML : "NO OBJECT")
    // if(test && test.innerHTML == ''){
    // test.innerHTML = " <ng-template corrLookupHost></ng-template> "
    // }
    // declare User object target controls
    this.userRelationManagerTargetControls =
      'relationManager, relationManagerName';
    this.userRelationManagerTargetFields = 'sysSeq, name';
    this.lookupControlsMAp['RelationManagerUserLookup'] = [
      this.userRelationManagerTargetControls,
      this.userRelationManagerTargetFields
    ];

    this.userAccountManagerTargetControls =
      'accountManager, accountManagerName';
    this.userAccountManagerTargetFields = 'sysSeq, name';
    this.lookupControlsMAp['AccountManagerUserLookup'] = [
      this.userAccountManagerTargetControls,
      this.userAccountManagerTargetFields
    ];

    this.lookupComponents = [
      new ComponentItem('UcrLookup', UcrLookupComponent, {
        lookupUrl: '/ucr',
        targetControls: this.riskRatingTargetControls,
        targetFields: this.riskRatingTargetFields
      }),
      new ComponentItem('RelationManagerUserLookup', UserLookupComponent, {
        lookupUrl: '/user',
        targetControls: this.userRelationManagerTargetControls,
        targetFields: this.userRelationManagerTargetFields
      }),
      new ComponentItem('AccountManagerUserLookup', UserLookupComponent, {
        lookupUrl: '/user',
        targetControls: this.userAccountManagerTargetControls,
        targetFields: this.userAccountManagerTargetFields
      })
    ];

    this.GMTList = this.getGMTList();
    this.WeekDaysList = this.getWeekDays();
    this.radioGroupRiskType = this.getRiskType();

    this.getDetail();
    this.initializeDataSet();

    this.detailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      if (data) {
        console.log('SUBSCRIBE...');
        this.gridControllingUnitDS = new ArrayStore({
          data: this.store.getState().common.csDetailData[0]
            .controllingUnitsList,
          key: 'sysSeq'
        });
      }
    });

    // this.obsLookupResultSet = this.lookupResultSet$.subscribe(data => {
    //   if (data === 'lookupResultSet') {
    //     return;
    //   }
    //   this.gDetailDS = this.UpdateDataSet(this.gDetailDS, data);
    //   this.initializeDataSet();
    // });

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
   * instance. gDetailForm is a gernalized dataForm of Counteryobject detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      ctryCode: [
        this.gDetailDS.ctryCode || '',
        [Validators.required, Validators.minLength(2), Validators.maxLength(2)]
      ],
      ctryName: [this.gDetailDS.ctryName || '', Validators.required],
      interfaceCode: [this.gDetailDS.interfaceCode || ''],
      weekEnd1: [this.gDetailDS.weekEnd1 || 7],
      weekEnd2: [this.gDetailDS.weekEnd2 || 7],
      gMT: [this.gDetailDS.gMT || '', Validators.required],
      dayLightSaving: [this.gDetailDS.dayLightSaving || 0],
      isReferrerRequired: [this.gDetailDS.isReferrerRequired || 0],
      ucrSysSeq: [this.gDetailDS.ucrSysSeq || ''],
      ucrDescr: [this.gDetailDS.ucrDescr || '', [Validators.required]],
      // riskRatingCode: [this.gDetailDS.riskRatingCode || ''],
      uCRReviewDate: [
        (this.gDetailDS.uCRReviewDate = this.datePipe.transform(
          this.gDetailDS.uCRReviewDate,
          'yyyy-MM-dd'
        ))
      ],
      isRiskCountry: [this.gDetailDS.isRiskCountry],
      srcScore: [this.gDetailDS.srcScore || '', Validators.maxLength(6)],
      rank: [this.gDetailDS.rank || '', Validators.maxLength(4)],
      status: [this.gDetailDS.status || ''],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      // statusDescr: new FormControl({
      //   value: this.gDetailDS.statusDescr || '',
      //   disabled: true
      // }),
      versionNo: [this.gDetailDS.versionNo || ''],

      relationManager: [this.gDetailDS.relationManager || ''],
      accountManager: [this.gDetailDS.accountManager || ''],
      accountManagerName: [this.gDetailDS.accountManagerName || null],
      relationManagerName: [this.gDetailDS.relationManagerName || null],

      controllingUnitsList: [this.gDetailDS.controllingUnitsList || []],
      statusModel: [this.gDetailDS.statusModel || '']
    });

    if (![0, 1].includes(this.gDetailDS.isRiskCountry)) {
      this.gDetailDS.isRiskCountry = 1;
    }
  };

  /**A create function is executed When perform create new action.
   * this function provide us to create the new record and initialized the dataset
   * with its default value based on privilege.
   */

  create = () => {
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    this.gDetailDS = new Object() as Country;

    this.store.dispatch<any>(this.countryActions.getControllingUnitsList());

    this.cuList$.subscribe(data => {
      let test = data;
      let test2 = [];
      for (let index = 0; index < test.length; index++) {
        const element = test[index];
        if (!test2.includes(element.leCode)) {
          test[index].selected = true;
          test2.push(element.leCode);
        }
      }
      this.gDetailDS.controllingUnitsList = test;

      this.gridControllingUnitDS = new ArrayStore({
        data: this.gDetailDS.controllingUnitsList,
        key: 'sysSeq'
      });

      // this.setRadioButtons({});

      console.log(this.gDetailDS.controllingUnitsList, 'CONTROLING UNIT LIST');
      if (this.gDetailDS.controllingUnitsList)
        this.initialControlingUnitsSelected = this.gDetailDS.controllingUnitsList;
    });

    this.initializeDataSet();
    this.Down(0);
  };

  // ngAfterViewInit(){
  //   this.setRadioButtons();
  // }

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    // //commentRemoved(e + ' sshahid');
    if (this.ErrorForReviewDateValidation.isError === true) {
      return;
    }
    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      this.gDetailDS.isReferrerRequired = this.gDetailDS.isReferrerRequired
        ? 1
        : 0;
      this.gDetailDS.dayLightSaving = this.gDetailDS.dayLightSaving ? 1 : 0;

      if (!this.isChanged) {
        this.gDetailDS.controllingUnitsList = this.initialControlingUnitsSelected;
      } else {
        this.gDetailDS.controllingUnitsList = this.gridControllingUnitDS._array;
      }
      console.log(
        this.gDetailDS.controllingUnitsList,
        this.gridControllingUnitDS._array,
        'CU LIST'
      );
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

        this.gDetailDS.isReferrerRequired = this.gDetailDS.isReferrerRequired
          ? 1
          : 0;
        this.gDetailDS.dayLightSaving = this.gDetailDS.dayLightSaving ? 1 : 0;

        if (!this.isChanged) {
          this.gDetailDS.controllingUnitsList = this.initialControlingUnitsSelected;
        } else {
          this.gDetailDS.controllingUnitsList = this.gridControllingUnitDS._array;
        }
        console.log(
          this.gDetailDS.controllingUnitsList,
          this.gridControllingUnitDS,
          'CU LIST'
        );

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

        this.gDetailDS.isReferrerRequired = this.gDetailDS.isReferrerRequired
          ? 1
          : 0;
        this.gDetailDS.dayLightSaving = this.gDetailDS.dayLightSaving ? 1 : 0;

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
  setReferrerRequired = (e): void => {
    this.gDetailDS.isReferrerRequired = e.value ? 1 : 0;

    // //commentRemoved(this.gDetailDS)
  };

  setDayLightSaving = (e): void => {
    this.gDetailDS.dayLightSaving = e.value ? 1 : 0;
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Country detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */

  ShowLookupUcr = (lookupId: string) => {
    /** setting the value to property of lookupArgs */

    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['ucrDescr'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  // user lookup methods are remaining
  ShowLookupUser = (lookupId: string) => {
    /** setting the value to property of lookupArgs */

    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['relationManagerName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupAccountManagerUser = (lookupId: string) => {
    /** setting the value to property of lookupArgs */

    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['accountManagerName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**
   * This method use to restrict user to select only one legal entity Checkbox
   */

  setRadioButtons = (e): void => {
    console.log('HERE');
    this.isChanged = true;

    const dsSelectedCU = this.dataGridCU.instance.getSelectedRowsData();
    console.log('HERE', dsSelectedCU, this.gDetailDS.controllingUnitsList);

    if (this.gDetailDS.controllingUnitsList.length == 0) {
      this.gDetailDS.controllingUnitsList = this.initialControlingUnitsSelected;
    }

    this.gDetailDS.controllingUnitsList.forEach(element => {
      if (
        element.leCode === dsSelectedCU[0].leCode &&
        element.sysSeq === dsSelectedCU[0].sysSeq
      ) {
        ////commentRemoved
        //commentRemoved(dsSelectedCU[0].leCode);
        //commentRemoved(dsSelectedCU[0].sysSeq);
        element.selected = true;
      } else if (
        element.leCode === dsSelectedCU[0].leCode &&
        element.sysSeq !== dsSelectedCU[0].sysSeq
      ) {
        ////commentRemoved
        //commentRemoved(dsSelectedCU[0].leCode);
        //commentRemoved(dsSelectedCU[0].sysSeq);
        element.selected = false;
      }
    });

    console.log('HERE', dsSelectedCU, this.gDetailDS.controllingUnitsList);

    this.gridControllingUnitDS = new ArrayStore({
      data: this.gDetailDS.controllingUnitsList,
      key: 'sysSeq'
    });

    console.log('HERE', dsSelectedCU, this.gDetailDS.controllingUnitsList);

    this.dataGridCU.instance.refresh();
  };

  onClearButtonClick(evt: any, grid: any): void {
    this.gDetailDS.controllingUnitsList.forEach(element => {
      element.selected = false;
    });

    this.gridControllingUnitDS = new ArrayStore({
      data: this.gDetailDS.controllingUnitsList,
      key: 'sysSeq'
    });
    this.dataGridCU.instance.refresh();
  }

  /**
   * Data source of GMT Difference list
   */

  getGMTList = (): any => {
    return [
      { id: '-1230', val: 'GMT -1230' },
      { id: '-1200', val: 'GMT -1200' },
      { id: '-1130', val: 'GMT -1130' },
      { id: '-1100', val: 'GMT -1100' },
      { id: '-1030', val: 'GMT -1030' },
      { id: '-1000', val: 'GMT -1000' },
      { id: '-0930', val: 'GMT -0930' },
      { id: '-0900', val: 'GMT -0900' },
      { id: '-0830', val: 'GMT -0830' },
      { id: '-0800', val: 'GMT -0800' },
      { id: '-0730', val: 'GMT -0730' },
      { id: '-0700', val: 'GMT -0700' },
      { id: '-0630', val: 'GMT -0630' },
      { id: '-0600', val: 'GMT -0600' },
      { id: '-0530', val: 'GMT -0530' },
      { id: '-0500', val: 'GMT -0500' },
      { id: '-0430', val: 'GMT -0430' },
      { id: '-0400', val: 'GMT -0400' },
      { id: '-0330', val: 'GMT -0330' },
      { id: '-0300', val: 'GMT -0300' },
      { id: '-0230', val: 'GMT -0230' },
      { id: '-0200', val: 'GMT -0200' },
      { id: '-0130', val: 'GMT -0130' },
      { id: '-0100', val: 'GMT -0100' },
      { id: '-0030', val: 'GMT -0030' },
      { id: '0000', val: 'GMT  0000' },
      { id: '0030', val: 'GMT +0030' },
      { id: '0100', val: 'GMT +0100' },
      { id: '0130', val: 'GMT +0130' },
      { id: '0200', val: 'GMT +0200' },
      { id: '0230', val: 'GMT +0230' },
      { id: '0300', val: 'GMT +0300' },
      { id: '0330', val: 'GMT +0330' },
      { id: '0400', val: 'GMT +0400' },
      { id: '0430', val: 'GMT +0430' },
      { id: '0500', val: 'GMT +0500' },
      { id: '0530', val: 'GMT +0530' },
      { id: '0600', val: 'GMT +0600' },
      { id: '0630', val: 'GMT +0630' },
      { id: '0700', val: 'GMT +0700' },
      { id: '0730', val: 'GMT +0730' },
      { id: '0800', val: 'GMT +0800' },
      { id: '0830', val: 'GMT +0830' },
      { id: '0900', val: 'GMT +0900' },
      { id: '0930', val: 'GMT +0930' },
      { id: '1000', val: 'GMT +1000' },
      { id: '1030', val: 'GMT +1030' },
      { id: '1100', val: 'GMT +1100' },
      { id: '1130', val: 'GMT +1130' },
      { id: '1200', val: 'GMT +1200' },
      { id: '1230', val: 'GMT +1230' }
    ];
  };

  /**
   * Data source of WeekDaysList
   */

  getWeekDays = (): any => {
    return [
      { id: 7, val: '' },
      { id: 0, val: 'Sunday' },
      { id: 1, val: 'Monday' },
      { id: 2, val: 'Tuesday' },
      { id: 3, val: 'Wednesday' },
      { id: 4, val: 'Thursday' },
      { id: 5, val: 'Friday' },
      { id: 6, val: 'Saturday' }
    ];
  };

  setRiskZone = e => {
    this.gDetailDS.isRiskCountry = e.value;
  };

  /**
   * Data source of Risk Type
   */

  getRiskType = (): any => {
    return [
      { text: this.formatMessage('risk', ''), id: 1 },
      { text: this.formatMessage('nonRisk', ''), id: 0 }
    ];
  };

  /** The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */
  a = '';
  b = '';
  ngOnDestroy() {
    ////commentRemoved
    //this.hideShowLookup = false;
    // //commentRemoved(this.hideShowLookup);
    // let test = document.getElementById("test");
    // //commentRemoved(test);
    // this.a = test.innerText
    // this.b = test.innerHTML
    // test.innerHTML = "";
    // test.innerText = "";
    this.cuList$.unsubscribe();
    this.lookupHost = null;
    this.gDetailDS = null;
    this.detailDS$.unsubscribe();
    this.obsIsNewRecord.unsubscribe();
    this.obsDetailDS.unsubscribe();
    this.obsAutoLookupDS.unsubscribe();
    this.obsLookupResultSet.unsubscribe();
    super.ngOnDestroy();
  }
  canDeactivate(): Observable<boolean> | boolean {
    // Allow synchronous navigation (`true`) if no crisis or the crisis is unchanged
    return true; // to bypass all code below.

    /*
    if (!this.gDetailDS.code) {

      return true;
    }
    // Otherwise ask the user with the dialog service and return its
    // observable which resolves to true or false when the user decides
    return this.dialogService.confirm('Discard changes?');
    */
  }

  reviewDateValid() {
    if (
      this.gDetailForm.controls['uCRReviewDate'].value <
      this.datePipe.transform(this.minDate, 'yyyy-MM-dd')
    ) {
      this.ErrorForReviewDateValidation = {
        isError: true,
        message:
          'Review Date must be greater or equal to current Business Date '
      };
    } else {
      this.ErrorForReviewDateValidation = {
        isError: false,
        message: ''
      };
    }
  }
  localCreate = () => {
    this.gridControllingUnitDS = null;
    this.create();
  };
}
