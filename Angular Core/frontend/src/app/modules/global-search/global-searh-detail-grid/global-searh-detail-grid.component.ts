import {
  Component,
  OnInit,
  AfterViewInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { Router, ActivatedRoute } from '@angular/router';
import { CoreComponent } from '../../common/components/CoreScripts/core.component';
import { FormGroup, FormBuilder } from '@angular/forms';
import { GlobalSearch } from './../GlobalSearch';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CommonActions } from 'app/appstore/common/common.actions';
import { GlobalSearchActions } from 'app/appstore/globalSearch/globalsearch.actions';
import { DatePipe } from '@angular/common';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { ProductLookupComponent } from 'app/modules/setup/components/product/product-lookup/product-lookup.component';
import { GoodsLookupComponent } from 'app/modules/setup/components/goods/goods-lookup/goods-lookup.component';
import { BeneficiaryLookupComponent } from 'app/modules/setup/components/beneficiary/beneficiary-lookup/beneficiary-lookup.component';
import {
  clearLookupData,
  getlookupData,
  itemClick
} from 'app/modules/common/components/Lookups/auto-lookup-functions';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { Lookups } from 'app/modules/common/components/Lookups/Lookups';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

@Component({
  selector: 'corr-global-searh-detail-grid',
  templateUrl: './global-searh-detail-grid.component.html',
  styleUrls: ['./global-searh-detail-grid.component.scss'],
  providers: [DatePipe]
})
export class GlobalSearhDetailGridComponent extends Lookups<GlobalSearch>
  implements OnInit, AfterViewInit {
  @select(['globalsearch', 'inputData']) inputData$;
  @select(['userData', 'userDetailData']) userData$;
  @select(['globalSearch', 'globalSearchFilter']) globalSearchFilterData$;
  getSearchResuldGrid;
  listItemsStatus;
  ccyTargetControls: any;
  ccyTargetFields: any;
  ctryTargetControls: any;
  ctryTargetFields: any;
  siteTargetControls: string;
  siteTargetFields: string;
  cpTargetControls: string;
  cpTargetFields: string;
  prodTargetControls: string;
  prodTargetFields: string;
  gdsTargetControls: string;
  gdsTargetFields: string;
  beneTargetControls: string;
  beneTargetFields: string;
  selected = [];
  i;
  isShowGrid = false;
  statusArray;
  gDetailDS = new Object() as GlobalSearch;
  gDetailForm: FormGroup;
  isCheckedDcr = false;
  isCheckedIcr = false;
  isCheckedBothCtryType = true;
  isCheckedBid = false;
  isCheckedCredit = false;
  isCheckedBothApplicationType = true;
  contrRefNoOptions;
  sellerRefNoOptions;
  tfsRefNoOptions;
  othRefNoOptions;
  branchNameOptions;
  cpNameOptions;
  beneNameOptions;
  dealAmountOptions;
  ccyOptions;
  ctryOptions;
  originalOpeningDate;
  originalOpeningDateOptions;
  openingDateOptions;
  matDateOptions;
  prodOptions;
  gdsOptions;
  ctryType;
  applicationType;
  ctryTypeId = 3;
  applicationTypeId = 3;
  dealType;
  status;
  hideShowLookup: boolean;
  clearLookupData;
  formName: any;
  detailName: any;
  isBetweenDealAmount = false;
  isBetweenOriginalOpeningDate = false;
  isBetweenOpeningDate = false;
  isBetweenMatDate = false;
  paymentValues: any = {};
  isPB = false;

  constructor(
    public store: NgRedux<any>,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    private formBuilder: FormBuilder,
    public globablSearchActions: GlobalSearchActions,
    private datePipe: DatePipe,
    public commonActions: CommonActions,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions
  ) {
    super(
      store,
      componentFactoryResolver,
      router,
      activatedRoute,
      commonActions
    );
    this.clearLookupData = clearLookupData;
    this.formName = 'gDetailForm';
    this.detailName = 'gDetailDS';

    this.globalSearchFilterData$.subscribe(data => {
      if (data) {
        //commentRemoved(data);
        this.gDetailDS = data;
        let x = data.status.split(',').join(',');
        this.selected = x.split(',');

        ////commentRemoved
        ////commentRemoved
      } else {
        this.gDetailDS = new Object() as GlobalSearch;
      }
      this.isShowGrid = this.gDetailDS.isShowGrid;
      this.initializeDataSet();
    });
    this.userData$.subscribe(usrData => {
      this.gDetailDS.usrSysSeq = usrData.sysSeq;
    });
  }
  selectedStatusArray(status) {
    var temp = new Array();
    temp = status.split(',');
    for (this.i in temp) {
      temp[this.i] = parseInt(temp[this.i], 10);
    }
    return temp;
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      contrRefNo: [this.gDetailDS.contrRefNo || ''],
      contrRefNoOptions: [this.gDetailDS.contrRefNoOptions || 'CT'],
      sellerRefNo: [this.gDetailDS.sellerRefNo || ''],
      sellerRefNoOptions: [this.gDetailDS.sellerRefNoOptions || 'CT'],
      tfsRefNo: [this.gDetailDS.tfsRefNo || ''],
      tfsRefNoOptions: [this.gDetailDS.tfsRefNoOptions || 'CT'],
      othRefNo: [this.gDetailDS.othRefNo || ''],
      othRefNoOptions: [this.gDetailDS.othRefNoOptions || 'CT'],
      branchName: [this.gDetailDS.branchName || ''],
      branchNameOptions: [this.gDetailDS.branchNameOptions || 'CT'],
      cpName: [this.gDetailDS.cpName || ''],
      cpNameOptions: [this.gDetailDS.cpNameOptions || 'CT'],
      beneName: [this.gDetailDS.beneName || ''],
      beneNameOptions: [this.gDetailDS.beneNameOptions || 'CT'],
      dealAmount: [this.gDetailDS.dealAmount || ''],
      dealAmount2: [this.gDetailDS.dealAmount2 || ''],
      dealAmountOptions: [this.gDetailDS.dealAmountOptions || 'ET'],
      ccyName: [this.gDetailDS.ccyName || ''],
      ccyOptions: [this.gDetailDS.ccyOptions || 'CT'],
      ctryName: [this.gDetailDS.ctryName || ''],
      ctryOptions: [this.gDetailDS.ctryOptions || 'CT'],
      dcrName: [this.gDetailDS.dcrName || ''],
      icrName: [this.gDetailDS.icrName || ''],
      dcr: [this.gDetailDS.dcr || false],
      icr: [this.gDetailDS.icr || false],
      ctryType: [this.gDetailDS.ctryType || this.ctryTypeId],
      originalOpeningDate: [this.gDetailDS.originalOpeningDate || ''],
      originalOpeningDate2: [this.gDetailDS.originalOpeningDate2 || ''],
      originalOpeningDateOptions: [
        this.gDetailDS.originalOpeningDateOptions || 'ET'
      ],
      openingDate: [this.gDetailDS.openingDate || ''],
      openingDate2: [this.gDetailDS.openingDate2 || ''],
      openingDateOptions: [this.gDetailDS.openingDateOptions || 'ET'],
      matDate: [this.gDetailDS.matDate || ''],
      matDate2: [this.gDetailDS.matDate2 || ''],
      matDateOptions: [this.gDetailDS.matDateOptions || 'ET'],
      prodName: [this.gDetailDS.prodName || ''],
      prodOptions: [this.gDetailDS.prodOptions || 'CT'],
      gdsName: [this.gDetailDS.gdsName || ''],
      gdsOptions: [this.gDetailDS.gdsOptions || 'CT'],
      rdoBid: [this.gDetailDS.rdoBid || false],
      rdoCredit: [this.gDetailDS.rdoCredit || false],
      applicationType: [
        this.gDetailDS.applicationType || this.applicationTypeId
      ],
      status: [this.gDetailDS.status || '1,1'],
      ccySysSeq: [this.gDetailDS.ccySysSeq || ''],
      ctrySysSeq: [this.gDetailDS.ctrySysSeq || ''],
      branchSysSeq: [this.gDetailDS.branchSysSeq || ''],
      cpSysSeq: [this.gDetailDS.cpSysSeq || ''],
      prodSysSeq: [this.gDetailDS.prodSysSeq || ''],
      gdsSysSeq: [this.gDetailDS.gdsSysSeq || ''],
      beneSysSeq: [this.gDetailDS.beneSysSeq || ''],
      cpCode: [this.gDetailDS.cpCode || ''],
      dealType: [this.gDetailDS.dealType || 'T'],
      amount: [this.gDetailDS.amount || ''],
      branchCode: [this.gDetailDS.branchCode || ''],
      isShowGrid: [this.gDetailDS.isShowGrid || false]
    });
  };

  ngAfterViewInit() {}

  ngOnInit() {
    // this.gDetailDS.isShowGrid = false;
    this.ccyTargetControls = 'ccySysSeq, ccyName';
    this.ccyTargetFields = 'sysSeq, ccyName';
    this.lookupControlsMAp['ccyLookup'] = [
      this.ccyTargetControls,
      this.ccyTargetFields
    ];
    this.ctryTargetControls = 'ctrySysSeq, ctryName';
    this.ctryTargetFields = 'sysSeq, ctryName';
    this.lookupControlsMAp['ctryLookup'] = [
      this.ctryTargetControls,
      this.ctryTargetFields
    ];
    this.siteTargetControls = 'branchSysSeq, branchName';
    this.siteTargetFields = 'sysSeq, siteName';
    this.lookupControlsMAp['siteLookup'] = [
      this.siteTargetControls,
      this.siteTargetFields
    ];

    this.cpTargetControls = 'cpSysSeq, cpName';
    this.cpTargetFields = 'sysSeq, cbname';
    this.lookupControlsMAp['counterpartyLookup'] = [
      this.cpTargetControls,
      this.cpTargetFields
    ];

    this.prodTargetControls = 'prodSysSeq, prodName';
    this.prodTargetFields = 'sysSeq, productName';
    this.lookupControlsMAp['productLookup'] = [
      this.prodTargetControls,
      this.prodTargetFields
    ];

    this.gdsTargetControls = 'gdsSysSeq, gdsName';
    this.gdsTargetFields = 'sysSeq, gdsName';
    this.lookupControlsMAp['goodsLookup'] = [
      this.gdsTargetControls,
      this.gdsTargetFields
    ];

    this.beneTargetControls = 'beneSysSeq, beneName';
    this.beneTargetFields = 'sysSeq, beneName';
    this.lookupControlsMAp['beneficiaryLookup'] = [
      this.beneTargetControls,
      this.beneTargetFields
    ];
    this.lookupComponents = [
      new ComponentItem('ccyLookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.ccyTargetControls,
        targetFields: this.ccyTargetFields
      }),
      new ComponentItem('ctryLookup', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: this.ctryTargetControls,
        targetFields: this.ctryTargetFields
      }),
      new ComponentItem('siteLookup', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: this.siteTargetControls,
        targetFields: this.siteTargetFields
      }),

      new ComponentItem('counterpartyLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.cpTargetControls,
        targetFields: this.cpTargetFields
      }),

      new ComponentItem('productLookup', ProductLookupComponent, {
        lookupUrl: '/product',
        targetControls: this.prodTargetControls,
        targetFields: this.prodTargetFields
      }),

      new ComponentItem('goodsLookup', GoodsLookupComponent, {
        lookupUrl: '/goods',
        targetControls: this.gdsTargetControls,
        targetFields: this.gdsTargetFields
      }),

      new ComponentItem('beneficiaryLookup', BeneficiaryLookupComponent, {
        lookupUrl: '/beneficiary',
        targetControls: this.beneTargetControls,
        targetFields: this.beneTargetFields
      })
    ];
    this.initializeDataSet();

    this.contrRefNoOptions = this.getcontrRefNoOptions();
    this.sellerRefNoOptions = this.getsellerRefNoOptions();
    this.tfsRefNoOptions = this.gettfsRefNoOptions();
    this.othRefNoOptions = this.getothRefNoOptions();
    this.branchNameOptions = this.getbranchNameOptions();
    this.cpNameOptions = this.getcpNameOptions();
    this.beneNameOptions = this.getbeneNameOptions();
    this.dealAmountOptions = this.getdealAmountOptions();
    this.ccyOptions = this.getccyOptions();
    this.ctryOptions = this.getctryOptions();
    this.originalOpeningDateOptions = this.getoriginalOpeningDateOptions();
    this.openingDateOptions = this.getopeningDateOptions();
    this.matDateOptions = this.getmatDateOptions();
    this.prodOptions = this.getprodOptions();
    this.gdsOptions = this.getgdsOptions();
    this.dealType = this.getDealType();
    this.ctryType = this.getCtryType();
    this.applicationType = this.getApplicationType();
    this.status = this.getstatus();
    this.checkBetweenDealAmountAndDetailDs(this.gDetailDS.dealAmountOptions);
    this.checkBetweenOriginalOpeningDateAndDetailDs(
      this.gDetailDS.originalOpeningDateOptions
    );
    this.checkBetweenOpeningDateAndDetailDs(this.gDetailDS.openingDateOptions);
    this.checkBetweenMatDateAndDetailDs(this.gDetailDS.matDateOptions);
  }
  getcontrRefNoOptions(): any {
    return [
      { id: 'CT', val: 'Containing Text' },
      { id: 'SW', val: 'Starting With' }
    ];
  }
  getsellerRefNoOptions(): any {
    return [
      { id: 'CT', val: 'Containing Text' },
      { id: 'SW', val: 'Starting With' }
    ];
  }
  gettfsRefNoOptions(): any {
    return [
      { id: 'CT', val: 'Containing Text' },
      { id: 'SW', val: 'Starting With' }
    ];
  }
  getothRefNoOptions(): any {
    return [
      { id: 'CT', val: 'Containing Text' },
      { id: 'SW', val: 'Starting With' }
    ];
  }
  getbranchNameOptions(): any {
    return [
      { id: 'CT', val: 'Containing Text' },
      { id: 'SW', val: 'Starting With' }
    ];
  }
  getcpNameOptions(): any {
    return [
      { id: 'CT', val: 'Containing Text' },
      { id: 'ET', val: 'Equal To' },
      { id: 'SW', val: 'Starting With' }
    ];
  }
  getbeneNameOptions(): any {
    return [
      { id: 'CT', val: 'Containing Text' },
      { id: 'ET', val: 'Equal To' },
      { id: 'SW', val: 'Starting With' }
    ];
  }
  getdealAmountOptions(): any {
    return [
      { id: 'ET', val: 'Equal To' },
      { id: 'BW', val: 'Between' },
      { id: 'GT', val: '>' },
      { id: 'LT', val: '<' }
    ];
  }
  getccyOptions(): any {
    return [
      { id: 'CT', val: 'Containing Text' },
      { id: 'SW', val: 'Starting With' }
    ];
  }
  getctryOptions(): any {
    return [
      { id: 'CT', val: 'Containing Text' },
      { id: 'SW', val: 'Starting With' }
    ];
  }

  getoriginalOpeningDateOptions(): any {
    return [
      { id: 'ET', val: 'Equal To' },
      { id: 'BW', val: 'Between' },
      { id: 'GT', val: '>' },
      { id: 'LT', val: '<' }
    ];
  }
  getopeningDateOptions(): any {
    return [
      { id: 'ET', val: 'Equal To' },
      { id: 'BW', val: 'Between' },
      { id: 'GT', val: '>' },
      { id: 'LT', val: '<' }
    ];
  }
  getmatDateOptions(): any {
    return [
      { id: 'ET', val: 'Equal To' },
      { id: 'BW', val: 'Between' },
      { id: 'GT', val: '>' },
      { id: 'LT', val: '<' }
    ];
  }
  getprodOptions(): any {
    return [
      { id: 'CT', val: 'Containing Text' },
      { id: 'SW', val: 'Starting With' }
    ];
  }
  getgdsOptions(): any {
    return [
      { id: 'CT', val: 'Containing Text' },
      { id: 'SW', val: 'Starting With' }
    ];
  }

  getDealType(): any {
    return [
      { id: 'T', val: 'Transaction' },
      { id: 'TH', val: 'Transaction History' },
      { id: 'TA', val: 'Transaction Amendment' },
      { id: 'TAH', val: 'Transaction Amendment History' },
      { id: 'PB', val: 'Participation Bought' },
      { id: 'PBH', val: 'Participation Bought History' },
      { id: 'PBA', val: 'Participation Bought Amendment' },
      { id: 'PBAH', val: 'Participation Bought Amendment History' },
      { id: 'D', val: 'Distribution' },
      { id: 'DH', val: 'Distribution History' },
      { id: 'DA', val: 'Distribution Amendment' },
      { id: 'DAH', val: 'Distribution Amendment History' }
    ];
  }
  getstatus(): any {
    return [
      { id: '777', val: 'All Statuses' },
      { id: '590', val: 'Booked' },
      { id: '10', val: 'Entered' },
      { id: '570', val: 'Submitted' },
      { id: '560', val: 'Approved' },
      { id: '600', val: 'Cancelled' },
      { id: '180', val: 'Declined' },
      { id: '400', val: 'Rebounded' },
      { id: '410', val: 'Pulled Back' },
      { id: '640', val: 'First Approved' },
      { id: '650', val: 'First Decline' },
      { id: '680', val: 'Distribution Recommended' },
      { id: '670', val: 'Distribution Required' },
      { id: '620', val: 'Reserve Limit' },
      { id: '610', val: 'Paid' },
      { id: '700', val: 'Resubmitted' },
      { id: '840', val: 'Pending Mature' },
      { id: '690', val: 'Settled' },
      { id: '820', val: 'Awaiting Permission' },
      { id: '720', val: 'Amendment Permitted' },
      { id: '750', val: 'Amendment Decline' }
    ];
  }

  getCtryType = (): any => {
    return [
      { text: 'DCR', id: 1 },
      { text: 'ICR', id: 2 },
      { text: 'Both', id: 3 }
    ];
  };

  getApplicationType = (): any => {
    return [
      { text: 'Bid Application', id: 1 },
      { text: 'Credit Application', id: 2 },
      { text: 'Both', id: 3 }
    ];
  };

  setCtryType = e => {
    this.ctryTypeId = e.value;
    this.gDetailDS.ctryType = this.ctryTypeId;
    this.setRadioInModel();
  };
  setApplicationType = e => {
    this.applicationTypeId = e.value;
    this.gDetailDS.applicationType = this.applicationTypeId;
    this.setRadioInModel();
  };
  setRadioInModel() {
    if (this.ctryTypeId == 1) {
      this.gDetailDS.dcr = true;
      this.gDetailDS.icr = false;
    } else if (this.ctryTypeId == 2) {
      this.gDetailDS.dcr = false;
      this.gDetailDS.icr = true;
    } else if (this.ctryTypeId == 3) {
      this.gDetailDS.dcr = false;
      this.gDetailDS.icr = false;
    } else {
      this.gDetailDS.dcr = false;
      this.gDetailDS.icr = false;
    }

    if (this.applicationTypeId == 1) {
      this.gDetailDS.rdoBid = true;
      this.gDetailDS.rdoCredit = false;
    } else if (this.applicationTypeId == 2) {
      this.gDetailDS.rdoBid = false;
      this.gDetailDS.rdoCredit = true;
    } else if (this.applicationTypeId == 3) {
      this.gDetailDS.rdoBid = false;
      this.gDetailDS.rdoCredit = false;
    } else {
      this.gDetailDS.rdoBid = false;
      this.gDetailDS.rdoCredit = false;
    }
    ////commentRemoved
    ////commentRemoved
    ////commentRemoved
  }
  ShowLookupccy = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['ccyName'].value
    };

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupctry = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['ctryName'].value
    };

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupSite = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['branchName'].value
    };

    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  ShowLookupcp = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['cpName'].value
    };

    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  ShowLookupprod = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['prodName'].value
    };

    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  ShowLookupgds = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['gdsName'].value
    };

    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };
  ShowLookupbene = (Id: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['beneName'].value
    };

    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  selectDealAmount(e) {
    const id = e.itemData.id;
    this.checkBetweenDealAmount(id);
  }
  checkBetweenDealAmount(id) {
    if (id === 'BW') {
      this.isBetweenDealAmount = true;
    } else {
      this.isBetweenDealAmount = false;
    }
  }
  checkBetweenDealAmountAndDetailDs(id) {
    if (this.gDetailDS.dealAmountOptions === 'BW') {
      this.isBetweenDealAmount = true;
    } else {
      this.isBetweenDealAmount = false;
    }
  }
  selectOriginalOpeningDate(e) {
    const id = e.itemData.id;
    this.checkBetweenOriginalOpeningDate(id);
  }
  checkBetweenOriginalOpeningDate(id) {
    if (id === 'BW') this.isBetweenOriginalOpeningDate = true;
    else this.isBetweenOriginalOpeningDate = false;
  }
  checkBetweenOriginalOpeningDateAndDetailDs(id) {
    if (this.gDetailDS.originalOpeningDateOptions === 'BW')
      this.isBetweenOriginalOpeningDate = true;
    else this.isBetweenOriginalOpeningDate = false;
  }
  selectOpeningDate(e) {
    const id = e.itemData.id;
    this.checkBetweenOpeningDate(id);
  }
  checkBetweenOpeningDate(id) {
    if (id === 'BW') this.isBetweenOpeningDate = true;
    else this.isBetweenOpeningDate = false;
  }
  checkBetweenOpeningDateAndDetailDs(id) {
    if (this.gDetailDS.openingDateOptions === 'BW')
      this.isBetweenOpeningDate = true;
    else this.isBetweenOpeningDate = false;
  }
  selectMatDate(e) {
    const id = e.itemData.id;
    this.checkBetweenMatDate(id);
  }
  checkBetweenMatDate(id) {
    if (id === 'BW') this.isBetweenMatDate = true;
    else this.isBetweenMatDate = false;
  }
  checkBetweenMatDateAndDetailDs(id) {
    if (this.gDetailDS.matDateOptions === 'BW') this.isBetweenMatDate = true;
    else this.isBetweenMatDate = false;
  }
  checkPB(e) {
    if (e.itemData.id == 'PB') {
      this.isPB = true;
    } else {
      this.isPB = false;
      this.gDetailForm.controls['sellerRefNo'].setValue('');
    }
  }
  onOptionChanged(e) {
    ////commentRemoved
    ////commentRemoved
    this.gDetailForm.controls['status'].setValue(e.selectedItemKeys.join(','));
    //commentRemoved(this.gDetailForm.controls['status'].value);

    //commentRemoved(this.gDetailForm.value);
  }
  // onItemClick(e)
  // {
  //   ////commentRemoved
  //   if(e.itemData.id == 777)
  //   {
  //     //commentRemoved("777777777777777777777777");
  //   }
  // }
  onSelectionChanged(e) {
    this.gDetailDS.status;
    ////commentRemoved
    if (e.addedItems[0]) {
      if (e.addedItems[0].id == 777) {
        this.selected = [
          '777',
          '590',
          '10',
          '570',
          '560',
          '600',
          '180',
          '400',
          '410',
          '640',
          '650',
          '680',
          '670',
          '620',
          '610',
          '700',
          '840',
          '690',
          '820',
          '720',
          '750'
        ];
      }
    }
    if (e.removedItems[0]) {
      if (e.removedItems[0].id == 777) {
        this.selected = [];
      }
    }
    ////commentRemoved
  }
  search() {
    this.gDetailDS = this.gDetailForm.value;
    this.gDetailDS.status = this.gDetailDS.status
      ? this.gDetailDS.status
      : '1,1';
    if (
      this.gDetailDS.status ==
      '777,590,10,570,560,600,180,400,410,640,650,680,670,620,610,700,840,690,820,720,750'
    ) {
      this.gDetailDS.status = '1,1';
    }
    this.setRadioInModel();
    this.gDetailDS.isShowGrid = true;
    ////commentRemoved
    this.store.dispatch<any>(
      this.globablSearchActions.getResult(this.gDetailDS)
    );

    this.isShowGrid = true;
  }
  clear() {
    this.gDetailDS = new Object() as GlobalSearch;

    this.store.dispatch<any>(
      this.globablSearchActions.globalSearchResultReset()
    );
    this.gDetailDS.ctryType = 3;
    this.gDetailDS.applicationType = 3;
    this.selected = ['1,1'];
    this.gDetailDS.isShowGrid = false;
    this.isShowGrid = false;
    this.initializeDataSet();

    return;
  }
  onSubmit(e) {
    let values = ['dealAmount', 'dealAmount2'];
    values.forEach(element => {
      this.currencyDirectiveFunctions.savePreviousValues(
        element,
        this.paymentValues,
        this.gDetailForm
      );
    });

    //commentRemoved(this.gDetailForm.value);
    if (this.gDetailForm.invalid) {
      return;
    }
    //commentRemoved(this.gDetailForm.value);
    if (e === 'search') {
      this.search();
    } else if (e === 'clear') {
      this.clear();
    }

    ////commentRemoved
    ////commentRemoved
  }
}
