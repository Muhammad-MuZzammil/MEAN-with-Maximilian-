import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { CoreMISComponent } from 'app/modules/common/components/CoreScripts/core-mis.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { FormBuilder, Validators } from '@angular/forms';
import { MISActions } from 'app/appstore/mis/mis.actions';
import { DataService } from 'app/appstore/data.service';
import { transactionAllDetail } from './transactionAllDetail';
import { from } from 'rxjs';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { BeneficiaryLookupComponent } from 'app/modules/setup/components/beneficiary/beneficiary-lookup/beneficiary-lookup.component';
import { RegionLookupComponent } from 'app/modules/setup/components/region/region-lookup/region-lookup.component';
import { SiteLookupComponent } from 'app/modules/security/components/site/site-lookup/site-lookup.component';
import { SectorLookupComponent } from 'app/modules/setup/components/sector/sector-lookup/sector-lookup.component';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { ProductLookupComponent } from 'app/modules/setup/components/product/product-lookup/product-lookup.component';
import { ProductTypeLookupComponent } from 'app/modules/setup/components/product-type/product-type-lookup/product-type-lookup.component';
import { CounterpartyTypeLookupComponent } from 'app/modules/setup/components/counterparty-type/counterparty-type-lookup/counterparty-type-lookup.component';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { CollateralLookupComponent } from 'app/modules/setup/components/collateral/collateral-lookup/collateral-lookup.component';
import { GeneratedReportsGridComponent } from '../../generated-reports-grid/generated-reports-grid.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';

@Component({
  selector: 'corr-transaction-all-detail',
  templateUrl: './transaction-all-detail.component.html',
  styleUrls: ['./transaction-all-detail.component.scss']
})
export class TransactionAllDetailComponent
  extends CoreMISComponent<transactionAllDetail>
  implements OnInit {
  trxType;
  maturityscheduleCreatedlist;

  dcrRegionTargetControls;
  dcrRegionTargetFields;

  icrRegionTargetControls;
  icrRegionTargetFields;

  bookingOfficeTargetControls;
  bookingOfficeTargetFields;

  sectorDeskTargetControls;
  sectorDeskTargetFields;

  counterpartyTargetControls;
  counterpartyTargetFields;

  customerTargetControls;
  customerTargetFields;

  productTargetControls;
  productTargetFields;

  productTypeTargetControls;
  productTypeTargetFields;

  counterpartyTypeTargetControls;
  counterpartyTypeTargetFields;

  currencyISOTargetControls;
  currencyISOTargetFields;

  collateralTargetControls;
  collateralTargetFields;

  beneficiaryTargetControls;
  beneficiaryTargetFields;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public formBuilder: FormBuilder,
    public misActions: MISActions,
    public misService: DataService,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      activatedRoute,
      misActions,
      misService,
      currencyDirectiveFunctions,
      decimalPipe
    );
  }

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('reportURL', '/transaction/allDetail')
    );

    this.create();

    this.dateOptionList = this.getDateOptionList();
    this.dateOptionList2 = this.getDateOptionList2();
    this.amountCurrency = this.getamountCurrency();
    this.maturityscheduleCreatedlist = this.getmaturityscheduleCreatedlist();
    this.trxType = this.getTrxType();
    this.statusList = this.getStatusList();

    this.dcrRegionTargetControls = 'dcrRegionValue, dcrRegionDisplay';
    this.dcrRegionTargetFields = 'sysSeq, regionName';
    this.lookupControlsMAp['dcrRegionLookup'] = [
      this.dcrRegionTargetControls,
      this.dcrRegionTargetFields
    ];

    this.icrRegionTargetControls = 'icrRegionValue, icrRegionDisplay';
    this.icrRegionTargetFields = 'sysSeq, regionName';
    this.lookupControlsMAp['icrRegionLookup'] = [
      this.icrRegionTargetControls,
      this.icrRegionTargetFields
    ];

    this.bookingOfficeTargetControls = 'siteValue, siteDisplay';
    this.bookingOfficeTargetFields = 'sysSeq, siteName';
    this.lookupControlsMAp['bookingOfficeLookup'] = [
      this.bookingOfficeTargetControls,
      this.bookingOfficeTargetFields
    ];

    this.sectorDeskTargetControls = 'sectorValue, sectorDisplay';
    this.sectorDeskTargetFields = 'sysSeq, sectorName';
    this.lookupControlsMAp['sectorDeskLookup'] = [
      this.sectorDeskTargetControls,
      this.sectorDeskTargetFields
    ];

    this.counterpartyTargetControls = 'counterpartyValue, counterpartyDisplay';
    this.counterpartyTargetFields = 'sysSeq, cbname';
    this.lookupControlsMAp['counterpartyLookup'] = [
      this.counterpartyTargetControls,
      this.counterpartyTargetFields
    ];

    this.customerTargetControls = 'customerValue, customerDisplay';
    this.customerTargetFields = 'sysSeq, cbname';
    this.lookupControlsMAp['customerLookup'] = [
      this.customerTargetControls,
      this.customerTargetFields
    ];

    this.productTargetControls = 'productValue,productDisplay';
    this.productTargetFields = 'sysSeq, productName';
    this.lookupControlsMAp['productLookup'] = [
      this.productTargetControls,
      this.productTargetFields
    ];

    this.productTypeTargetControls = 'productTypeValue,productTypeDisplay';
    this.productTypeTargetFields = 'sysSeq, productTypeName';
    this.lookupControlsMAp['productTypeLookup'] = [
      this.productTypeTargetControls,
      this.productTypeTargetFields
    ];

    this.counterpartyTypeTargetControls =
      'counterpartyTypeValue, counterpartyTypeDisplay';
    this.counterpartyTypeTargetFields = 'sysSeq, cptypeName';
    this.lookupControlsMAp['counterpartyTypeLookup'] = [
      this.counterpartyTypeTargetControls,
      this.counterpartyTypeTargetFields
    ];

    this.currencyISOTargetControls = 'currencyValue, currencyDisplay';
    this.currencyISOTargetFields = 'sysSeq, ccyName';
    this.lookupControlsMAp['currencyISOLookup'] = [
      this.currencyISOTargetControls,
      this.currencyISOTargetFields
    ];

    this.collateralTargetControls =
      'collateralTypeValue, collateralTypeDisplay';
    this.collateralTargetFields = 'sysSeq, colName';
    this.lookupControlsMAp['collateralLookup'] = [
      this.collateralTargetControls,
      this.collateralTargetFields
    ];

    this.beneficiaryTargetControls = 'beneficiaryValue, beneficiaryDisplay';
    this.beneficiaryTargetFields = 'sysSeq, beneName';
    this.lookupControlsMAp['beneficiaryLookup'] = [
      this.beneficiaryTargetControls,
      this.beneficiaryTargetFields
    ];

    this.DynamicComponents = [
      new ComponentItem('generatedReportsGrid', GeneratedReportsGridComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      }),
      new ComponentItem('ctry', CountryLookupComponent, {
        multiselection: true,
        lookupUrl: '/country',
        targetControls: 'ctrySysSeq, ctryNameDisplay',
        targetFields: 'sysSeq, ctryName'
      }),
      new ComponentItem('beneHOctry', CountryLookupComponent, {
        multiselection: true,
        lookupUrl: '/country',
        targetControls: 'beneHOctrySysSeq, beneHOctryNameDisplay',
        targetFields: 'sysSeq, ctryName'
      }),
      new ComponentItem('dcr', RegionLookupComponent, {
        lookupUrl: '/region',
        targetControls: this.dcrRegionTargetControls,
        targetFields: this.dcrRegionTargetFields
      }),
      new ComponentItem('icr', RegionLookupComponent, {
        lookupUrl: '/region',
        targetControls: this.icrRegionTargetControls,
        targetFields: this.icrRegionTargetFields
      }),
      new ComponentItem('site', SiteLookupComponent, {
        lookupUrl: '/site',
        targetControls: this.bookingOfficeTargetControls,
        targetFields: this.bookingOfficeTargetFields
      }),
      new ComponentItem('sector', SectorLookupComponent, {
        lookupUrl: '/sector',
        targetControls: this.sectorDeskTargetControls,
        targetFields: this.sectorDeskTargetFields
      }),
      new ComponentItem('counterparty', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.counterpartyTargetControls,
        targetFields: this.counterpartyTargetFields
      }),
      new ComponentItem('customer', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.customerTargetControls,
        targetFields: this.customerTargetFields
      }),
      new ComponentItem('product', ProductLookupComponent, {
        lookupUrl: '/product',
        targetControls: this.productTargetControls,
        targetFields: this.productTargetFields
      }),
      new ComponentItem('productType', ProductTypeLookupComponent, {
        lookupUrl: '/producttype',
        targetControls: this.productTypeTargetControls,
        targetFields: this.productTypeTargetFields
      }),
      new ComponentItem('counterpartyType', CounterpartyTypeLookupComponent, {
        lookupUrl: '/counterpartytype',
        targetControls: this.counterpartyTypeTargetControls,
        targetFields: this.counterpartyTypeTargetFields
      }),
      new ComponentItem('ccy', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.currencyISOTargetControls,
        targetFields: this.currencyISOTargetFields
      }),
      new ComponentItem('collateralType', CollateralLookupComponent, {
        lookupUrl: '/collateral',
        targetControls: this.collateralTargetControls,
        targetFields: this.collateralTargetFields
      }),
      new ComponentItem('beneficiary', BeneficiaryLookupComponent, {
        lookupUrl: '/beneficiary',
        targetControls: this.beneficiaryTargetControls,
        targetFields: this.beneficiaryTargetFields
      })
    ];
  }

  initializeMISDataSet = () => {
    this.gfilterForm = this.formBuilder.group({
      curentUserName: [this.gfilterDS.curentUserName || ''],
      currentUserSysSeq: [this.gfilterDS.currentUserSysSeq || ''],
      currentSiteCode: [this.gfilterDS.currentSiteCode || ''],

      contractRefNoName: [this.gfilterDS.contractRefNoName || 'CONTR_REF_NO'],
      contractRefNoValue: [this.gfilterDS.contractRefNoValue || ''],
      //  contractRefNoDisplay: [this.gfilterDS.contractRefNoDisplay || ''], //for display purpose only
      contractRefNoOptions: [this.gfilterDS.contractRefNoOptions || 'SW'],

      otherRefNoName: [this.gfilterDS.otherRefNoName || 'OTH_REF_NO'],
      otherRefNoValue: [this.gfilterDS.otherRefNoValue || ''],
      // otherRefNoDisplay: [this.gfilterDS.otherRefNoDisplay || ''], //for display purpose only
      otherRefNoOptions: [this.gfilterDS.otherRefNoOptions || 'SW'],

      tfsLcNoName: [this.gfilterDS.tfsLcNoName || 'TFS_REF_NO'],
      tfsLcfNoValue: [this.gfilterDS.tfsLcfNoValue || ''],
      //  tfsLcNoDisplay: [this.gfilterDS.tfsLcNoDisplay || ''], //for display purpose only
      tfsLcNoOptions: [this.gfilterDS.tfsLcNoOptions || 'SW'],

      ctrySysSeq: [this.gfilterDS.ctrySysSeq || ''],
      ctryNameDisplay: [this.gfilterDS.ctryNameDisplay || ''],
      ctryName: [this.gfilterDS.ctryName || 'DCR_SYS_SEQ'],

      beneHOctrySysSeq: [this.gfilterDS.beneHOctrySysSeq || ''],
      beneHOctryNameDisplay: [this.gfilterDS.beneHOctryNameDisplay || ''],
      beneHOctryName: [this.gfilterDS.beneHOctryName || 'CTRY_SYS_SEQ'],

      dcrRegionName: [this.gfilterDS.dcrRegionName || 'REGN_SYS_SEQ'],
      dcrRegionValue: [this.gfilterDS.dcrRegionValue || -1],
      dcrRegionDisplay: [this.gfilterDS.dcrRegionDisplay || ''], //for display purpose only
      dcrRegionOptions: [this.gfilterDS.dcrRegionOptions || 'SW'],

      icrRegionName: [this.gfilterDS.icrRegionName || 'REGN_SYS_SEQ'],
      icrRegionValue: [this.gfilterDS.icrRegionValue || -1],
      icrRegionDisplay: [this.gfilterDS.icrRegionDisplay || ''], //for display purpose only
      icrRegionOptions: [this.gfilterDS.icrRegionOptions || 'SW'],

      siteName: [this.gfilterDS.siteName || 'SITE_SYS_SEQ'],
      siteValue: [this.gfilterDS.siteValue || -1],
      siteDisplay: [this.gfilterDS.siteDisplay || ''], //for display purpose only
      siteOptions: [this.gfilterDS.siteOptions || 'SW'],

      sectorName: [this.gfilterDS.sectorName || 'SCTR_SYS_SEQ'],
      sectorValue: [this.gfilterDS.sectorValue || -1],
      sectorDisplay: [this.gfilterDS.sectorDisplay || ''], //for display purpose only
      sectorOptions: [this.gfilterDS.sectorOptions || 'SW'],

      counterpartyName: [this.gfilterDS.counterpartyName || 'CB_SYS_SEQ'],
      counterpartyValue: [this.gfilterDS.counterpartyValue || -1],
      counterpartyDisplay: [this.gfilterDS.counterpartyDisplay || ''], //for display purpose only
      counterpartyOptions: [this.gfilterDS.counterpartyOptions || 'SW'],

      customerName: [this.gfilterDS.customerName || 'CB_SYS_SEQ'],
      customerValue: [this.gfilterDS.customerValue || -1],
      customerDisplay: [this.gfilterDS.customerDisplay || ''], //for display purpose only
      customerOptions: [this.gfilterDS.customerOptions || 'SW'],

      productName: [this.gfilterDS.productName || 'PRD_SYS_SEQ'],
      productValue: [this.gfilterDS.productValue || -1],
      productDisplay: [this.gfilterDS.productDisplay || ''], //for display purpose only
      productOptions: [this.gfilterDS.productOptions || 'SW'],

      valuedateName: [this.gfilterDS.valuedateName || 'VALUE_DATE'],
      valuedateValue1: [this.gfilterDS.valuedateValue1 || ''],
      valuedateValue2: [this.gfilterDS.valuedateValue2 || ''],
      valuedateOptions: [this.gfilterDS.dateOptions || 'ET'],

      productTypeName: [this.gfilterDS.productTypeName || 'PRODTYPE_SYS_SEQ'],
      productTypeValue: [this.gfilterDS.productTypeValue || -1],
      productTypeDisplay: [this.gfilterDS.productTypeDisplay || ''], //for display purpose only
      productTypeOptions: [this.gfilterDS.productTypeOptions || 'SW'],

      transactionTypeName: [this.gfilterDS.transactionTypeName || 'IS_FUNDED'],
      transactionType: [this.gfilterDS.transactionType || '3'],

      lastShipmentdateName: [
        this.gfilterDS.lastShipmentdateName || 'LAST_SHIP_DATE'
      ],
      lastShipmentdateValue1: [this.gfilterDS.lastShipmentdateValue1 || ''],
      lastShipmentdateValue2: [this.gfilterDS.lastShipmentdateValue2 || ''],
      lastShipmentdateOptions: [this.gfilterDS.lastShipmentdateOptions || 'ET'],

      counterpartyTypeName: [
        this.gfilterDS.counterpartyTypeName || 'CPTYPE_SYS_SEQ'
      ],
      counterpartyTypeValue: [this.gfilterDS.counterpartyTypeValue || -1],
      counterpartyTypeDisplay: [this.gfilterDS.counterpartyTypeDisplay || ''], //for display purpose only
      counterpartyTypeOptions: [this.gfilterDS.counterpartyTypeOptions || 'SW'],

      exposuredateName: [this.gfilterDS.exposuredateName || 'ST_DATE'],
      exposuredateValue1: [this.gfilterDS.exposuredateValue1 || ''],
      exposuredateValue2: [this.gfilterDS.exposuredateValue2 || ''],
      exposuredateOptions: [this.gfilterDS.exposuredateOptions || 'ET'],

      maturitydateName: [this.gfilterDS.maturitydateName || 'MAT_DATE'],
      maturitydateValue1: [this.gfilterDS.maturitydateValue1 || ''],
      maturitydateValue2: [this.gfilterDS.maturitydateValue2 || ''],
      maturitydateOptions: [this.gfilterDS.maturitydateOptions || 'ET'],

      currencyName: [this.gfilterDS.currencyName || 'CCY_SYS_SEQ'],
      currencyValue: [this.gfilterDS.currencyValue || -1],
      currencyDisplay: [this.gfilterDS.currencyDisplay || ''], //for display purpose only
      currencyOptions: [this.gfilterDS.currencyOptions || 'SW'],

      amountName: [this.gfilterDS.amountName || 'AMOUNT'],
      amountValue1: [this.gfilterDS.amountValue1 || ''],
      amountValue2: [this.gfilterDS.amountValue2 || ''],
      amountOptions: [this.gfilterDS.amountOptions || 'BW'],

      dcrexposureName: [this.gfilterDS.dcrexposureName || 'NET_EXP'],
      dcrexposureValue1: [this.gfilterDS.dcrexposureValue1 || ''],
      dcrexposureValue2: [this.gfilterDS.dcrexposureValue2 || ''],
      dcrexposureOptions: [this.gfilterDS.dcrexposureOptions || 'BW'],

      counterpartyexposureName: [
        this.gfilterDS.counterpartyexposureName || 'NET_EXP'
      ],
      counterpartyexposureValue1: [
        this.gfilterDS.counterpartyexposureValue1 || ''
      ],
      counterpartyexposureValue2: [
        this.gfilterDS.counterpartyexposureValue2 || ''
      ],
      counterpartyexposureOptions: [
        this.gfilterDS.counterpartyexposureOptions || 'BW'
      ],

      icrexposureName: [this.gfilterDS.icrexposureName || 'NET_EXP'],
      icrexposureValue1: [this.gfilterDS.icrexposureValue1 || ''],
      icrexposureValue2: [this.gfilterDS.icrexposureValue2 || ''],
      icrexposureOptions: [this.gfilterDS.icrexposureOptionss || 'BW'],

      totalmarginName: [this.gfilterDS.totalmarginName || ''],
      totalmarginValue1: [this.gfilterDS.totalmarginValue1 || ''],
      totalmarginValue2: [this.gfilterDS.totalmarginValue2 || ''],
      totalmarginOptions: [this.gfilterDS.totalmarginOptions || 'BW'],

      maturityscheduleCreated: [this.gfilterDS.maturityscheduleCreated || '1'],

      collateralTypeName: [
        this.gfilterDS.collateralTypeName || 'TRX_COLL_SYS_SEQ'
      ],
      collateralTypeValue: [this.gfilterDS.collateralTypeValue || -1],
      collateralTypeDisplay: [this.gfilterDS.collateralTypeDisplay || ''], //for display purpose only
      collateralTypeOptions: [this.gfilterDS.collateralTypeOptions || 'SW'],

      reservationRequiredName: [
        this.gfilterDS.reservationRequiredName || 'IS_BID_DEAL'
      ],
      reservationRequired: [this.gfilterDS.reservationRequired || 3],

      autoRenewal: [this.gfilterDS.autoRenewal || 3],

      beneficiaryName: [this.gfilterDS.beneficiaryName || 'BENE_SYS_SEQ'],
      beneficiaryValue: [this.gfilterDS.beneficiaryValue || -1],
      beneficiaryDisplay: [this.gfilterDS.beneficiaryDisplay || ''], //for display purpose only
      beneficiaryOptions: [this.gfilterDS.beneficiaryOptions || 'SW'],

      reportTypeDisplay: [this.gfilterDS.reportTypeDisplay || 1],
      reportType: [this.gfilterDS.reportType || 1],

      rptSysSeq: [this.gfilterDS.rptSysSeq || 18],
      tblId: [this.gfilterDS.tblId || 2010],

      reportOutputdisplay: [this.gfilterDS.reportOutputdisplay || 2],
      reportOutput: [this.gfilterDS.reportOutput || 2],

      statusName: [this.gfilterDS.statusName || 'SEC_STATUS'],
      statusValue: [this.gfilterDS.statusValue || ''],

      fileName: [this.gfilterDS.fileName || '', Validators.required]
    });
  };

  ShowLookupDcr = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['dcrRegionDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupIcr = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['icrRegionDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupSite = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['siteDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupSector = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['sectorDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupcp = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['counterpartyDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupcust = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['customerDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupproduct = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['productDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupproductType = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['productTypeDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  getTrxType = () => {
    return [
      { id: '3', val: 'All' },
      { id: '1', val: 'Funded' },
      { id: '2', val: 'Unfunded' }
    ];
  };

  ShowLookupcpType = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['counterpartyTypeDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupccy = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['currencyDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  getmaturityscheduleCreatedlist = () => {
    return [
      { id: '1', val: 'All' },
      { id: '2', val: 'No' },
      { id: '3', val: 'Yes' }
    ];
  };

  ShowLookupcollateralType = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['collateralTypeDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupbeneficiary = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gfilterForm.controls['beneficiaryDisplay'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  setDBfieldName() {
    if (this.gfilterForm.controls['ctrySysSeq'].value) {
      this.gfilterForm.controls['ctrySysSeq'].setValue(
        this.gfilterForm.controls['ctrySysSeq'].value.toString()
      );
    }
    if (this.gfilterForm.controls['beneHOctrySysSeq'].value) {
      this.gfilterForm.controls['beneHOctrySysSeq'].setValue(
        this.gfilterForm.controls['beneHOctrySysSeq'].value.toString()
      );
    }

    super.setDBfieldName();
  }

  viewGeneratedReport() {
    let reportGridPram = {
      userSysSeq: this.usersysseq,
      rptSysSeq: this.gfilterForm.controls['rptSysSeq'].value
    };

    this.store.dispatch<any>(
      this.commonActions.setInputData('reportGridPram', reportGridPram)
    );

    // this.store.dispatch<any>(
    //   this.commonActions.setInputData(
    //     'viewReportGridURL',
    //     '/report/type/grid'
    //   )
    // );

    super.viewGeneratedReport();
  }

  create() {
    this.statuslistID.nativeElement.selectedIndex = -1;
    super.create();
  }
}
