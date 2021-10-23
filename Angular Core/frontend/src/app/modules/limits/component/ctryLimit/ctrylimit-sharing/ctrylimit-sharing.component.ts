import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { FormAndListComponent } from 'app/modules/common/components/CoreScripts/listAndForm';
import { CtrylimitSharing, CtrySharingPriv } from '../ctrylimit-sharing';
import { select, NgRedux } from '@angular-redux/store';
import { Limittypefacilitylookupfromcblimitsharedto } from '../../cblimit/limittypefacilitylookupfromcblimitsharedto';
import { CommonActions } from 'app/appstore/common/common.actions';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { DataService } from 'app/appstore/data.service';
import { FormBuilder, Validators } from '@angular/forms';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { LtfacilityLookupFromcblimitshareComponent } from '../../cblimit/ltfacility-lookup-fromcblimitshare/ltfacility-lookup-fromcblimitshare.component';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { AmountLocalize } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
/**
 * CountryBankLimit Sharing component
 */
@Component({
  selector: 'corr-ctrylimit-sharing',
  templateUrl: './ctrylimit-sharing.component.html',
  styleUrls: ['./ctrylimit-sharing.component.scss']
})
export class CtrylimitSharingComponent
  extends FormAndListComponent<CtrylimitSharing>
  implements OnInit, OnDestroy {
  @select(['common', 'csDetailData']) parentdetailDS$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  directiveValues: any;
  formatvalues: any = {};
  lookupControlsMAp = {};
  siteFromCBLimitShareTargetControls: any;
  siteFromCBLimitShareTargetFields: any;
  // @select(['subtab', 'subtabDetailData']) subtabDetailData$;

  LimittypefacilitylookupfromcblimitshareDTO: any = new Object() as Limittypefacilitylookupfromcblimitsharedto;

  legalEntitySysSeqParent: any;
  cuSysSeqParent: any;
  limitCapOptions: any;
  sysBaseCurrency: any;
  j: number;
  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );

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
   * @param ctrySharingPriv contains privilages of displaying action buttons.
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
    public ctrySharingPriv: CtrySharingPriv,
    private dataService: DataService,
    private formBuilder: FormBuilder,
    public decimalPipe: DecimalPipe,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions //private datePipe: DatePipe, //  private decimalPipe: DecimalPipe
  ) {
    super(
      store,
      commonActions,
      subtabActions,
      componentFactoryResolver,
      router,
      route,
      1025,
      ctrySharingPriv
    );
    this.gObjName = 'ctrylimit';

    this.obsLookupResultSetListandDetail = this.lookupResultSet$.subscribe(
      data => {
        //////commentRemoved
        if (data === 'lookupResultSet' || data === undefined) {
          return;
        }

        if (
          this.store.getState().common.csLookupObject.lookupArgs.lookupId ===
          'sharinglftype'
        ) {
          // this.gformDS = this.UpdateDetailDataSet(this.gformDS, data);
          // //commentRemoved(this.gformDS);
          this.initializeForListDataSet();
          //commentRemoved(this.gListDetailForm.value);

          this.LimittypefacilitylookupfromcblimitshareDTO = data;
          this.sharingcurrencyformatingAllocationAmt(
            this.LimittypefacilitylookupfromcblimitshareDTO.allocationAmt
          );
          this.sharingcurrencyformatingAllocationAmtCV(
            this.LimittypefacilitylookupfromcblimitshareDTO.allocationAmtCV
          );
          this.setInputData(
            'listsysSeq',
            this.LimittypefacilitylookupfromcblimitshareDTO.cbLimitDetailSysSeq
          );

          this.gListDetailForm.controls['ctryLmtDetailSysSeq'].setValue(
            this.LimittypefacilitylookupfromcblimitshareDTO.cbLimitDetailSysSeq
          );
          this.gListDetailForm.controls[
            'ctryLimitDetailCodeValueDescr'
          ].setValue(
            this.LimittypefacilitylookupfromcblimitshareDTO
              .cbLimitDetailCodeValueDescr
          );

          if (this.store.getState().common.inputData.listsysSeq !== undefined) {
            this.store.dispatch<any>(this.subtabActions.getList());
          }
        }
      }
    );

    // this.obsLookupResultSetListandDetail = this.lookupResultSet$.subscribe(
    //   data => {
    //     //commentRemoved(this.gformDS);
    //     if (data === 'lookupResultSet') {
    //       return;
    //     }
    //     this.gformDS = this.UpdateDetailDataSet(this.gformDS, data);
    //     // //commentRemoved(this.gformDS);
    //     this.initializeForListDataSet();
    //     // //commentRemoved(this.gformDS);
    //   }
    // );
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
    //  this.setInputData('listsysSeq', '');
    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData(
    //     'lookupResultSet',
    //     'lookupResultSet'
    //   )
    // );
    this.siteFromCBLimitShareTargetControls = 'siteSysSeq,siteName';
    this.siteFromCBLimitShareTargetFields = 'sysSeq,siteName';

    this.lookupControlsMAp['siteFromCBLimitShare'] = [
      this.siteFromCBLimitShareTargetControls,
      this.siteFromCBLimitShareTargetFields
    ];
    this.directiveValues = ['amount', 'amountCV'];
    this.gListDS = null;
    this.LimittypefacilitylookupfromcblimitshareDTO = new Object() as Limittypefacilitylookupfromcblimitsharedto;
    // this.gActionDS = this.getSelectActions();

    this.limitCapOptions = this.getlimitCapOptions();

    this.create();
    this.initializeForListDataSet();

    this.lookupComponents = [
      new ComponentItem(
        'sharinglftype',
        LtfacilityLookupFromcblimitshareComponent,
        {
          additionalUrl: '/LimitTypeFacilityLookupFromCtryLimitShare',
          lookupUrl: '/ctrylimitshare',
          targetControls:
            'cbLimitDetailSysSeq,cbLimitDetailCodeValueDescr,allocationAmt,allocationAmtCV,currencyCode,currencyRate',
          targetFields:
            'cbLimitDetailSysSeq,cbLimitDetailCodeValueDescr,allocationAmt,allocationAmtCV,ccyCode,ccyRate'
        }
      ),
      new ComponentItem('siteFromCBLimitShare', SiteLookupComponent, {
        additionalUrl: '/lookupFromCtryLimitShare',
        lookupUrl: '/site',
        targetControls: this.siteFromCBLimitShareTargetControls,
        targetFields: this.siteFromCBLimitShareTargetFields
      })
    ];

    this.parentdetailDS$.subscribe(dataoriginal => {
      ////commentRemoved(data);
      const data = dataoriginal[dataoriginal.length - 1];
      this.legalEntitySysSeqParent = data.leSysSeq;
      this.cuSysSeqParent = data.cuSysSeq;
    });

    this.sysParams$.subscribe(data => {
      //   //commentRemoved(data);

      this.sysBaseCurrency = data.sbcCode;
    });
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }

  /**
   * A lifecycle hook that is called when a directive, pipe, or service is destroyed. Use for any custom cleanup that needs to occur when the instance is destroyed.
   * Overriding the function for removing value from key.
   */
  ngOnDestroy() {
    this.setInputData('listsysSeq', '');
    super.ngOnDestroy();
  }

  /**
   * Overriding the function for initializing dataset of CBLIMIT Sharing object.
   */
  initializeForListDataSet = () => {
    this.gListDetailForm = this.formBuilder.group({
      sysSeq: [this.gformDS.sysSeq || ''],
      isShare: [this.gformDS.isShare || 1],
      siteSysSeq: [this.gformDS.siteSysSeq || ''],
      siteName: [this.gformDS.siteName || ''],
      isLimitCap: [this.gformDS.isLimitCap || '', Validators.required],
      ctryLmtDetailSysSeq: [
        this.gformDS.ctryLmtDetailSysSeq || '',
        Validators.required
      ],
      ctryLimitDetailCodeValueDescr: [
        this.gformDS.ctryLimitDetailCodeValueDescr || ''
      ],
      amount: [this.gformDS.amount || ''],
      amountCV: [this.gformDS.amountCV || ''],
      reservationType: [
        this.gformDS.reservationType || '',
        Validators.required
      ],
      versionNo: [this.gformDS.versionNo || ''],
      statusDescr: [this.gformDS.statusDescr || '']
    });
  };

  /**
   * calling LimitType facility lookup and setting selected (default) value for search box.
   * On the basis of first lookup's selected value , calling the COUNTRYLIMIT SHARING list.
   */
  ShowLookupLimitTypeFacilityLookupFromCBLimitShare = (lookupId: string) => {
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        this.store.getState().common.csLookupObject.lookupResultSet,
        'lookupResultSet'
      )
    );

    this.setInputData('listsysSeq', undefined);

    this.j = 0;
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      ctryLimitSysSeq: this.store.getState().common.inputData.sysSeq,
      lookupId: lookupId
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );

    // return this.lookupResultSet$.subscribe(data => {
    //   if (data !== 'lookupResultSet' && this.j === 0) {
    //     this.j = 1;
    //     this.LimittypefacilitylookupfromcblimitshareDTO = data;
    //     this.sharingcurrencyformatingAllocationAmt(
    //       this.LimittypefacilitylookupfromcblimitshareDTO.allocationAmt
    //     );
    //     this.sharingcurrencyformatingAllocationAmtCV(
    //       this.LimittypefacilitylookupfromcblimitshareDTO.allocationAmtCV
    //     );
    //     this.setInputData(
    //       'listsysSeq',
    //       this.LimittypefacilitylookupfromcblimitshareDTO.cbLimitDetailSysSeq
    //     );
    //   }

    //   this.gListDetailForm.controls['ctryLmtDetailSysSeq'].setValue(
    //     this.LimittypefacilitylookupfromcblimitshareDTO.cbLimitDetailSysSeq
    //   );
    //   this.gListDetailForm.controls['ctryLimitDetailCodeValueDescr'].setValue(
    //     this.LimittypefacilitylookupfromcblimitshareDTO
    //       .cbLimitDetailCodeValueDescr
    //   );

    //   // this.setInputData(
    //   //   'listsysSeq',
    //   //   this.gListDetailForm.controls['ctryLmtDetailSysSeq'].value
    //   // );

    //   if (this.store.getState().common.inputData.listsysSeq !== undefined) {
    //     this.store.dispatch<any>(this.subtabActions.getList());
    //   }
    // });
  };

  /**
   * calling SITE LOOKUP From CtryLimitShare and setting selected (default) value for search box.
   */
  ShowLookuplookupFromCBLimitShare = (lookupId: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      legalEntitySysSeq: this.legalEntitySysSeqParent,
      cuSysSeq: this.cuSysSeqParent
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowAutoLookuplookupFromCBLimitShare = (lookupId: string, e) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupArgs: {
        legalEntitySysSeq: this.legalEntitySysSeqParent,
        cuSysSeq: this.cuSysSeqParent
      },
      lookupUrl: lookupId
    };

    /** calling the lookup with the given lookupArgs */
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e,
      '/lookupFromCBLimitShare'
    );
  };

  /** SelectBox datasource */
  getlimitCapOptions = (): any => {
    return [
      { id: 3, val: 'Limit Reservation' },
      { id: 4, val: 'Limit Cap' }
    ];
  };

  /**
   * calculating Counter value by dividing Amount by its currency rate
   * and setting the resultant value in its form field.
   */
  countervalueCal = () => {
    this.gListDetailForm.controls['amountCV'].setValue(
      this.commonActions.convertToSimpleValue(
        this.gListDetailForm.controls['amount'].value
      ) / this.LimittypefacilitylookupfromcblimitshareDTO.currencyRate
    );
  };

  /**
   * returns display value for CBLIMIT Sharing Grid's COLUMN.
   */
  limitCapdisplayValue = id => {
    switch (id) {
      case '3':
        return 'Limit Reservation';
      case '4':
        return 'Limit Cap';
    }
  };

  /**
   * Setting value in islimitcap field on the basis of reservationType.
   */
  islimitcap = () => {
    const id = this.gListDetailForm.controls['reservationType'].value;
    switch (id) {
      case 3:
        this.gListDetailForm.controls['isLimitCap'].setValue('0');
        break;
      case 4:
        this.gListDetailForm.controls['isLimitCap'].setValue('1');
        break;
    }
  };

  onSubmit(e) {
    let values = ['amount', 'amountCV'];
    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.formatvalues,
        this.gListDetailForm
      );
    });

    super.onSubmit(e);

    // this.commonActions.resetTheValues(this.formatvalues, this.gListDetailForm);
  }

  sharingcurrencyformatingAllocationAmt = e => {
    this.LimittypefacilitylookupfromcblimitshareDTO.allocationAmt = this.currencyDirectiveFunctions.localizeAmount(
      e,
      2
    );
  };

  sharingcurrencyformatingAllocationAmtCV = e => {
    this.LimittypefacilitylookupfromcblimitshareDTO.allocationAmtCV = this.currencyDirectiveFunctions.localizeAmount(
      e,
      2
    );
  };
}
