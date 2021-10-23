import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { DetailComponent } from '../../../../common/components/CoreScripts/detail.component';
import { Product } from '../product';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from '../../../../common/services/dialog.service';
import { DxDataGridComponent } from 'devextreme-angular';
import { ProductTypeLookupComponent } from '../../product-type/product-type-lookup/product-type-lookup.component';
import { ComponentItem } from '../../../../common/components/Host/component-host-item';
import { LgdLookupComponent } from '../../lgd/lgd-lookup/lgd-lookup.component';
import { FormBuilder, Validators, FormControl } from '@angular/forms';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';
import { isThisTypeNode } from 'typescript';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';

@Component({
  selector: 'corr-product-detail',
  templateUrl: './product-detail-rx.component.html',
  styleUrls: ['./product-detail.component.scss']
})
export class ProductDetailComponent extends DetailComponent<Product>
  implements OnInit, OnDestroy {
  @select(['common', 'csDetailData']) detailDS1$;
  @select(['common', 'isNewRecord']) isNewRecord$;
  @ViewChild('dxDGCU') dataGridCU: DxDataGridComponent;
  isBalSheetVisible: any;
  idilist: any;
  prdctgrylist: any;
  id: number;
  selectedValue: number;

  selectindex = '0'; //accordian variable
  isShowAccordianItem: boolean = false;
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = false; // accordian variable
  isCollapsible = false; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  productTypeTargetControls: any;
  productTypeTargetFields: any;

  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  lgdTargetControls: any;
  lgdTargetFields: any;
  lookupControlsMAp = {};
  objName: string;
  objLookupName: string;
  radioGroupBalanceSheet: any;

  textModeValue = 'ALPHA';

  gridControllingUnitDS: any;
  keys: any = [];
  AsstCatgru_DIS: any;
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
    // public countryActions: ProductActions,
    public dialogService: DialogService,
    private formBuilder: FormBuilder
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.objName = 'Product';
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
    // debugger;
    //work for accordian

    this.createBubbleBar();
  }
  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of Product-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    this.gDetailDS = new Object() as Product;
    this.getDetail();
    this.initializeDataSet();
    this.AsstCatgru_DIS = true;
    this.productTypeTargetControls =
      'productTypeSysSeq, productTypeName,productTypeCode';
    this.productTypeTargetFields = 'sysSeq, productTypeName, productTypeCode';
    this.lookupControlsMAp['ProductTypeLookup'] = [
      this.productTypeTargetControls,
      this.productTypeTargetFields
    ];

    this.lgdTargetControls = 'lgdSysSeq,lgdName,lgdCode';
    this.lgdTargetFields = 'sysSeq, lgdName, lgdCode';
    this.lookupControlsMAp['LgdLookup'] = [
      this.lgdTargetControls,
      this.lgdTargetFields
    ];

    this.lookupComponents = [
      new ComponentItem('ProductTypeLookup', ProductTypeLookupComponent, {
        lookupUrl: '/producttype',
        targetControls: this.productTypeTargetControls,
        targetFields: this.productTypeTargetFields
      }),
      new ComponentItem('LgdLookup', LgdLookupComponent, {
        lookupUrl: '/lgd',
        targetControls: this.lgdTargetControls,
        targetFields: this.lgdTargetFields
      })
    ];

    this.gDetailDS.isSilentGuaranteeExpDate = 0;
    this.gDetailDS.isAssetCatogory = 0;

    this.idilist = this.getidilist();
    this.prdctgrylist = this.getprdctgrylist();
    this.radioGroupBalanceSheet = this.getBalanceSheetType();

    //this.isAssetCatogory();
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of Product object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      productCode: [
        this.gDetailDS.productCode || '',
        [
          Validators.required,
          Validators.maxLength(16),
          Validators.pattern(regExpressions.alphaPattern)
        ]
      ],
      productName: [
        this.gDetailDS.productName || '',
        [Validators.required, Validators.maxLength(35)]
      ],

      interfaceCode: [
        this.gDetailDS.interfaceCode || '',
        Validators.pattern(this.regExpressions.AlpNumMand)
      ],

      status: [this.gDetailDS.status || ''],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      // statusDescr: new FormControl({
      //   value: this.gDetailDS.statusDescr || '',
      //   disabled: true
      // }),
      versionNo: [this.gDetailDS.versionNo || ''],

      incidentalDealIndicator: [this.gDetailDS.incidentalDealIndicator || 1],
      productCategory: [this.gDetailDS.productCategory || 2],
      riskWeightingPercentage: new FormControl({
        value: this.gDetailDS.riskWeightingPercentage || 100,
        disabled: true
      }),
      isSilentGuaranteeExpDate: [this.gDetailDS.isSilentGuaranteeExpDate || 0],
      isAssetCatogory: [this.gDetailDS.isAssetCatogory || 0],
      isBalSheet: [this.gDetailDS.isBalSheet || 0],
      financialAccounting: [this.gDetailDS.financialAccounting || ''],
      managementtAccounting: [this.gDetailDS.managementtAccounting || ''],
      productTypeSysSeq: [this.gDetailDS.productTypeSysSeq || ''],
      productTypeCode: [this.gDetailDS.productTypeCode || ''],
      productTypeName: [
        this.gDetailDS.productTypeName || '',
        Validators.required
      ],
      lgdCode: [this.gDetailDS.lgdCode || ''],
      lgdSysSeq: [this.gDetailDS.lgdSysSeq || ''],
      lgdName: [this.gDetailDS.lgdName || '', Validators.required],
      setupPrice: [this.gDetailDS.setupPrice || ''],
      priority: [this.gDetailDS.priority || ''],

      oldProdSysSeq: [this.gDetailDS.productTypeSysSeq || ''],
      oldLgdSysSeq: [this.gDetailDS.lgdSysSeq || '']
    });
    this.isAssetCatogory();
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
    //work for accordian
    this.showAccordians();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  onSubmit(e) {
    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      this.gDetailDS.isSilentGuaranteeExpDate = this.gDetailDS
        .isSilentGuaranteeExpDate
        ? 1
        : 0;
      this.gDetailDS.isAssetCatogory = this.gDetailDS.isAssetCatogory ? 1 : 0;
      this.gDetailDS.riskWeightingPercentage = 100;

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

        this.gDetailDS.isSilentGuaranteeExpDate = this.gDetailDS
          .isSilentGuaranteeExpDate
          ? 1
          : 0;
        this.gDetailDS.isAssetCatogory = this.gDetailDS.isAssetCatogory ? 1 : 0;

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

        this.gDetailDS.isSilentGuaranteeExpDate = this.gDetailDS
          .isSilentGuaranteeExpDate
          ? 1
          : 0;
        this.gDetailDS.isAssetCatogory = this.gDetailDS.isAssetCatogory ? 1 : 0;
        //  debugger;
        console.log('aaaa ', this.store.getState().common.csDetailData);
        console.log('aaaa 0 ', this.store.getState().common.csDetailData[0]);
        console.log(
          'aaaa p ',
          this.store.getState().common.csDetailData[0].productTypeSysSeq
        );
        console.log(
          'aaaa l ',
          this.store.getState().common.csDetailData[0].lgdSysSeq
        );
        this.gDetailDS.oldProdSysSeq = this.store.getState().common.csDetailData[0].productTypeSysSeq;
        this.gDetailDS.oldLgdSysSeq = this.store.getState().common.csDetailData[0].lgdSysSeq;

        this.update();
        this.submitted = false;
        break;
      case this.corrLocalize(TaskConstant.CREATENEW):
        //work for accordian
        // debugger;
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

  localCreate = () => {
    this.gridControllingUnitDS = null;
    this.create();
  };
  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Product detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */

  ShowLookupLgd = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['lgdName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Product detail component.
   * @param {id} contains the lookup name
   * In other methods we are sending the name only.
   */

  ShowLookupProductType = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['productTypeName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  SilentGuExpDate = (e): void => {
    this.gDetailDS.isSilentGuaranteeExpDate = e.value ? 1 : 0;

    //commentRemoved(this.gDetailDS);
  };

  isAssetCatogory = () => {
    //commentRemoved(this.gDetailForm.controls['isAssetCatogory'].value);
    if (
      this.gDetailForm.controls['isAssetCatogory'].value === true ||
      this.gDetailForm.controls['isAssetCatogory'].value === 1
    ) {
      this.AsstCatgru_DIS = false;
    }
    if (
      this.gDetailForm.controls['isAssetCatogory'].value === false ||
      this.gDetailForm.controls['isAssetCatogory'].value === 0
    ) {
      this.AsstCatgru_DIS = true;
    }
  };
  /**
   * Data source of Product category list
   */

  getprdctgrylist = (): any => {
    return [
      { id: 1, val: 'Funded' },
      { id: 2, val: 'Unfunded' }
    ];
  };

  /**
   * Data source of Incidental Deal Indicator list
   */

  getidilist = (): any => {
    return [
      { id: 1, val: 'Comprehensive' },
      { id: 2, val: 'Country / Cross Border' },
      { id: 3, val: 'Customer / Commercial' },
      { id: 4, val: 'None' }
    ];
  };

  /**
   * Data source of GroupBalanceSheet list
   */

  getBalanceSheetType = (): any => {
    return [
      { text: 'On Balance Sheet', id: 0 },
      { text: 'Off Balance Sheet', id: 1 }
    ];
  };

  setBalanceSheet = e => {
    this.gDetailDS.isBalSheet = e.value;
  };
  //work for accordian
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
  //work for accordian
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
}
