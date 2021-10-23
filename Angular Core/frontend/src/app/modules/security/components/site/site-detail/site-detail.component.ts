import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { Site } from '../site';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { CityPlaceLookupComponent } from 'app/modules/setup/components/city-place/city-place-lookup/city-place-lookup.component';
import { LegalentityLookupComponent } from 'app/modules/setup/components/legalentity/legalentity-lookup/legalentity-lookup.component';
import { PolicyLookupComponent } from '../../policy/policy-lookup/policy-lookup.component';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import {
  FormBuilder,
  Validators,
  FormControl,
  FormGroup
} from '@angular/forms';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { DxDataGridComponent } from 'devextreme-angular';
import { AccordianItemComponent } from 'app/modules/common/components/accordian-item/accordian-item.component';
@Component({
  selector: 'corr-site-detail',
  templateUrl: './site-detail.component-rx.html',
  styleUrls: []
})
export class SiteDetailComponent extends DetailComponent<Site>
  implements OnInit, OnDestroy {
  @select(['userData', 'userDetailData']) userData$;
  @select(['common', 'isNewRecord']) isNewRecord$;
  isIndividual: boolean;
  id: number;
  actAsFlag: boolean;
  gridControllingUnitDS: any;
  actAsList: any;
  selectindex = '0'; //accordian variable
  isShowAccordianItem: boolean = false;
  isHidden = true; // accordian variable
  isExpand = false; // accordian variable
  isMultiple = false; // accordian variable
  isCollapsible = false; // accordian variable
  boolOffice = false; // accordian variable
  showAccordian = false; // accordian variable
  lookupControlsMAp = {};
  ctryTargetControls: any;
  ctryTargetFields: any;
  cpTargetControls: any;
  cpTargetFields: any;
  siteTypeList: any;
  showSiteMoreDetails: boolean;
  leTargetControls: any;
  leTargetFields: any;
  policyTargetControls: any;
  policyTargetFields: any;
  ucrTargetControls: any;
  ucrTargetFields: any;
  ctrprtyTargetControls: any;
  ctrprtyTargetFields: any;
  slectLeError: boolean;
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  textModeValue = 'ALPHA';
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
    this.gObjName = 'Site';
    this.isNewRecord$.subscribe(data => {
      if (data) {
        this.hideAccordians();
        this.createBubbleBar();
      } else {
        this.showAccordians();
      }
    });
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
    //work for accordian
    this.showAccordians();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };
  ngAfterViewInit(): void {
    // debugger;
    //work for accordian

    this.createBubbleBar();
  }
  ngOnInit() {
    this.showSiteMoreDetails = false;
    this.isIndividual = true;
    this.actAsFlag = false;

    this.ctryTargetControls =
      'ctrySysSeq,ctryCode,ctryName, cuSysSeq, cuCode, cuName';
    this.ctryTargetFields =
      'sysSeq, ctryCode, ctryName, cuSysSeq, cuCode, cuName';
    this.lookupControlsMAp['CtryLookup'] = [
      this.ctryTargetControls,
      this.ctryTargetFields
    ];

    this.cpTargetControls = 'cpSysSeq,cpCode,cpName,province';
    this.cpTargetFields = 'sysSeq,cpCode,cpName,province';
    this.lookupControlsMAp['CityPlaceLookup'] = [
      this.cpTargetControls,
      this.cpTargetFields
    ];

    this.leTargetControls = 'leSysSeq,leCode,leName, cuCode, cuName';
    this.leTargetFields = 'sysSeq, leCode, leName, cuCode, cuName';
    this.lookupControlsMAp['leLookup'] = [
      this.leTargetControls,
      this.leTargetFields
    ];

    this.policyTargetControls = 'policySysSeq, policyName';
    this.policyTargetFields = 'sysSeq, policyName';
    this.lookupControlsMAp['policyLookup'] = [
      this.policyTargetControls,
      this.policyTargetFields
    ];

    this.ctrprtyTargetControls =
      'siteSysSeq,siteCode,siteName,siteActAsN,SubsdryName,customerGroup,ctryCode,ctryName,cuCode,cuName';
    this.ctrprtyTargetFields =
      'sysSeq,cbcode,cbname,cpActAs,subsdryOf,custgrpName,ctryCode,ctryName,cuCode,cuName';
    this.lookupControlsMAp['ctrprtyLookup'] = [
      this.ctrprtyTargetControls,
      this.ctrprtyTargetFields
    ];

    this.lookupComponents = [
      new ComponentItem('CtryLookup', CountryLookupComponent, {
        additionalUrl: '/lookupctryle',
        lookupUrl: '/country',
        targetControls: this.ctryTargetControls,
        targetFields: this.ctryTargetFields
      }),
      new ComponentItem('CityPlaceLookup', CityPlaceLookupComponent, {
        lookupUrl: '/cityplace',
        targetControls: this.cpTargetControls,
        targetFields: this.cpTargetFields
      }),
      new ComponentItem('leLookup', LegalentityLookupComponent, {
        lookupUrl: '/legalentity',
        targetControls: this.leTargetControls,
        targetFields: this.leTargetFields
      }),
      new ComponentItem('policyLookup', PolicyLookupComponent, {
        lookupUrl: '/policy',
        targetControls: this.policyTargetControls,
        targetFields: this.policyTargetFields
      }),
      new ComponentItem('ctrprtyLookup', CounterpartyLookupComponent, {
        additionalUrl: '/lookupcpctryle',
        lookupUrl: '/counterparty',
        targetControls: this.ctrprtyTargetControls,
        targetFields: this.ctrprtyTargetFields
      })
    ];

    this.gDetailDS.siteType = 0;
    this.gDetailDS.siteActAsN = 0;
    this.actAsList = this.getActAs();
    this.siteTypeList = this.getSiteType();
    this.initializeDataSet();
    this.getDetail();
  }

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      siteCode: [
        this.gDetailDS.siteCode || '',
        [
          Validators.required,
          Validators.maxLength(16),
          Validators.pattern(this.regExpressions.alphaPattern)
        ]
      ],
      siteName: [
        this.gDetailDS.siteName || '',
        [Validators.maxLength(35), Validators.required]
      ],
      interfaceCode: [this.gDetailDS.interfaceCode || ''],
      parentSysSeq: [this.gDetailDS.parentSysSeq || ''],
      siteType: [this.gDetailDS.siteType || 0],
      siteSysSeq: [this.gDetailDS.siteSysSeq || 0],
      ctrySysSeq: [this.gDetailDS.ctrySysSeq || ''],
      ctryCode: [this.gDetailDS.ctryCode || '', Validators.required],
      ctryName: [this.gDetailDS.ctryName || ''],
      cpSysSeq: [this.gDetailDS.cpSysSeq || ''],
      cpCode: [this.gDetailDS.cpCode || ''],
      cpName: [this.gDetailDS.cpName || ''],
      province: [this.gDetailDS.province],
      leSysSeq: [this.gDetailDS.leSysSeq || ''], // Validators.required],
      leCode: [this.gDetailDS.leCode || '', Validators.required],
      leName: [this.gDetailDS.leName || ''],
      cuCode: [this.gDetailDS.cuCode || ''],
      cuName: [this.gDetailDS.cuName || ''],
      cuSysSeq: [this.gDetailDS.cuSysSeq || ''],
      policySysSeq: [this.gDetailDS.policySysSeq || ''],
      policyName: [this.gDetailDS.policyName || '', Validators.required],
      address: [this.gDetailDS.address || '', Validators.maxLength(150)],
      branchCode: [this.gDetailDS.branchCode || ''],
      branchName: [this.gDetailDS.branchName || ''],
      postalCode: [this.gDetailDS.postalCode || ''],
      phone1: [this.gDetailDS.phone1 || ''],
      phone2: [this.gDetailDS.phone2 || ''],
      fax: [this.gDetailDS.fax || ''],
      swiftCode: [this.gDetailDS.swiftCode || ''],
      chips: [this.gDetailDS.chips || ''],
      telex: [this.gDetailDS.telex || ''],
      email: [
        this.gDetailDS.email || '',
        Validators.pattern(this.regExpressions.emailFormat)
      ],
      bizDate: [this.gDetailDS.bizDate || ''],
      logo: [this.gDetailDS.logo || ''],
      rptdir: [this.gDetailDS.rptdir || ''],
      stp: [this.gDetailDS.stp || 0],
      cntc_prsn: [this.gDetailDS.cntc_prsn || ''],
      gid: [this.gDetailDS.gid || ''],
      isGen: [this.gDetailDS.isGen || 0],
      loginSiteId: [this.gDetailDS.loginSiteId || '', Validators.required],
      transCnt: [this.gDetailDS.transCnt || ''],
      siteActAsN: [this.gDetailDS.siteActAsN || 0],
      SubsdryCode: [this.gDetailDS.SubsdryCode || ''],
      customerGroup: [this.gDetailDS.customerGroup || ''],
      SubsdryName: [this.gDetailDS.SubsdryName || ''],
      isUsageofLimit: [this.gDetailDS.isUsageofLimit || 0],
      bnsSubsid: [this.gDetailDS.bnsSubsid || 0],
      oldCtrySysseq: [this.gDetailDS.oldCtrySysseq || ''],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      status: [this.gDetailDS.status || ''],

      versionNo: [this.gDetailDS.versionNo || 0]
    });
  };

  onSubmit(e) {
    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;

      this.gDetailDS.bnsSubsid = this.gDetailDS.bnsSubsid ? 1 : 0;
      this.gDetailDS.isUsageofLimit = this.gDetailDS.isUsageofLimit ? 1 : 0;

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

        this.gDetailDS.bnsSubsid = this.gDetailDS.bnsSubsid ? 1 : 0;
        this.gDetailDS.isUsageofLimit = this.gDetailDS.isUsageofLimit ? 1 : 0;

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

        this.gDetailDS.bnsSubsid = this.gDetailDS.bnsSubsid ? 1 : 0;
        this.gDetailDS.isUsageofLimit = this.gDetailDS.isUsageofLimit ? 1 : 0;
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

  localCreate = () => {
    this.gridControllingUnitDS = null;
    this.create();
  };
  getActAs = (): any => {
    return [
      { id: 0, val: 'Booking Branch' },
      { id: 1, val: 'Head Office' }
    ];
  };

  getSiteType = (): any => {
    return [
      { id: 0, val: 'Individual' },
      { id: 1, val: 'Counter Party' }
    ];
  };

  siteSelection(e) {
    if (e.value === 0) {
      this.showSiteMoreDetails = false;
      this.isIndividual = true;
      this.gDetailForm.controls['ctryCode'].setValue('');
      this.gDetailForm.controls['ctryName'].setValue('');
    } else {
      this.showSiteMoreDetails = true;
      this.isIndividual = false;
      this.gDetailForm.controls['ctryCode'].setValue('');
      this.gDetailForm.controls['ctryName'].setValue('');
    }
  }

  actAsSelection(e) {
    if (e.value === 1) {
      this.actAsFlag = false;
    } else if (e.value === 0) {
      this.actAsFlag = true;
    } else {
      this.actAsFlag = false;
    }
  }
  showAutolookup = (lookupId: string, e) => {
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e
    );
    if (lookupId === 'legalentity') {
      this.gDetailForm.controls['cuCode'].setValue('');
      this.gDetailForm.controls['cuName'].setValue('');
      this.gDetailForm.controls['cuSysSeq'].setValue('');
    }
    if (lookupId === 'country') {
      this.gDetailForm.controls['cpCode'].setValue('');
      this.gDetailForm.controls['cpName'].setValue('');
    }
  };

  showAutolookupCountry = (lookupId: string, e) => {
    this.slectLeError = false;
    if (this.gDetailForm.controls['leSysSeq'].value === '') {
      ////commentRemoved
      this.slectLeError = true;
      return;
    }

    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupArgs: {
        legalEntitySysSeq: this.gDetailForm.controls['leSysSeq'].value
      },
      lookupUrl: lookupId
    };

    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e,
      '/lookupctryle'
    );
  };

  showAutolookupCp = (lookupId: string, e) => {
    if (this.gDetailForm.controls['ctrySysSeq'].value === '') {
      alert('Please select country first.');
      return;
    }

    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupArgs: { ctrySysSeq: this.gDetailForm.controls['ctrySysSeq'].value },
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e
    );
  };

  // Lookup methods starts from here
  ShowLookupCountry = (lookupId: string) => {
    /** setting the value to property of lookupArgs */
    // this.store.getState().common.csLookupObject.lookupArgs = {
    //   searchedText: this.gDetailForm.controls['ctryName'].value
    // };

    // /** calling the lookup with the given lookupArgs */
    // this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
    // this.gDetailForm.controls['cpCode'].setValue('');
    // this.gDetailForm.controls['cpName'].setValue('');

    this.slectLeError = false;
    if (this.gDetailForm.controls['leSysSeq'].value === '') {
      // ////commentRemoved
      this.slectLeError = true;
      return;
    }
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      legalEntitySysSeq: this.gDetailForm.controls['leSysSeq'].value,
      searchedText: this.gDetailForm.controls['ctryCode'].value

      // ctrySysSeq: this.gDetailForm.controls['ctrySysSeq'].value,
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /** CP stands for cityPlace */
  ShowLookupCP = (lookupId: string) => {
    /** cityplace has relation with country, checking ctrySysSeq exist or not */
    if (this.gDetailDS.ctrySysSeq === null) {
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

  ShowLookupCounterParty = (lookupId: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['siteName'].value,
      legalEntitySysSeq: this.gDetailDS.leSysSeq
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupPolicy = (lookupId: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['policyName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  /** LE stands for Legal Entity */
  ShowLookupLegalEntity = (lookupId: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['leCode'].value
    };

    /** clear country and controlling Unit fields */
    this.gDetailForm.controls['cuCode'].setValue('');
    this.gDetailForm.controls['cuName'].setValue('');
    this.gDetailForm.controls['cuSysSeq'].setValue('');

    this.gDetailForm.controls['ctrySysSeq'].setValue('');
    this.gDetailForm.controls['ctryCode'].setValue('');
    this.gDetailForm.controls['ctryName'].setValue('');

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  // Lookup methods end here

  setBnsSubid = (e): void => {
    this.gDetailDS.bnsSubsid = e.value ? 1 : 0;
  };

  setIsUsageofLimit = (e): void => {
    this.gDetailDS.isUsageofLimit = e.value ? 1 : 0;
  };

  create = () => {
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    this.gDetailDS = new Object() as Site;
    this.initializeDataSet();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));

    this.userData$.subscribe(data => {
      this.gDetailForm.controls['leSysSeq'].setValue(data.leSysSeq);
      this.gDetailForm.controls['leCode'].setValue(data.leCode);
      this.gDetailForm.controls['leName'].setValue(data.leName);
      this.gDetailDS.leSysSeq = data.leSysSeq;
    });
  };

  getDetail = () => {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    const { sysSeq } = this.store.getState().common.inputData;
    if (this.store.getState().common.inputData.sysSeq !== 0) {
      this.store.dispatch<any>(this.commonActions.getDetail(this.constructor));
    } else {
      this.create();
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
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
