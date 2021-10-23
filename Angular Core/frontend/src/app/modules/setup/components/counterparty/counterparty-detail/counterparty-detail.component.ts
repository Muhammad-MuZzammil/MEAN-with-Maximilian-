import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild,
  AfterViewInit,
  ViewChildren,
  QueryList
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { CounterParty } from '../counterparty';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CityPlaceLookupComponent } from '../../city-place/city-place-lookup/city-place-lookup.component';
import { CounterpartyTypeLookupComponent } from '../../counterparty-type/counterparty-type-lookup/counterparty-type-lookup.component';
import { CustomerGroupLookupComponent } from '../../customer-group/customer-group-lookup/customer-group-lookup.component';
import { CounterpartyTierLookupComponent } from '../../counterparty-tier/counterparty-tier-lookup/counterparty-tier-lookup.component';
import { UserLookupComponent } from 'app/modules/security/components/user/user-lookup/user-lookup.component';
import { CounterpartyLookupComponent } from '../counterparty-lookup/counterparty-lookup.component';
import { UcrLookupComponent } from '../../ucr/ucr-lookup/ucr-lookup.component';
import { FacilityAgreementLookupComponent } from 'app/modules/limits/component/agreementLimit/facility-agreement-lookup/facility-agreement-lookup.component';
import ArrayStore from 'devextreme/data/array_store';
import { FormBuilder, Validators, FormControl } from '@angular/forms';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { DatePipe } from '@angular/common';
import value from '*.json';
import { DxDataGridComponent } from 'devextreme-angular';
import { AccordianItemComponent } from '../../../../common/components/accordian-item/accordian-item.component';
import { AccordianComponent } from '../../../../common/components/accordian/accordian.component';
@Component({
  selector: 'corr-counterparty-detail',
  templateUrl: './counterparty-detail.component-rx.html',
  styleUrls: [],
  providers: [DatePipe]
})
export class CounterpartyDetailComponent extends DetailComponent<CounterParty>
  implements OnInit, AfterViewInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  @select(['common', 'isNewRecord']) isNewRecord$;
  @select(['common', 'csDetailData']) csDetaildata$;
  @ViewChild('dxDGCU') dataGridCU: DxDataGridComponent;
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
  minDate = new Date();

  isShowAccordianItem: boolean = false;
  id: number;
  cpActAsList: any;
  cuGridToggle = true;
  isFacltyAgrmt: boolean;
  distibutionList: any;
  riskTypeList: any;
  ctryTargetControls: any;
  ctryTargetFields: any;
  cpTargetControls: any;
  cpTargetFields: any;
  cptTargetControls: any;
  cptTargetFields: any;
  cgTargetControls: any;
  cgTargetFields: any;
  cptierTargetControls: any;
  cptierTargetFields: any;
  ctrprtyTargetFields: any;
  ctrprtyTargetControls: any;
  userTargetControls: any;
  userTargetFields: any;
  user1TargetControls: any;
  user1TargetFields: any;
  ucrTargetControls: any;
  ucrTargetFields: any;
  lookupControlsMAp = {};
  count = 0;
  testCbTierCode;
  ctrprty1TargetFields: any;
  ctrprty1TargetControls: any;
  facilityAgreementTargetControls: any;
  facilityAgreementTargetFields: any;
  gridControllingUnitDS: any;
  ShowHideRelMgr: any;
  cpActAsShowHideLookups: boolean;
  isDistReqShowHideLookups = false;
  ShowHideLookupBranchCode: any;
  readonlycpActAs: any;
  readonlyisDistReq: any;
  issubsdryOf: any;
  hideOrShowCuGrid: boolean;
  textModeValue = 'ALPHA';
  bubbleList = [];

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
*@param {DatePipe} Formats a date value according to locale rules.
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
    private formBuilder: FormBuilder,
    public acc: AccordianComponent,
    private datePipe: DatePipe
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.gObjName = 'Cptype';
    this.obsLookupResultSet = this.lookupResultSet$.subscribe(data => {
      if (data === 'lookupResultSet' || data === undefined) {
        return;
      }

      this.isNewRecord$.subscribe(data => {
        if (data) {
          this.hideAccordians();
          this.createBubbleBar();
        } else {
          this.showAccordians();
        }
      });
      this.gDetailDS = this.UpdateDataSet(this.gDetailDS, data);
      this.initializeDataSet();
      this.setConditionalEqtyPrcntReadOnly();
    });
  }

  ngAfterViewInit() {
    console.log('Detail ngAfterViewInit');
    // this.accordians.changes.subscribe((accorianItemsArr)=>{

    this.createBubbleBar();
    //   if(accorianItemsArr.length > 0){
    //     this.acc.accordianItemObj = accorianItemsArr
    //     this.acc.parentAccordian = 2
    //     this.acc.selectedIndex = '0'
    //     this.acc.multiple = true
    //     this.acc.collapsible = true

    //   }

    // })
    // For accordian
    // this.store.dispatch(this.commonActions.emitAccordianItemArr('accordiansArr',this.accordians))
    // this.store.dispatch(this.commonActions.emitAccordianItem('accordianItemArr', this.accordians))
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
  // For accordian

  btnClicked() {
    this.dataGridCU.instance.refresh();
    // this.boolOffice = !this.boolOffice;
  }
  // For accordian

  showHideAccordian() {
    this.dataGridCU.instance.refresh();

    // this.showAccordian = !this.showAccordian
    // this.isHidden = !this.isHidden
    // this.isExpand = !this.isExpand
    // this.acc.openInitialAccordian();
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of Counterparty-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */
  ngOnInit() {
    // this.setBubbleList(4, 0);
    this.ShowHideRelMgr = true;
    this.ctryTargetControls = 'ctrySysSeq,ctryCode,ctryName,ctryRiskType';
    this.ctryTargetFields = 'sysSeq, ctryCode, ctryName,ctryRiskType';
    this.lookupControlsMAp['CtryLookup'] = [
      this.ctryTargetControls,
      this.ctryTargetFields
    ];

    this.cpTargetControls = 'cpSysSeq,cpCode,cpName';
    this.cpTargetFields = 'sysSeq, cpCode, cpName';
    this.lookupControlsMAp['CpLookup'] = [
      this.cpTargetControls,
      this.cpTargetFields
    ];

    this.cptTargetControls = 'cptSysSeq, cptypeName';
    this.cptTargetFields = 'sysSeq, cptypeName';

    this.lookupControlsMAp['CptypeLookup'] = [
      this.cptTargetControls,
      this.cptTargetFields
    ];

    this.cgTargetControls = 'custgrpSysSeq,custgrpName';
    this.cgTargetFields = 'sysSeq,customerGroupName';
    this.lookupControlsMAp['CgtypeLookup'] = [
      this.cgTargetControls,
      this.cgTargetFields
    ];

    this.cptierTargetControls = 'cbtierSysSeq,cbtierCode,cbtierName';
    this.cptierTargetFields = 'sysSeq,cptierCode,cptierName';
    this.lookupControlsMAp['CptierLookup'] = [
      this.cptierTargetControls,
      this.cptierTargetFields
    ];

    this.userTargetControls = 'relatinshpMgr,relatinshpMgrName';
    this.userTargetFields = 'sysSeq,name';
    this.lookupControlsMAp['userLookup'] = [
      this.userTargetControls,
      this.userTargetFields
    ];
    this.ctrprtyTargetControls =
      'prntCbSysSeq,branchName,branchCode,prntCtryRskType,prntCtryCode,prntCtryName,prntCpCode,prntCpName,eqtyPrcnt,custgrpSysSeq,custgrpName,cbtierSysSeq,cbtierCode,cbtierName,isGntr,isInsurer,cptSysSeq,cptypeName,ucrDescr,cpActActAs,ucrSysSeq,ucrbRewDte';
    this.ctrprtyTargetFields =
      'sysSeq,cbname,cbcode,ctryRiskType,ctryCode,ctryName,cpCode,cpName,eqtyPrcnt,custgrpSysSeq,custgrpName,cbtierSysSeq,cbtierCode,cbtierName,isGntr,isInsurer,cptSysSeq,cptypeName,ucrDescr,cpActActAs,ucrSysSeq,ucrbRewDte';
    this.lookupControlsMAp['ctrprtyLookup'] = [
      this.ctrprtyTargetControls,
      this.ctrprtyTargetFields
    ];

    this.ctrprty1TargetControls =
      'prntCbSysSeq,subsdryOf,prntCtryRskType,prntCtryCode,prntCtryName,prntCpCode,prntCpName,isGntr,isInsurer,eqtyPrcnt,cpActActAs';
    this.ctrprty1TargetFields =
      'sysSeq,cbname,ctryRiskType,ctryCode,ctryName,cpCode,cpName,isGntr,isInsurer,eqtyPrcnt,cpActActAs';
    this.lookupControlsMAp['ctrprtyLookup1'] = [
      this.ctrprty1TargetControls,
      this.ctrprty1TargetFields
    ];

    this.user1TargetControls = 'contctPersn,cntctPersonName';
    this.user1TargetFields = 'sysSeq,name';
    this.lookupControlsMAp['user1Lookup'] = [
      this.user1TargetControls,
      this.user1TargetFields
    ];

    this.ucrTargetControls = 'ucrSysSeq,ucrDescr';
    this.ucrTargetFields = 'sysSeq,ucrDescr';
    this.lookupControlsMAp['ucrLookup'] = [
      this.ucrTargetControls,
      this.ucrTargetFields
    ];

    this.facilityAgreementTargetFields = 'sysSeq,agreementCode,agreementName';
    this.facilityAgreementTargetControls = 'agrmtSysSeq,agrmtCode,agrmtName';
    this.lookupControlsMAp['facilityAgreementLookup'] = [
      this.facilityAgreementTargetControls,
      this.facilityAgreementTargetFields
    ];

    this.isFacltyAgrmt = true;

    this.lookupComponents = [
      new ComponentItem(
        'facilityAgreementLookup',
        FacilityAgreementLookupComponent,
        {
          additionalUrl: '/grid',
          lookupUrl: '/agreementlimit',
          targetControls: this.facilityAgreementTargetControls,
          targetFields: this.facilityAgreementTargetFields
        }
      ),
      /** Country */
      new ComponentItem('CtryLookup', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: this.ctryTargetControls,
        targetFields: this.ctryTargetFields
      }),
      /** CityPlace */
      new ComponentItem('CpLookup', CityPlaceLookupComponent, {
        lookupUrl: '/cityplace',
        targetControls: this.cpTargetControls,
        targetFields: this.cpTargetFields
      }),
      /** Counter Party Type */
      new ComponentItem('CptypeLookup', CounterpartyTypeLookupComponent, {
        lookupUrl: '/counterpartytype',
        targetControls: this.cptTargetControls,
        targetFields: this.cptTargetFields
      }),
      /** Customer Group */
      new ComponentItem('CgtypeLookup', CustomerGroupLookupComponent, {
        lookupUrl: '/customergroup',
        targetControls: this.cgTargetControls,
        targetFields: this.cgTargetFields
      }),
      /** party tier */
      new ComponentItem('CptierLookup', CounterpartyTierLookupComponent, {
        lookupUrl: '/counterpartytier',
        targetControls: this.cptierTargetControls,
        targetFields: this.cptierTargetFields
      }),
      /** relation manager */
      new ComponentItem('userLookup', UserLookupComponent, {
        lookupUrl: '/user',
        targetControls: this.userTargetControls,
        targetFields: this.userTargetFields
      }),
      /** account manager */
      new ComponentItem('user1Lookup', UserLookupComponent, {
        lookupUrl: '/user',
        targetControls: this.user1TargetControls,
        targetFields: this.user1TargetFields
      }),
      /** Branch of code */
      new ComponentItem('ctrprtyLookup', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.ctrprtyTargetControls,
        targetFields: this.ctrprtyTargetFields
      }),
      /** Risk rating ig */
      new ComponentItem('ucrLookup', UcrLookupComponent, {
        lookupUrl: '/ucr',
        targetControls: this.ucrTargetControls,
        targetFields: this.ucrTargetFields
      }),
      /** Subsidiary */
      new ComponentItem('ctrprtyLookup1', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.ctrprty1TargetControls,
        targetFields: this.ctrprty1TargetFields
      })
    ];

    this.ControllingUnitGridDataSource();

    this.isNewRecord$.subscribe(newRecord => {
      if (newRecord) {
        this.ShowHideLookupBranchCode = false;
        this.cpActAsShowHideLookups = true;
      }
    });

    this.getDetail();
    this.initializeDataSet();

    this.cpActAsList = this.getActAs();
    this.distibutionList = this.getDistribution();
    this.riskTypeList = this.getRiskType();

    this.setConditionalVisibilityRelMgr();

    this.csDetaildata$.subscribe(dataoriginal => {
      // this.boolOffice = false;

      const detaildata = dataoriginal[dataoriginal.length - 1];
      if (
        detaildata &&
        detaildata.sysSeq &&
        (detaildata.cpActAs !== null || detaildata.cpActAs !== undefined)
      ) {
        console.log(detaildata.cpActAs, 'ISBRANCH');
        if (detaildata.cpActAs === 1) {
          // this.boolOffice = true;
          this.ShowHideLookupBranchCode = true;
          this.cpActAsShowHideLookups = false;
        } else {
          // this.boolOffice = false;

          this.ShowHideLookupBranchCode = false;
          this.cpActAsShowHideLookups = true;
        }

        if (detaildata.isDistReq === 1) {
          this.isDistReqShowHideLookups = true;
          this.readonlyisDistReq = false;
        }

        this.gDetailDS = detaildata;
        this.testCbTierCode = detaildata.cbtierCode;
        let x = { ...this.gDetailDS };

        // this.initializeDataSet();
        setTimeout(() => {
          this.gDetailDS = x;
          // console.log(x,"X");
          // this.testCbTierCode = detaildata.cbtierCode;
          this.initializeDataSet();
        }, 0);
      }
    });
    // const cpActAs = this.gDetailForm.get('cpActAs').value;

    // this.setConditionalShowHideLookupscpActAs();
    this.setConditionalEqtyPrcntReadOnly();
    // console.log(this.accordians,'counterparty accordian')
  }

  localCreate = () => {
    this.gridControllingUnitDS = null;
    this.create();
  };

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of Counterparty object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      cbcode: [
        this.gDetailDS.cbcode || '',
        [
          Validators.required,
          Validators.maxLength(16),
          Validators.pattern(this.regExpressions.alphaPattern)
        ]
      ],
      cbname: [
        this.gDetailDS.cbname || '',
        [Validators.required, Validators.maxLength(80)]
      ],
      interfaceCode: [
        this.gDetailDS.interfaceCode || '',
        Validators.maxLength(16)
      ],
      gid: [this.gDetailDS.gid || '', Validators.maxLength(12)],
      ctrySysSeq: [this.gDetailDS.ctrySysSeq || null],
      ctryCode: [this.gDetailDS.ctryCode || '', Validators.required],
      ctryName: [this.gDetailDS.ctryName || ''],
      ctryRiskType: [this.gDetailDS.ctryRiskType || ''],
      cpSysSeq: [this.gDetailDS.cpSysSeq || null],
      cpCode: [this.gDetailDS.cpCode || null], // Validators.required],
      cpName: [this.gDetailDS.cpName || ''], // Validators.required],
      custgrpSysSeq: [this.gDetailDS.custgrpSysSeq || null],
      custgrpName: [this.gDetailDS.custgrpName || ''], // Validators.required],
      cbtype: [this.gDetailDS.cbtype || ''], // Validators.required],
      cptSysSeq: [this.gDetailDS.cptSysSeq || null],
      isRskCtry: [this.gDetailDS.isRskCtry || 0],
      cptypeName: [this.gDetailDS.cptypeName || ''],
      cbtierSysSeq: [this.gDetailDS.cbtierSysSeq || null],
      cbtierName: [this.gDetailDS.cbtierName || ''],
      cbtierCode: [this.gDetailDS.cbtierCode || ''],
      subsdryOf: [this.gDetailDS.subsdryOf || null],
      prntCbSysSeq: [this.gDetailDS.prntCbSysSeq || null],
      branchCode: [this.gDetailDS.branchCode || ''],
      branchName: [this.gDetailDS.branchName || ''],
      prntCtryRskType: [this.gDetailDS.prntCtryRskType || ''],
      prntCtryCode: [this.gDetailDS.prntCtryCode || ''],
      prntCtryName: [this.gDetailDS.prntCtryName || ''],
      prntCpCode: [this.gDetailDS.prntCpCode || ''],
      prntCpName: [this.gDetailDS.prntCpName || ''],
      eqtyPrcnt: [this.gDetailDS.eqtyPrcnt || 0],
      rskWtgFtr: [this.gDetailDS.rskWtgFtr || 0],
      ucrb: [this.gDetailDS.ucrb || ''],
      ucrbRewDte: [
        (this.gDetailDS.ucrbRewDte = this.datePipe.transform(
          this.gDetailDS.ucrbRewDte,
          'yyyy-MM-dd'
        ))
      ],
      isGntr: [this.gDetailDS.isGntr || 0],
      isInsurer: [this.gDetailDS.isInsurer || 0],
      cuSysSeq: [this.gDetailDS.cuSysSeq || null],
      cuCode: [this.gDetailDS.cuCode || ''],
      cuName: [this.gDetailDS.cuName || ''],
      isRbtPyable: [this.gDetailDS.isRbtPyable || 0],
      solcyFactr: [this.gDetailDS.solcyFactr || ''],
      ccidCode: [this.gDetailDS.ccidCode || ''],
      ricCode: [this.gDetailDS.ricCode || ''],
      add1: [this.gDetailDS.add1 || '', Validators.maxLength(35)],
      add2: [this.gDetailDS.add2 || '', Validators.maxLength(35)],
      add3: [this.gDetailDS.add3 || '', Validators.maxLength(35)],
      zpcode: [this.gDetailDS.zpcode || ''],
      contctPersn: [this.gDetailDS.contctPersn || ''],
      phn1: [this.gDetailDS.phn1 || ''],
      phn2: [this.gDetailDS.phn2 || ''],
      fax: [
        this.gDetailDS.fax || ''
        //    Validators.pattern(this.regExpressions.onlyDigits)
      ],
      swiftCode: [this.gDetailDS.swiftCode || ''],
      telex: [this.gDetailDS.telex || ''],
      email: [
        this.gDetailDS.email || '',
        Validators.pattern(this.regExpressions.emailFormat)
      ],
      minFeeBpa: [this.gDetailDS.minFeeBpa || 0],
      isUndrWrter: [this.gDetailDS.isUndrWrter || 0],
      wwid: [this.gDetailDS.wwid || '', Validators.maxLength(16)],
      gtpcode: [this.gDetailDS.gtpcode || ''],
      isCustClfReq: [this.gDetailDS.isCustClfReq || ''],
      isRiskCb: [this.gDetailDS.isRiskCb || 0],
      isDistReq: [this.gDetailDS.isDistReq || 0],
      agrmtCode: [this.gDetailDS.agrmtCode || ''],
      agrmtName: [this.gDetailDS.agrmtName || ''],
      agrmtSysSeq: [this.gDetailDS.agrmtSysSeq || ''],
      ucrSysSeq: [this.gDetailDS.ucrSysSeq || null],
      ucrDescr: [this.gDetailDS.ucrDescr || ''],
      isLmtMutlp: [this.gDetailDS.isLmtMutlp || ''],
      isRefrReq: [this.gDetailDS.isRefrReq || 0],
      cpActAs: [this.gDetailDS.cpActAs || 0],
      minBps: [this.gDetailDS.minBps || ''],
      maxBps: [this.gDetailDS.maxBps || ''],
      ccySysSeq: [this.gDetailDS.ccySysSeq || ''],
      minAmt: [this.gDetailDS.minAmt || ''],
      maxAmt: [this.gDetailDS.maxAmt || ''],
      relatinshpMgr: [this.gDetailDS.relatinshpMgr || ''],
      relatinshpMgrName: [this.gDetailDS.relatinshpMgrName || null],
      cntctPersonName: [this.gDetailDS.cntctPersonName || null],
      useCtryRm: [this.gDetailDS.useCtryRm || 0],
      oldcbtierSysSeq: [this.gDetailDS.oldcbtierSysSeq || ''],
      iscbtierRevlReq: [this.gDetailDS.iscbtierRevlReq || ''],
      oldCustgrpSysSeq: [this.gDetailDS.oldCustgrpSysSeq || ''],
      isCustgrpRevlReq: [this.gDetailDS.isCustgrpRevlReq || ''],
      status: [this.gDetailDS.status || ''],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      // statusDescr: new FormControl({
      //   value: this.gDetailDS.statusDescr || '',
      //   disabled: true
      // }),
      versionNo: [this.gDetailDS.versionNo || '']
    });
    this.enableOrDisableFormBasedOnStatus();
    // this.setConditionalShowHideLookupsisDistReq();
  };

  // this method is user for generating dynamic buble content on CP for testing purpose
  // create = () => {
  //   this.setBubbleList(4, 1);
  //   this.store.dispatch<any>(this.commonActions.isNewRecord(true));
  //   // this.gIsNew = true;
  //   this.gDetailDS = new Object() as CounterParty;
  //   this.initializeDataSet();
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  //   this.Down(0);
  //   // this.gDetailDS.rateUnit = 1;
  // };
  /**
   * This method according to the status of the record
   * disables the entire form OR enables the entire form.
   */
  enableOrDisableFormBasedOnStatus = () => {
    let currentStatus = this.gDetailForm.controls['status'].value;
    //if (currentStatus < 20) {
    this.hideOrShowCuGrid = false;
    if (this.dataAccordion && this.dataAccordion.instance) {
    } else {
      return;
    }
    if (currentStatus >= 10) {
      this.ControllingUnitGridDataSource();
      this.hideOrShowCuGrid = true;
      this.setBubbleList(4, 0);
      this.dataAccordion.instance.expandItem(2);
      setTimeout(() => {
        this.dataAccordion.instance.expandItem(0);
      }, 0);
    } else {
      this.setBubbleList(4, 1);
    }
  };

  /**
   * This function is basically fill the data source of
   * countrolling Unit Grid
   *  */

  ControllingUnitGridDataSource() {
    // debugger;
    this.detailDS$.subscribe(dataoriginal => {
      const ds = dataoriginal[dataoriginal.length - 1];
      if (ds && ds.controllingUnitsList) {
        this.gridControllingUnitDS = new ArrayStore({
          data: ds.controllingUnitsList,
          key: 'sysSeq'
        });
      }
    });
  }

  ////////////////////////// onSubmit Start////////////////////////////
  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    if (this.ErrorForReviewDateValidation.isError === true) {
      return;
    }

    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        this.setConditionalShowHideLookupscpActAs();
        return;
      }

      this.gDetailDS = this.gDetailForm.value;

      this.gDetailDS.isGntr = this.gDetailDS.isGntr ? 1 : 0;
      this.gDetailDS.isInsurer = this.gDetailDS.isInsurer ? 1 : 0;
      this.gDetailDS.isRbtPyable = this.gDetailDS.isRbtPyable ? 1 : 0;
      this.gDetailDS.isUndrWrter = this.gDetailDS.isUndrWrter ? 1 : 0;
      this.gDetailDS.isRefrReq = this.gDetailDS.isRefrReq ? 1 : 0;
      this.gDetailDS.useCtryRm = this.gDetailDS.useCtryRm ? 1 : 0;
      if (this.setConditionalShowHideLookupscpActAs() === true) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.openDefaultAccordian();
      this.showAccordians();
      this.save();
      this.submitted = false;

      return;
    }
    if (e !== undefined && e === 'cancel') {
      // this.openDefaultAccordian();
      this.cancel();
      return;
    }
    switch (this.gActionSelected) {
      // case this.corrLocalize(TaskConstant.CREATENEW):
      //   this.store.dispatch<any>(
      //     this.commonActions.setInputData('hideAccordianHtml', true)
      //   );
      //   this.dataGridCU.instance.refresh();
      //   this.boolOffice = true;

      //   this.isHidden = false;
      //   this.isExpand = true;

      //   this.localCreate();
      //   break;
      case this.corrLocalize(TaskConstant.CREATENEW):
        //work for accordian
        this.selectindex = '0';
        this.hideAccordians();

        this.localCreate();

        //work for accordian
        this.accordiansCreateNew();
        // this.createBubbleBar();
        break;
      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.setConditionalShowHideLookupscpActAs();
          return;
        }
        this.gDetailDS = this.gDetailForm.value;
        this.gDetailDS.isGntr = this.gDetailDS.isGntr ? 1 : 0;
        this.gDetailDS.isInsurer = this.gDetailDS.isInsurer ? 1 : 0;
        this.gDetailDS.isRbtPyable = this.gDetailDS.isRbtPyable ? 1 : 0;
        this.gDetailDS.isUndrWrter = this.gDetailDS.isUndrWrter ? 1 : 0;
        this.gDetailDS.isRefrReq = this.gDetailDS.isRefrReq ? 1 : 0;
        this.gDetailDS.useCtryRm = this.gDetailDS.useCtryRm ? 1 : 0;
        if (this.setConditionalShowHideLookupscpActAs() === true) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.showAccordians();
        this.save();
        this.submitted = false;
        // this.openDefaultAccordian();

        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          this.setConditionalShowHideLookupscpActAs();
          return;
        }
        if (this.setConditionalShowHideLookupscpActAs() === true) {
          return;
        }
        this.gDetailDS = this.gDetailForm.value;

        this.gDetailDS = this.gDetailForm.value;
        this.gDetailDS.isGntr = this.gDetailDS.isGntr ? 1 : 0;
        this.gDetailDS.isInsurer = this.gDetailDS.isInsurer ? 1 : 0;
        this.gDetailDS.isRbtPyable = this.gDetailDS.isRbtPyable ? 1 : 0;
        this.gDetailDS.isUndrWrter = this.gDetailDS.isUndrWrter ? 1 : 0;
        this.gDetailDS.isRefrReq = this.gDetailDS.isRefrReq ? 1 : 0;
        this.gDetailDS.useCtryRm = this.gDetailDS.useCtryRm ? 1 : 0;
        // if (this.setConditionalShowHideLookupscpActAs() === true) {
        //   return;
        // }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.update();
        this.submitted = false;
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
  openDefaultAccordian() {
    this.dataGridCU.instance.refresh();
    console.log('Saad');
    // this.boolOffice = false;
    this.store.dispatch<any>(
      this.commonActions.setInputData('hideAccordianHtml', false)
    );
    this.isHidden = true;
    this.isExpand = false;
    // this.accordians.toArray()[0].isHidden = false
    // this.accordians.toArray()[0].isExpand = true
    this.selectindex = '0';
  }
  ///////////////////////// onSubmit End//////////////////////////

  ////////////////// Select Box//////////////////////////////////////////////////

  /**This method use to  perform for displaying Counter Party Acts from Counter party
   * Act list .
   */

  getActAs = (): any => {
    return [
      { id: 0, val: 'Head Office' },
      { id: 1, val: 'Branch Office' }
    ];
  };

  /**This method use to  perform for displaying Distribution from distibution list .
   */

  getDistribution = (): any => {
    return [
      { id: 1, val: 'YES' },
      { id: 0, val: 'NO' }
    ];
  };

  /**This method use to  perform for displaying Risk Type from Risk type list .
   */

  getRiskType = (): any => {
    return [
      { id: 1, val: 'Risk' },
      { id: 0, val: 'Non-Risk' }
    ];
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
      this.gDetailForm.controls['cpCode'].setValue('');
      this.gDetailForm.controls['cpName'].setValue('');
    }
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

  /**
   * Setting the value to property of lookupArgs.
   * Note we are sending the code from Applicant detail component.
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

    this.gDetailForm.controls['cpCode'].setValue('');
    this.gDetailForm.controls['cpName'].setValue('');

    // this.store.dispatch<any>(
    //   this.commonActions.loadAutoLookup({
    //     filter: this.gDetailDS.ctryCode,
    //     lookupUrl: '/country'
    //   })
    // );
  };

  /** This lookup gets called when counter party act as value is: Branch Office and field name is 'Branch of code' */
  ShowLookupCptypeLookup = (lookupId: string) => {
    /** setting the branch name when gets called from branch of code */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['branchCode'].value
    };

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
    // this.store.dispatch<any>(
    //   this.commonActions.loadAutoLookup({
    //     filter: this.gDetailDS.cpCode,
    //     lookupUrl: '/cityplace'
    //   })
    // );
  };

  ShowLookupFacilityAgreement = (lookupId: string) => {
    /** setting the branch name when gets called from branch of code */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['agrmtName'].value
    };

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
    // this.store.dispatch<any>(
    //   this.commonActions.loadAutoLookup({
    //     filter: this.gDetailDS.cpCode,
    //     lookupUrl: '/cityplace'
    //   })
    // );
  };

  /** This lookup gets called when counter party act as value is: Head Office and field name is 'Subsidiary of' */
  ShowLookupCptypeLookup1 = (lookupId: string) => {
    /** setting the subsdryOf when gets called from Subsidiary of */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['subsdryOf'].value
    };

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupCounterPartyType = (lookupId: string) => {
    /** setting the cptypeName when gets called from Counter Party Type */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['cptypeName'].value
    };

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupCustomerGroup = (lookupId: string) => {
    /** setting the custgrpName when gets called from Counter Party Type */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['custgrpName'].value
    };

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupCpTier = (lookupId: string) => {
    /** setting the cbtierName when gets called from Counter Party Type */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['cbtierCode'].value
    };

    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupUcr = (lookupId: string) => {
    /** setting the ucrDescr when gets called from Counter Party Type */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['ucrDescr'].value
    };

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

  // Lookup methods end here

  /**
   * Not in use
   */

  riskCtryMapping = () => {
    if (this.gDetailDS.isRskCtry === 1) {
      this.gDetailDS.ctryRiskType = 'Risk';
    } else {
      this.gDetailDS.ctryRiskType = 'Not-Risk';
    }
  };

  ///// Toggle Between Show and Hide of Lookups///////////
  actAsSelection(e) {
    let prevValue = this.gDetailDS.cpActAs;
    this.gDetailDS.cpActAs = e.itemData.id;
    this.gDetailForm.controls['cpActAs'].setValue(e.itemData.id);

    if (prevValue === this.gDetailDS.cpActAs && prevValue != undefined) {
      return;
    }
    if (e.value === 0) {
      this.gDetailForm.controls['branchCode'].setValue('');
      this.gDetailForm.controls['branchName'].setValue('');
      this.gDetailForm.controls['cptypeName'].setValue('');
      this.gDetailForm.controls['custgrpName'].setValue('');
      this.gDetailForm.controls['cbtierCode'].setValue('');
      this.gDetailForm.controls['cbtierName'].setValue('');
      this.gDetailForm.controls['ucrDescr'].setValue('');
      this.gDetailForm.controls['prntCtryRskType'].setValue('');
      this.gDetailForm.controls['prntCtryCode'].setValue('');
      this.gDetailForm.controls['prntCtryName'].setValue('');
      this.gDetailForm.controls['prntCpCode'].setValue('');
      this.gDetailForm.controls['prntCpName'].setValue('');
      this.gDetailForm.controls['prntCbSysSeq'].setValue('');
    } else {
      this.gDetailForm.controls['cptypeName'].setValue('');
      this.gDetailForm.controls['custgrpName'].setValue('');
      this.gDetailForm.controls['cbtierCode'].setValue('');
      this.gDetailForm.controls['cbtierName'].setValue('');
      this.gDetailForm.controls['ucrDescr'].setValue('');
      this.gDetailForm.controls['branchCode'].setValue('');
      this.gDetailForm.controls['branchName'].setValue('');
      this.gDetailForm.controls['prntCtryRskType'].setValue('');
      this.gDetailForm.controls['prntCbSysSeq'].setValue('');
      this.gDetailForm.controls['prntCtryCode'].setValue('');
      this.gDetailForm.controls['prntCtryName'].setValue('');
      this.gDetailForm.controls['prntCpCode'].setValue('');
      this.gDetailForm.controls['prntCpName'].setValue('');
      this.gDetailForm.controls['subsdryOf'].setValue('');
    }

    this.setConditionalShowHideLookupscpActAs();
    // this.setConditionalValidation();
  }
  ////////////////// End toggle Function/////////////////

  distSelection(e) {
    this.gDetailForm.controls['isDistReq'].setValue(e.itemData.id);
    // this.setConditionalShowHideLookupsisDistReq();

    if (e.itemData.id === 0) {
      this.isDistReqShowHideLookups = false;
      this.gDetailForm.controls['agrmtName'].setValue('');
      this.readonlyisDistReq = true;
    } else {
      this.isDistReqShowHideLookups = true;
      this.readonlyisDistReq = false;
    }
  }

  fromJsonDate(jDate: string): string {
    // const bDate: Date = new Date(jDate);
    return jDate.substring(0, 10);
    // return bDate.toISOString().substring(0, 10);  //Ignore time
  }

  setIsGntr = (e): void => {
    this.gDetailDS.isGntr = e.value ? 1 : 0;
  };
  setIsInsurer = (e): void => {
    this.gDetailDS.isInsurer = e.value ? 1 : 0;
  };
  setIsRbtPyable = (e): void => {
    this.gDetailDS.isRbtPyable = e.value ? 1 : 0;
  };
  setIsUndrWrter = (e): void => {
    this.gDetailDS.isUndrWrter = e.value ? 1 : 0;
  };
  setIsRefrReq = (e): void => {
    this.gDetailDS.isRefrReq = e.value ? 1 : 0;
  };
  setUseCtryRm = (e): void => {
    this.gDetailDS.useCtryRm = e.value ? 1 : 0;
    this.setConditionalVisibilityRelMgr();
  };

  /**
   * this method use to check Country Relationship Manager checkbox ,
   * Show and hide field according to Condition
   */

  setConditionalVisibilityRelMgr() {
    const checkCondition = this.gDetailDS.useCtryRm;
    if (checkCondition === 1) {
      this.ShowHideRelMgr = false;
      this.gDetailForm.controls['relatinshpMgr'].setValue('');
      this.gDetailForm.controls['relatinshpMgrName'].setValue('');
    } else {
      this.ShowHideRelMgr = true;
    }
  }

  /**
   * This method use to Show and hide Counterparty lookup based on selection
   * of counter party acts
   */

  setConditionalShowHideLookupscpActAs() {
    const cpActAs = this.gDetailForm.get('cpActAs').value;
    const branchCode = this.gDetailForm.get('branchCode');
    const cptypeName = this.gDetailForm.get('cptypeName');
    const custgrpName = this.gDetailForm.get('custgrpName');
    const cbtierCode = this.gDetailForm.get('cbtierCode');
    const ucrDescr = this.gDetailForm.get('ucrDescr');
    if (cpActAs === 0) {
      this.ShowHideLookupBranchCode = false;
      // this.gDetailForm.controls['branchCode'].setValue('');
      // this.gDetailForm.controls['branchName'].setValue('');
      branchCode.clearValidators();
      branchCode.updateValueAndValidity();
      // this.gDetailForm.controls['cptypeName'].setValue('');
      // this.gDetailForm.controls['custgrpName'].setValue('');
      // this.gDetailForm.controls['cbtierCode'].setValue('');
      // this.gDetailForm.controls['ucrDescr'].setValue('');
      cptypeName.setValidators([Validators.required]);
      cptypeName.updateValueAndValidity();
      custgrpName.setValidators([Validators.required]);
      custgrpName.updateValueAndValidity();
      cbtierCode.setValidators([Validators.required]);
      cbtierCode.updateValueAndValidity();
      ucrDescr.setValidators([Validators.required]);
      ucrDescr.updateValueAndValidity();
      this.cpActAsShowHideLookups = true;
      this.readonlycpActAs = false;
      if (this.gDetailForm.invalid) {
        return true;
      }
    } else {
      this.ShowHideLookupBranchCode = true;
      branchCode.setValidators([Validators.required]);
      branchCode.updateValueAndValidity();
      // this.gDetailForm.controls['cptypeName'].setValue('');
      // this.gDetailForm.controls['custgrpName'].setValue('');
      // this.gDetailForm.controls['cbtierCode'].setValue('');
      // this.gDetailForm.controls['ucrDescr'].setValue('');
      cptypeName.setValidators([Validators.required]);
      cptypeName.updateValueAndValidity();
      custgrpName.setValidators([Validators.required]);
      custgrpName.updateValueAndValidity();
      cbtierCode.setValidators([Validators.required]);
      cbtierCode.updateValueAndValidity();
      ucrDescr.setValidators([Validators.required]);
      ucrDescr.updateValueAndValidity();
      // cptypeName.clearValidators();
      // cptypeName.updateValueAndValidity();
      // custgrpName.clearValidators();
      // custgrpName.updateValueAndValidity();
      // cbtierCode.clearValidators();
      // cbtierCode.updateValueAndValidity();
      // ucrDescr.clearValidators();
      // ucrDescr.updateValueAndValidity();
      this.cpActAsShowHideLookups = false;
      this.readonlycpActAs = true;
      if (this.gDetailForm.invalid) {
        return true;
      }
    }
    return false;
  }

  setConditionalShowHideLookupsisDistReq() {
    const var1 = this.gDetailForm.get('isDistReq').value;
    if (var1 === 1) {
      this.isDistReqShowHideLookups = false;
      this.gDetailForm.controls['agrmtCode'].setValue('');
      this.readonlyisDistReq = true;
    } else {
      this.isDistReqShowHideLookups = true;
      this.readonlyisDistReq = false;
    }
  }
  /**
   * Set read only for EqtyPrcnt field
   */

  setConditionalEqtyPrcntReadOnly() {
    if (
      this.gDetailForm.controls['subsdryOf'].value == null ||
      this.gDetailForm.controls['subsdryOf'].value == '' ||
      this.gDetailForm.controls['subsdryOf'].value.invalid ||
      this.gDetailForm.controls['subsdryOf'].value.undefined
    ) {
      this.issubsdryOf = true;
    } else {
      this.issubsdryOf = false;
    }
  }
  subsdryOfKeyUp(e) {
    this.setConditionalEqtyPrcntReadOnly();
  }
  setBubbleList(pvnTotalValues, discard) {
    for (let i = 0; i < pvnTotalValues - discard; i++) {
      this.bubbleList[i] = i + 1;
    }
  }

  reviewDateValid() {
    if (
      this.gDetailForm.controls['ucrbRewDte'].value <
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
  ngOnDestroy() {
    super.ngOnDestroy();
    // this.store.dispatch<any>(this.commonActions.loadedDetail(null));
  }
}
