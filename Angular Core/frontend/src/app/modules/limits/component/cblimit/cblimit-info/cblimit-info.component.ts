import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ɵConsole,
  AfterViewInit
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';
import { DatePipe, DecimalPipe } from '@angular/common';

import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { DataService } from 'app/appstore/data.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { LimittypeLookupComponent } from 'app/modules/businesspolicy/components/limittype/limittype-lookup/limittype-lookup.component';
import { ProductTypeLookupComponent } from 'app/modules/setup/components/product-type/product-type-lookup/product-type-lookup.component';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';

import notify from 'devextreme/ui/notify';

import { FormAndListComponent } from 'app/modules/common/components/CoreScripts/listAndForm';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';

import { delay } from 'rxjs/internal/operators/delay';

import { LgdLookupComponent } from 'app/modules/setup/components/lgd/lgd-lookup/lgd-lookup.component';
import { ProductLookupComponent } from 'app/modules/setup/components/product/product-lookup/product-lookup.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

import { Cblimit } from '../cblimit';
import { Cblimitinfo, CblimitinfoPriv } from '../cblimitinfo';
import { CblimitInfoLookupComponent } from '../cblimit-info-lookup/cblimit-info-lookup.component';
// import { FormAndListComponent } from 'app/modules/common/components/CoreScripts/form-and-list.component';
/**
 * CustomerBankLimit INFO component
 */
@Component({
  selector: 'corr-cblimit-info',
  templateUrl: './cblimit-info-tab.component.html',
  styleUrls: ['./cblimit-info.component.scss'],
  providers: [DecimalPipe]
})
export class CblimitInfoComponent extends FormAndListComponent<Cblimitinfo>
  implements OnInit, AfterViewInit {
  sysBaseCurrency: any;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;
  @select(['common', 'csDetailData']) parentdetailDS$;

  @select(['subtab', 'subtabListData']) listDS$;

  directiveValues: any;
  formatvalues: any = {};

  isnextLookUp = false;

  isSave: boolean;

  // gActionDS: any;

  rdMinDate: any;
  tenorList: any;
  shareLimitsWithSpBranchesList: any;
  thersholdPercntOptionsList: any;
  i: number;
  ccyTargetControls: any;
  ccyTargetFields: any;
  lookupControlsMAp = {};
  thersholdPercntfieled: any;
  thersholdPercntEN_DIS: any;
  // lookupDisplayValue = '';
  lookupenableValidation = true;
  isLookupLinkEnabled = false;
  lookupIdmultipleloojkup;

  /**
   *The constructor is feature of Typescript class, which is called when class is instantiated.
   *Constructor is used to create new instance of a class. It can’t be used to decide
   *when Angular has finished the initialization of component. In Angular, constructor can be
   *used to initialize the fields and angular DI [Dependency Injection] looks for
   *constructor parameters to find providers and resolve dependencies and passes them as
   *constructor arguments.
   * @param store store holds the whole state tree of your application.
   * The only way to change the state inside it is to dispatch an action on it.
   * It's what you'll inject into your Angular application as a service
   * @param commonActions  are payloads of information that send data from your application to your store against any actions.
   * They are the only source to cache data / fetch in store.
   * @param subtabActions are payloads of information that send data from your application to your store against any actions.
   * They are the only source to cache data / fetch in store.
   * @param componentFactoryResolver  simple registry that maps Components to generated
   * ComponentFactory classes that can be used to create instances of components.
   * @param router is an optional service that presents a particular component view
   * for a given URL. It is not part of the Angular core. It is in its own library package,
   * @angular/router
   * @param route carries the information about a route linked to a component
   * loaded into the Angular app template.
   * @param dialogService
   * @param cblimitinfoPriv contains privilages of displaying action buttons.
   * @param dataService Application's service file contains all the http calls.
   * @param formBuilder  Form Builder is a tool for creating great looking web forms quickly.
   */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public subtabActions: SubtabActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dialogService: DialogService,
    public cblimitinfoPriv: CblimitinfoPriv,
    private dataService: DataService,
    private formBuilder: FormBuilder,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions // private datePipe: DatePipe, // private decimalPipe: DecimalPipe
  ) {
    // //commentRemoved(a);
    super(
      store,
      commonActions,
      subtabActions,
      componentFactoryResolver,
      router,
      route,
      1023,
      cblimitinfoPriv
    );
    this.gObjName = 'cblimit';
    this.gformDS = new Object() as Cblimitinfo;
    this.obsLookupResultSetListandDetail = this.lookupResultSet$.subscribe(
      data => {
        if (data === 'lookupResultSet' || data === undefined) {
          return;
        }
        this.gformDS = this.UpdateDetailDataSet(this.gformDS, data);
        // //commentRemoved(this.gformDS);
        this.initializeForListDataSet();

        if (data.lTName != undefined) {
          //     debugger;
          this.i = 1;
          this.isLookupLinkEnabled = true;

          if (this.gListDetailForm.controls['codeValueDesc'].value === '') {
            this.gListDetailForm.controls['codeValueDesc'].setValue(
              data.lTName
            );
            this.gListDetailForm.controls['codeValueSysSeq'].setValue(
              data.lTSysSeq
            );

            this.gListDetailForm.controls['lmtTypeSysSeq'].setValue(
              data.lTSysSeq
            );

            this.gListDetailForm.controls['hierarchy'].setValue(data.lTSysSeq);
          } else {
            this.gListDetailForm.controls['codeValueDesc'].setValue(
              this.gListDetailForm.controls['codeValueDesc'].value +
                ' , ' +
                data.lTName
            );

            this.gListDetailForm.controls['codeValueSysSeq'].setValue(
              this.gListDetailForm.controls['codeValueSysSeq'].value +
                ',' +
                data.lTSysSeq
            );
            // this.isnextLookUp = false;
            // this.gListDetailForm.controls['lmtTypeSysSeq'].setValue(
            //   data.lTSysSeq
            // );
            //           ;
          }
          //  debugger;
          return this.dataService
            .getNextLimitHirarchy(data.lTSysSeq)
            .subscribe((data1: any) => {
              //        ;
              if (data1.corrdata.length > 2) {
                //     ////commentRemoved1');
                this.lookupenableValidation = false;
              }
              if (data1.corrdata.length !== 0 && data1.corrdata.length <= 2) {
                //    ////commentRemoved2');
                this.lookupenableValidation = true;
              }
              if (data1.corrdata.length === 0) {
                //  ////commentRemoved3');
                this.lookupenableValidation = true;
              }

              if (data1.corrdata.length > 2) {
                this.isLookupLinkEnabled = false;
                this.lookupIdmultipleloojkup = data1.corrdata[1].lmtEntityCode;
                //commentRemoved(this.lookupIdmultipleloojkup);

                this.gListDetailForm.controls['lmtEntitySysSeq'].setValue(
                  data1.corrdata[1].lmtEntitySysSeq
                );

                this.gListDetailForm.controls['lmtKey'].setValue(
                  data1.corrdata[1].lmtEntitySysSeq
                );

                this.gListDetailForm.controls['code'].setValue(
                  data1.corrdata[0].lmtEntityCode +
                    ',' +
                    data1.corrdata[1].lmtEntityCode +
                    ',TN'
                );

                this.gListDetailForm.controls['hierarchyList'].setValue(
                  data1.corrdata[0].sysSeq +
                    ',' +
                    data1.corrdata[1].sysSeq +
                    ',' +
                    data1.corrdata[2].sysSeq
                );

                this.gListDetailForm.controls['codeValue'].setValue(
                  data1.corrdata[1].lmtTypeCode +
                    ',' +
                    data1.corrdata[1].lmtEntityName
                );

                // this.gListDetailForm.controls['lmtTypeSysSeq'].setValue(
                //   data1.corrdata[1].lmtEntitySysSeq
                // );
              } else {
                if (data1.corrdata.length !== 0) {
                  this.gListDetailForm.controls['lmtEntitySysSeq'].setValue(
                    data1.corrdata[0].lmtEntitySysSeq
                  );

                  this.gListDetailForm.controls['lmtKey'].setValue(
                    data1.corrdata[0].lmtEntitySysSeq
                  );

                  this.gListDetailForm.controls['code'].setValue(
                    data1.corrdata[0].lmtEntityCode + ',TN'
                  );

                  this.gListDetailForm.controls['codeValue'].setValue(
                    data1.corrdata[0].lmtTypeCode
                  );

                  this.gListDetailForm.controls['hierarchyList'].setValue(
                    data1.corrdata[0].sysSeq + ',' + data1.corrdata[1].sysSeq
                  );
                }

                this.lookupIdmultipleloojkup = '';
                this.isLookupLinkEnabled = true;
                this.nextLookUp();
              }
            });
        }
        // //commentRemoved(this.gformDS);
      }
    );
    // this.gchildModuleId = 1021;
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece
   * of code at different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * Here it is used for :
   * declaring lookup components.
   * calling create() method.
   * initializing select box datasets
   */

  ngOnInit() {
    this.directiveValues = ['totalSharedAmt', 'totalSharedAmtCV'];

    this.ccyTargetControls = 'ccySysSeq, ccyCode';
    this.ccyTargetFields = 'sysSeq, ccyCode';
    this.lookupControlsMAp['ccy'] = [
      this.ccyTargetControls,
      this.ccyTargetFields
    ];

    this.thersholdPercntEN_DIS = true;
    this.lookupIdmultipleloojkup = 'lmttypeLookup';

    this.isSave = true;

    this.shareLimitsWithSpBranchesList = this.getshareLimitsWithSpBranchesList();
    this.thersholdPercntOptionsList = this.getthersholdPercntOptions();

    this.create();
    // this.initializeForListDataSet();

    this.lookupComponents = [
      new ComponentItem('lmttypeLookup', LimittypeLookupComponent, {
        lookupUrl: '/limittype',
        targetControls: 'lTSysSeq,lTName',
        targetFields: 'sysSeq, lmtTypeName'
      }),

      new ComponentItem(
        'secondaryFacilitylmttypeLookup',
        LimittypeLookupComponent,
        {
          lookupUrl: '/limittype',
          targetControls: 'secLmtTypeSysSeq,secLmtTypeCode,secLmtTypeName',
          targetFields: 'sysSeq,lmtTypeCode,lmtTypeName'
        }
      ),

      new ComponentItem('PC', ProductTypeLookupComponent, {
        lookupUrl: '/producttype',
        // targetControls: 'lmtTypeSysSeq,lmtTypeName,lmtTypeCode,lmtEntityCode,lmtHierarchySysSeq',
        targetControls: 'lTSysSeq,lTName',
        targetFields: 'sysSeq, productTypeName'
      }),
      new ComponentItem('PD', ProductLookupComponent, {
        lookupUrl: '/product',
        // targetControls: 'lmtTypeSysSeq,lmtTypeName,lmtTypeCode,lmtEntityCode,lmtHierarchySysSeq',
        targetControls: 'lTSysSeq,lTName',
        targetFields: 'sysSeq, productName'
      }),
      new ComponentItem('LG', LgdLookupComponent, {
        lookupUrl: '/lgd',
        // targetControls: 'lmtTypeSysSeq,lmtTypeName,lmtTypeCode,lmtEntityCode,lmtHierarchySysSeq',
        targetControls: 'lTSysSeq,lTName',
        targetFields: 'sysSeq, lgdName'
      }),

      new ComponentItem('ccy', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.ccyTargetControls,
        targetFields: this.ccyTargetFields
      })
    ];

    this.sysParams$.subscribe(data => {
      this.sysBaseCurrency = data.sbcCode;
    });
  }

  /**
   * It is invoked only once when the view is instantiated.
   * dispatching action of getting list dataset
   */
  ngAfterViewInit() {
    this.store.dispatch<any>(this.subtabActions.getList());

    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }

  /**
   * Overriding the function for initializing dataset of CBLIMITINFO object.
   */
  initializeForListDataSet = () => {
    this.gListDetailForm = this.formBuilder.group({
      codeValueDesc: [this.gformDS.codeValueDesc || '', [Validators.required]],
      accountNo: [this.gformDS.accountNo || ''],

      thersholdPercnt: [
        this.gformDS.thersholdPercnt || '',
        [Validators.min(1), Validators.max(100)]
      ],

      ccySysSeq: [this.gformDS.ccySysSeq || ''],
      ccyCode: [this.gformDS.ccyCode || '', Validators.required],

      shareLmtOptions: [this.gformDS.shareLmtOptions || 3, Validators.required],
      thersholdType: [this.gformDS.thersholdType || 3],

      sysSeq: [this.gformDS.sysSeq || ''],
      cbLmtSysSeq: [this.gformDS.cbLmtSysSeq || ''],
      lmtTypeSysSeq: [this.gformDS.lmtTypeSysSeq || ''],
      lmtTypeCode: [this.gformDS.lmtTypeCode || ''],
      lmtTypeName: [this.gformDS.lmtTypeName || ''],
      secLmtTypeSysSeq: [this.gformDS.secLmtTypeSysSeq || ''],
      secLmtTypeCode: [this.gformDS.secLmtTypeCode || ''],
      secLmtTypeName: [this.gformDS.secLmtTypeName || ''],
      isLmtShared: [this.gformDS.isLmtShared || 1],
      gfid: [this.gformDS.gfid || ''],
      lmtKey: [this.gformDS.lmtKey || ''],
      hierarchy: [this.gformDS.hierarchy || ''],
      hierarchyList: [this.gformDS.hierarchyList || ''],
      code: [this.gformDS.code || ''],
      codeValue: [this.gformDS.codeValue || ''],
      codeValueSysSeq: [this.gformDS.codeValueSysSeq || ''],
      lmtEntitySysSeq: [this.gformDS.lmtEntitySysSeq || ''],
      totalSharedAmt: [this.gformDS.totalSharedAmt || ''],
      totalSharedAmtCV: [this.gformDS.totalSharedAmtCV || ''],
      status: [this.gformDS.status || ''],
      statusDescr: [this.gformDS.statusDescr || ''],
      versionNo: [this.gformDS.versionNo || ''],
      cbLmtVersionNo: [this.gformDS.cbLmtVersionNo || ''],
      expireOn: [this.gformDS.expireOn || '']
    });

    this.parentdetailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      this.gListDetailForm.controls['cbLmtVersionNo'].setValue(data.versionNo);
    });
  };

  /**
   * For applying validation on multiple lookup field
   */
  nextLookUp = () => {
    if (this.lookupenableValidation === false) {
      this.isnextLookUp = true;
    }
    if (this.lookupenableValidation === true) {
      this.isnextLookUp = false;
    }
  };

  /**
   * Select box dataset
   */
  getshareLimitsWithSpBranchesList = (): any => {
    return [
      { id: 3, val: 'No' },
      { id: 1, val: 'All Branches' },
      { id: 2, val: 'Specific Branches' }
    ];
  };

  /**
   * Select box dataset
   */
  getthersholdPercntOptions = (): any => {
    return [
      { id: 1, val: 'Inherit' },
      { id: 2, val: 'Manually Defined' },
      { id: 3, val: 'N/A' }
    ];
  };

  /**
   * Enable/Disable field on condition
   * @param e checkbox event
   */
  dependentThersholdPercnt(e) {
    ////commentRemoved
    this.setThersholdPercent(e.value);
    // if (e.value === 1) {
    //   this.gListDetailForm.controls['thersholdPercnt'].setValue(
    //     this.thersholdPercntfieled
    //   );
    //   this.thersholdPercntEN_DIS = true;
    // }
    // if (e.value === 2) {
    //   this.thersholdPercntEN_DIS = false;
    // }
    // if (e.value === 3) {
    //   this.gListDetailForm.controls['thersholdPercnt'].setValue('');
    //   this.thersholdPercntEN_DIS = true;
    // }
  }

  setThersholdPercent = msValue => {
    if (msValue === 1) {
      this.gListDetailForm.controls['thersholdPercnt'].setValue(
        this.thersholdPercntfieled
      );
      this.thersholdPercntEN_DIS = true;
    }
    if (msValue === 2) {
      this.gListDetailForm.controls['thersholdPercnt'].setValue('');
      this.thersholdPercntEN_DIS = false;
    }
    if (msValue === 3) {
      this.gListDetailForm.controls['thersholdPercnt'].setValue('');
      this.thersholdPercntEN_DIS = true;
    }
  };

  // showAutolookup = (lookupId: string, e) => {
  //   this.store.getState().common.csAutoLookupParams.lookupArgs = {
  //     lookupUrl: lookupId
  //   };
  //   this.getlookupData(
  //     this.store.getState().common.csAutoLookupParams.lookupArgs,
  //     e
  //   );
  // };

  /**
   * calling currency lookup and setting selected (default) value for search box.
   */
  ShowLookupccy = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gListDetailForm.controls['ccyCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**
   * calling LimitType lookup and setting selected (default) value for search box.
   * On the basis of first lookup's selected value , calling the second lookup on the same field.
   * concatenating all the value.
   */
  ShowLookupForLimitType = () => {
    //   ;
    if (this.lookupIdmultipleloojkup === 'lmttypeLookup') {
      this.gListDetailForm.controls['codeValueDesc'].setValue('');

      this.gListDetailForm.controls['codeValueSysSeq'].setValue('');
    }
    this.i = 0;
    this.store.getState().common.csLookupObject.lookupArgs = {
      lmtCatSysSeq: 1020
    };
    this.ShowLookup(
      this.lookupIdmultipleloojkup,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**
   * calling SecondaryLimitType lookup.
   *  setting >
   *   lookup arguments
   */
  ShowLookupForSecondaryLimitType = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      //   searchedText: this.gListDetailForm.controls['secLmtTypeCode'].value,
      excludeFilter: this.gListDetailForm.controls['hierarchy'].value,
      lmtCatSysSeq: 1020
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /**
   *overriding onsubmit method for applying customized conditional validations for this object.
   * @param e
   */
  onSubmit(e) {
    ////commentRemoved
    let values = ['totalSharedAmt', 'totalSharedAmtCV'];
    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.formatvalues,
        this.gListDetailForm
      );
    });
    switch (e.itemData.prvValue) {
      case -9999:
        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case 560:
        this.submitted = true;

        this.nextLookUp();

        if (this.isnextLookUp === true) {
          return;
        }
        if (this.gListDetailForm.invalid) {
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;

        this.update();
        this.create();

        this.submitted = false;

        break;

      case 600:
        this.submitted = true;

        this.nextLookUp();

        if (this.isnextLookUp === true) {
          return;
        }

        if (this.gListDetailForm.invalid) {
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gListDetailForm.controls['cbLmtSysSeq'].setValue(
          this.store.getState().common.inputData.sysSeq
        );
        this.gformDS = this.gListDetailForm.value;

        this.save();

        this.create();

        this.submitted = false;

        break;

      case -1:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.create();
        break;

      case 240:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;

        this.verify();

        this.create();

        break;

      case 590:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;

        this.revertchanges();

        this.create();

        break;

      case 570:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;

        this.delete();
        this.create();

        break;
      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.gActionDS = this.getChileSelectActions(undefined);
        break;
    }
  }

  /**
   * Overriding create() method for customizing the functionality of this method.
   * This function is setting default values in reactive form fields from ParentDetailObject and SystemParameter store.
   *
   */
  create = () => {
    this.gformDS = new Object() as Cblimitinfo;
    this.initializeForListDataSet();

    this.isSave = true;
    this.isLookupLinkEnabled = false;

    this.lookupenableValidation = true;
    this.isnextLookUp = false;
    this.gActionDS = this.getChileSelectActions(undefined);

    ////commentRemoved

    this.parentdetailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];

      this.gListDetailForm.controls['ccySysSeq'].setValue(data.ccySysSeq);
      this.gListDetailForm.controls['ccyCode'].setValue(data.ccyCode);
      this.gListDetailForm.controls['cbLmtVersionNo'].setValue(data.versionNo);
      ////commentRemoved
    });

    this.sysParams$.subscribe(data => {
      // debugger;
      // //commentRemoved(data.systemLevelThresholdforCustomerLimits);
      this.thersholdPercntfieled = data.systemLevelThresholdforCustomerLimits;

      this.gListDetailForm.controls['thersholdPercnt'].setValue(
        data.systemLevelThresholdforCustomerLimits
      );
    });
    this.setThersholdPercent(
      this.gListDetailForm.controls['thersholdType'].value
    );
    this.lookupIdmultipleloojkup = 'lmttypeLookup';
  };

  /**
   * overriding delete() for customizing the method.
   */
  delete = () => {
    const currentRecord = this.dxDataList.instance.getSelectedRowsData();
    if (
      currentRecord === null ||
      currentRecord === undefined ||
      currentRecord[0] === undefined
    ) {
      return;
    }

    this.store.dispatch<any>(
      this.subtabActions.deleteRecord(
        currentRecord[0].sysSeq,
        this.gformDS.cbLmtVersionNo
      )
    );
    // notify('Deleted successfully', 'success', 3000);

    // this.initializeForListDataSet();
    this.create();
  };

  /**
   * overriding verify() for customizing the method.
   */
  verify = () => {
    this.store.dispatch<any>(
      this.subtabActions.verifyRecord(
        this.gformDS.sysSeq,
        this.gformDS.cbLmtVersionNo
      )
    );
  };

  /**
   * overriding revertchanges() for customizing the method.
   */
  revertchanges = () => {
    this.store.dispatch<any>(
      this.subtabActions.revertChanges(
        this.gformDS.sysSeq,
        this.gformDS.cbLmtVersionNo
      )
    );
  };

  loadData = (e): void => {
    this.isSave = false;
    this.store.dispatch<any>(this.subtabActions.getDetail(e.key.sysSeq));
    this.lookupIdmultipleloojkup = 'lmttypeLookup';
    this.isLookupLinkEnabled = true;
  };
}
