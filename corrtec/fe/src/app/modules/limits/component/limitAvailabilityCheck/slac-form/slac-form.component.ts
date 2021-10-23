import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { Slac } from './slac-form';
import { CountryLookupComponent } from 'app/modules/setup/components/country/country-lookup/country-lookup.component';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { CounterpartyLookupComponent } from 'app/modules/setup/components/counterparty/counterparty-lookup/counterparty-lookup.component';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';
import { DynamicLookupComponent } from 'app/modules/common/components/Lookups/dynamic-lookup.component';
import { PortfoliocapsLookupComponent } from '../../portfoliocaps/portfoliocaps-lookup/portfoliocaps-lookup.component';
import { CurrencyLookupComponent } from 'app/modules/setup/components/currency/currency-lookup/currency-lookup.component';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { LacCheckComponent } from '../lac-check/lac-check.component';
import { DataService } from 'app/appstore/data.service';
import notify from 'devextreme/ui/notify';
import { FacilityAgreementLookupComponent } from '../../agreementLimit/facility-agreement-lookup/facility-agreement-lookup.component';
import { CoreDynamicLookupGridDataComponentComponent } from 'app/modules/common/components/CoreScripts/core-dynamic-lookup-grid-data-component.component';
@Component({
  selector: 'corr-slac-form',
  templateUrl: './slac-form.component.html',
  styleUrls: ['./slac-form.component.scss']
})
export class SlacFormComponent
  extends CoreDynamicLookupGridDataComponentComponent
  implements OnInit {
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;

  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;

  formName;

  gDetailFormSlac: FormGroup;
  gDetailDSSlac: any;

  submitted = false;

  AsWellLimitData: any;

  iscust: boolean;
  directiveValues: any;

  gActionDS: any = [];
  gActionSelected: TaskConstant;

  defaultSelection;
  defaultSelectioncp;

  ctryLimitTYpe = [];
  cpLimitTYpe = [];

  underwriterList = [];
  defaultSelectionagr;

  ctryTargetControls;
  ctryTargetFields;

  custTargetControls;
  custTargetFields;

  ccyTargetControls;
  ccyTargetFields;

  agrmntTargetControls;
  agrmntTargetFields;

  portfolioTargetControls;
  portfolioTargetFields;

  lookupControlsMAp = {};

  lookupData: any;
  autoLookupStatus: any;
  autoLookupDS: any;
  obsAutoLookupDS: any;

  clearLookupData;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dialogService: DialogService,
    private formBuilder: FormBuilder,
    private currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    private dataService: DataService,
    public activatedRoute: ActivatedRoute
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      activatedRoute
    );

    this.formName = 'gDetailFormSlac';
    this.store.dispatch<any>(
      this.commonActions.setInputData('actionUrl', '/slac')
    );

    this.gDetailDSSlac = new Object() as Slac;

    this.lookupResultSet$.subscribe(data => {
      if (data === 'lookupResultSet' || data === undefined) {
        return;
      }
      this.gDetailDSSlac = this.UpdateDataSet(
        this.gDetailDSSlac,
        data,
        this.gDetailFormSlac
      );
      this.initializeDataSet();
      if (data.ctryactorName) {
        this.onctryactorLookupSelection();
      } else if (data.custactorName) {
        this.oncustactorLookupSelection();
      } else if (data.agreementName) {
        this.onagractorLookupSelection();
      }
    });
  }

  ngOnInit() {
    // this.dataService.getList('/limittype/listctry').subscribe(
    //     (data: any) => {
    //       console.log("listctry", data)
    //     });

    this.ctryTargetControls = 'actorSysSeq,ctryactorName';
    this.ctryTargetFields = 'sysSeq,ctryName';
    this.lookupControlsMAp['actorctry'] = [
      this.ctryTargetControls,
      this.ctryTargetFields
    ];

    this.custTargetControls = 'actorSysSeq,custactorName';
    this.custTargetFields = 'sysSeq,cbname';
    this.lookupControlsMAp['actorcust'] = [
      this.custTargetControls,
      this.custTargetFields
    ];

    this.ccyTargetControls = 'ccySysSeq, slacCcy, slacCcyrate';
    this.ccyTargetFields = 'sysSeq, ccyCode, avgRate';
    this.lookupControlsMAp['slacccy'] = [
      this.ccyTargetControls,
      this.ccyTargetFields
    ];

    this.agrmntTargetControls = 'agreementSysSeq,agreementName';
    this.agrmntTargetFields = 'sysSeq,agreementName';
    this.lookupControlsMAp['agrmnt'] = [
      this.agrmntTargetControls,
      this.agrmntTargetFields
    ];

    this.portfolioTargetControls = 'portfolioSysSeq,pfName';
    this.portfolioTargetFields = 'sysSeq,portfolioName';
    this.lookupControlsMAp['portfolio'] = [
      this.portfolioTargetControls,
      this.portfolioTargetFields
    ];

    this.defaultSelection = false;
    this.defaultSelectioncp = false;
    this.gActionDS = [
      {
        prvValue: 1111,
        action: this.corrLocalize(TaskConstant.DISPLAY_LIMITS)
      },
      { prvValue: 1010, action: this.corrLocalize(TaskConstant.CLEAR) }
    ];

    this.directiveValues = ['amount', 'amountCV'];
    this.create();
    this.initializeDataSet();
    this.AsWellLimitData = this.getAsWellLimitData();

    this.DynamicComponents = [
      new ComponentItem('country', CountryLookupComponent, {
        lookupUrl: '/country',
        targetControls: this.ctryTargetControls,
        targetFields: this.ctryTargetFields
      }),

      new ComponentItem('counterparty', CounterpartyLookupComponent, {
        lookupUrl: '/counterparty',
        targetControls: this.custTargetControls,
        targetFields: this.custTargetFields
      }),

      new ComponentItem('portfoliocaps', PortfoliocapsLookupComponent, {
        lookupUrl: '/portfoliolimit',
        targetControls: this.portfolioTargetControls,
        targetFields: this.portfolioTargetFields
      }),

      new ComponentItem('agreement', FacilityAgreementLookupComponent, {
        lookupUrl: '/agreementlimit',
        additionalUrl: '/Agrlookup',
        targetControls: this.agrmntTargetControls,
        targetFields: this.agrmntTargetFields
      }),

      // new ComponentItem('underwriter', PortfoliocapsLookupComponent, {
      //   lookupUrl: '/portfoliolimit',
      //   targetControls: 'pfSysSeq,pfName',
      //   targetFields: 'sysSeq,portfolioName'
      // }),

      new ComponentItem('ccyLookup', CurrencyLookupComponent, {
        lookupUrl: '/currency',
        targetControls: this.ccyTargetControls,
        targetFields: this.ccyTargetFields
      }),

      new ComponentItem('lacLookup', LacCheckComponent, {
        lookupUrl: '',
        targetControls: '',
        targetFields: ''
      })
    ];
  }

  get s() {
    return this.gDetailFormSlac.controls;
  }

  onSubmit(e) {
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.DISPLAY_LIMITS):
        if (this.defaultSelectionagr === true) {
          this.gDetailDSSlac.uwSysSeq = null;

          for (let j = 0; j < this.underwriterList.length; j++) {
            if (this.gDetailDSSlac.uwSysSeq === null) {
              this.gDetailDSSlac.uwSysSeq = this.underwriterList[j].uwSysSeq;
            } else {
              this.gDetailDSSlac.uwSysSeq =
                this.gDetailDSSlac.uwSysSeq +
                ',' +
                this.underwriterList[j].uwSysSeq;
            }
          }
        }

        if (
          (this.gDetailFormSlac.controls['agreementSysSeq'].value == null ||
            this.gDetailFormSlac.controls['agreementSysSeq'].value == '') &&
          (this.gDetailFormSlac.controls['portfolioSysSeq'].value == null ||
            this.gDetailFormSlac.controls['portfolioSysSeq'].value == '') &&
          (this.gDetailFormSlac.controls['actorSysSeq'].value == null ||
            this.gDetailFormSlac.controls['actorSysSeq'].value == '')
        ) {
          notify('Please Select Atleast One Lookup Value', 'info', 2000);
          return;
        }
        this.submitted = true;
        if (this.gDetailFormSlac.invalid) {
          return;
        }

        this.gDetailDSSlac = this.gDetailFormSlac.value;

        this.gDetailDSSlac.isShowRelatedActors = this.gDetailDSSlac
          .isShowRelatedActors
          ? 1
          : 0;
        this.dispalylimit(this.gDetailDSSlac);
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.CLEAR):
        this.submitted = false;
        this.create();
        break;
    }
  }

  dispalylimit(data) {
    this.store.dispatch<any>(this.commonActions.getSLacLookup(data));
    this.store.dispatch<any>(this.commonActions.setInputData('slacData', data));
    this.viewLimitAvailabilityShowLookup('lacLookup');
  }

  viewLimitAvailabilityShowLookup = (Id: string) => {
    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(Id, this.store.getState().common.csLookupObject.lookupArgs);
  };

  initializeDataSet = () => {
    this.gDetailFormSlac = this.formBuilder.group({
      siteID: [this.gDetailDSSlac.siteID || 1],
      actorSysSeq: [this.gDetailDSSlac.actorSysSeq],
      actorType: [this.gDetailDSSlac.actorType || 1010],

      limitTypeList: [this.gDetailDSSlac.limitTypeList],

      isShowRelatedActors: [this.gDetailDSSlac.isShowRelatedActors || 1],
      isShowOnlyAvailable: [this.gDetailDSSlac.isShowOnlyAvailable || 0],

      portfolioSysSeq: [this.gDetailDSSlac.portfolioSysSeq],
      amountCV: [this.gDetailDSSlac.amountCV || 0],

      ctryactorName: [this.gDetailDSSlac.ctryactorName],
      custactorName: [this.gDetailDSSlac.custactorName],
      pfName: [this.gDetailDSSlac.pfName],

      amount: [this.gDetailDSSlac.amount || 0],
      slacCcy: [this.gDetailDSSlac.slacCcy],
      slacCcyrate: [this.gDetailDSSlac.slacCcyrate || 0],

      agreementSysSeq: [this.gDetailDSSlac.agreementSysSeq],
      agreementName: [this.gDetailDSSlac.agreementName],

      uwSysSeq: [this.gDetailDSSlac.uwSysSeq],
      uwName: [this.gDetailDSSlac.uwName]
      //   isactorType: [this.gDetailDSSlac.isactorType ||  ]
    });
  };

  create = () => {
    this.gDetailDSSlac = new Object() as Slac;

    this.iscust = false;

    this.sysParams$.subscribe(data => {
      this.gDetailDSSlac.slacCcy = data.sbcCode;
      this.gDetailDSSlac.slacCcyrate = data.avgRate;
    });

    this.initializeDataSet();

    this.defaultSelection = false;

    this.dataService.getList('/limittype/listctry').subscribe((data: any) => {
      this.ctryLimitTYpe = data.corrdata;
    });

    this.dataService.getList('/limittype/listcust').subscribe((data: any) => {
      this.cpLimitTYpe = data.corrdata;
    });

    this.defaultSelectionagr = false;
  };

  getAsWellLimitData = (): any => {
    return [
      { id: 0, val: 'All' },
      { id: 1, val: 'Only Available Limits' }
    ];
  };

  // tslint:disable-next-line: member-ordering
  // ctryLimitTYpe = [
  //   { id: '7', val: 'Trade Finance Facility - Gross Limit' },
  //   { id: '8', val: 'Trade Finance Facility - Net Limit' },
  //   { id: '9', val: 'Country Overall - Gross Limit' },
  //   { id: '10', val: 'Country Overall - Net Limit' }
  // ];

  // tslint:disable-next-line: member-ordering
  // cpLimitTYpe = [
  //   { id: '1', val: 'Customer Overall - Gross Limit' },
  //   { id: '2', val: 'Customer Overall - Net Limit' },
  //   { id: '17', val: 'Trade Finance Facility - Gross Limit' },
  //   { id: '18', val: 'Trade Finance Facility - Net Limit' }
  // ];

  onselectLimitTYpe(e) {
    this.gDetailFormSlac.controls['limitTypeList'].setValue(null);

    for (let i = 0; i < e.target.selectedOptions.length; i++) {
      if (this.gDetailFormSlac.controls['limitTypeList'].value === null) {
        this.gDetailFormSlac.controls['limitTypeList'].setValue(
          e.target.selectedOptions[i].value
        );
      } else {
        this.gDetailFormSlac.controls['limitTypeList'].setValue(
          this.gDetailFormSlac.controls['limitTypeList'].value +
            ',' +
            e.target.selectedOptions[i].value
        );
      }
    }
  }

  onUnderWriter(e) {
    this.defaultSelectionagr = false;

    this.gDetailFormSlac.controls['uwSysSeq'].setValue(null);

    for (let i = 0; i < e.target.selectedOptions.length; i++) {
      if (this.gDetailFormSlac.controls['uwSysSeq'].value === null) {
        this.gDetailFormSlac.controls['uwSysSeq'].setValue(
          e.target.selectedOptions[i].value
        );
      } else {
        this.gDetailFormSlac.controls['uwSysSeq'].setValue(
          this.gDetailFormSlac.controls['uwSysSeq'].value +
            ',' +
            e.target.selectedOptions[i].value
        );
      }
    }
  }

  ShowLookupCountry = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailFormSlac.controls['ctryactorName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupCP = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailFormSlac.controls['custactorName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupPf = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailFormSlac.controls['pfName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupAgr = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailFormSlac.controls['agreementName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupUw = (lookupId: string, lookupArgs: any = {}) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailFormSlac.controls['uwName'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  ShowLookupccy = (lookupId: string) => {
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailFormSlac.controls['slacCcy'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };

  amountCVcalc() {
    this.gDetailFormSlac.controls['amountCV'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          this.gDetailFormSlac.controls['amount'].value
        ) / this.gDetailFormSlac.controls['slacCcyrate'].value,
        2
      )
    );
  }

  onRadioSelection(e) {
    if (this.iscust === true) {
      this.iscust = false;
    } else if (this.iscust === false) {
      this.iscust = true;
    }

    this.onRadioChangeclearFields();
    // this.onRadioChangeSetFieldsValidations();

    this.defaultSelection = false;
    this.defaultSelectioncp = false;
  }

  onRadioChangeclearFields() {
    this.gDetailFormSlac.controls['actorSysSeq'].setValue('');
    this.gDetailFormSlac.controls['limitTypeList'].setValue(null);
    this.gDetailFormSlac.controls['isShowRelatedActors'].setValue(1);
    this.gDetailFormSlac.controls['isShowOnlyAvailable'].setValue(0);
    this.gDetailFormSlac.controls['custactorName'].setValue('');
    this.gDetailFormSlac.controls['ctryactorName'].setValue('');
    // this.gDetailFormSlac.controls['pfName'].setValue('');
  }

  // onRadioChangeSetFieldsValidations() {
  //   this.gDetailFormSlac.controls['custactorName'].clearValidators();
  //   this.gDetailFormSlac.controls['ctryactorName'].clearValidators();

  //   if (this.iscust === false) {
  //     this.gDetailFormSlac.controls['custactorName'].setValidators([
  //       Validators.required
  //     ]);
  //   } else if (this.iscust === true) {
  //     this.gDetailFormSlac.controls['ctryactorName'].setValidators([
  //       Validators.required
  //     ]);
  //   }
  // }

  itemClickAutolookup(event, name, map) {
    this.itemClick(event, name, map, this.gDetailFormSlac, this.gDetailDSSlac);
  }

  onctryactorLookupSelection() {
    if (this.gDetailFormSlac.controls['ctryactorName'].value) {
      this.gDetailFormSlac.controls['limitTypeList'].setValue(null);
      this.defaultSelection = true;
      for (let j = 0; j < this.ctryLimitTYpe.length; j++) {
        if (this.gDetailFormSlac.controls['limitTypeList'].value === null) {
          this.gDetailFormSlac.controls['limitTypeList'].setValue(
            this.ctryLimitTYpe[j].lmtTypeCode
          );
        } else {
          this.gDetailFormSlac.controls['limitTypeList'].setValue(
            this.gDetailFormSlac.controls['limitTypeList'].value +
              ',' +
              this.ctryLimitTYpe[j].lmtTypeCode
          );
        }
      }
    }
  }

  oncustactorLookupSelection() {
    if (this.gDetailFormSlac.controls['custactorName'].value) {
      this.gDetailFormSlac.controls['limitTypeList'].setValue(null);
      this.defaultSelectioncp = true;
      for (let j = 0; j < this.cpLimitTYpe.length; j++) {
        if (this.gDetailFormSlac.controls['limitTypeList'].value === null) {
          this.gDetailFormSlac.controls['limitTypeList'].setValue(
            this.cpLimitTYpe[j].lmtTypeCode
          );
        } else {
          this.gDetailFormSlac.controls['limitTypeList'].setValue(
            this.gDetailFormSlac.controls['limitTypeList'].value +
              ',' +
              this.cpLimitTYpe[j].lmtTypeCode
          );
        }
      }
    }
  }

  onagractorLookupSelection() {
    if (this.gDetailFormSlac.controls['agreementName'].value) {
      this.dataService
        .getList(
          '/externallimit/exuwgrid/' +
            this.gDetailFormSlac.controls['agreementSysSeq'].value
        )
        .subscribe((data: any) => {
          this.underwriterList = data.corrdata;

          this.defaultSelectionagr = true;
        });
    }
  }
}
