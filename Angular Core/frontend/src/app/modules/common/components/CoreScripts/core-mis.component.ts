import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild,
  ElementRef
} from '@angular/core';
import { FormGroup } from '@angular/forms';
import { CoreComponent } from './core.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { MISActions } from 'app/appstore/mis/mis.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { CoreDynamicLookupGridDataComponentComponent } from './core-dynamic-lookup-grid-data-component.component';
import { TaskConstant } from '../../enums-constants/task-const.const';
import { MisService } from 'app/appstore/mis/mis.service';
import { DataService } from 'app/appstore/data.service';
import notify from 'devextreme/ui/notify';
import { HttpErrorResponse } from '@angular/common/http';
import { CurrencyDirectiveFunctions } from '../../directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';

@Component({
  template: ''
})
export class CoreMISComponent<T>
  extends CoreDynamicLookupGridDataComponentComponent
  implements OnInit {
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  @select(['userData', 'userDetailData']) userData$: any;

  @ViewChild('statuslistID') statuslistID: ElementRef;

  statusSelection;

  formName: any;

  gfilterForm: FormGroup;
  gfilterDS: any;

  gActionDS: any;

  gActionSelected;

  submitted: boolean = false;

  fieldOptions;

  lookupControlsMAp = {};

  obsLookupResultSet;

  usersysseq;

  dateOptionList;

  dateOptionList2;

  amountCurrency;

  multiSelectedDataArrayForDelt;
  fieldForDeltArrayLookup;

  statusList;

  currencyValuesChange: any = {};

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public MISActions: MISActions,
    public misService: DataService,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      activatedRoute
    );

    this.formName = 'gfilterForm';

    this.obsLookupResultSet = this.lookupResultSet$.subscribe(data => {
      if (data === 'lookupResultSet' || data === undefined) {
        return;
      }

      this.gfilterDS = this.UpdateDataSet(
        this.gfilterDS,
        data,
        this.gfilterForm
      );

      this.initializeMISDataSet();
    });
  }

  ngOnInit() {
    this.create();
  }

  resetValues() {
    this.currencyDirectiveFunctions.resetTheValues(
      this.currencyValuesChange,
      this.gfilterForm
    );
  }

  itemClickAutolookup(event, name, map) {
    this.itemClick(event, name, map, this.gfilterForm, this.gfilterDS);
  }

  get m() {
    return this.gfilterForm.controls;
  }

  initializeMISDataSet = () => {};

  onSubmit(e) {
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.VIEW_GENERATED_REPORT):
        this.viewGeneratedReport();
        break;

      case this.corrLocalize(TaskConstant.GENERATE_REPORT):
        this.generateReport();

        break;

      case this.corrLocalize(TaskConstant.CLEAR):
        this.create();

        break;
    }
  }

  create() {
    // this.statuslistID.nativeElement.selectedIndex = -1;

    this.submitted = false;
    this.gfilterDS = new Object() as T;
    this.initializeMISDataSet();

    this.gActionDS = [
      { id: '1', action: this.corrLocalize('generateReport') },
      { id: '2', action: this.corrLocalize('viewGeneratedReport') },
      { id: '3', action: this.corrLocalize('clear') }
    ];

    this.fieldOptions = [
      { id: 'SW', val: 'Start With' },
      { id: 'CT', val: 'Containing Text' },
      { id: 'ET', val: 'Equal To' }
    ];

    this.userData$.subscribe(usrData => {
      this.gfilterForm.controls['currentUserSysSeq'].setValue(usrData.sysSeq);
      this.gfilterForm.controls['curentUserName'].setValue(usrData.username);
      this.gfilterForm.controls['currentSiteCode'].setValue(usrData.siteCode);
      this.usersysseq = usrData.sysSeq;
    });
  }

  getDateOptionList = () => {
    return [
      { id: 'ET', val: 'Equal To' },
      { id: 'BW', val: 'Between' },
      { id: 'LT', val: '<' },
      { id: 'GT', val: '>' }
    ];
  };

  getDateOptionList2 = () => {
    return [
      { id: 'ET', val: 'Equal To' },
      { id: 'BW', val: 'Between' },
      { id: 'LTET', val: '<=' },
      { id: 'GTET', val: '>=' }
    ];
  };

  getamountCurrency = () => {
    return [
      { id: 'BW', val: 'Between' },
      { id: 'LTET', val: '<=' },
      { id: 'GTET', val: '>=' }
    ];
  };

  viewGeneratedReport() {
    this.ShowLookup('generatedReportsGrid');
  }

  generateReport() {
    this.submitted = true;

    this.setDBfieldName();

    if (this.gfilterForm.invalid) {
      return;
    }

    this.gfilterDS = this.gfilterForm.value;

    // this.MISActions.generateReport(this.gfilterDS);

    const url = this.store.getState().common.inputData.reportURL;
    this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(true));
    return this.misService.post(url, this.gfilterDS).subscribe(
      (data: any) => {
        this.store.dispatch<any>(this.commonActions.setLoadVisibleTemp(false));
        // if (data.msg.includes('successfully')) {
        //  notify('Request Sent Successfully', 'success', 3000);
        notify(
          'The generate report request has been sent to the server.',
          'success',
          3000
        );
        // this.create();
        // }
      },
      (err: HttpErrorResponse) => {
        if (err.error instanceof Error) {
        } else {
          if (err.status === 401) {
            this.store.dispatch<any>(this.commonActions.unauthorizedAccess());
          }
          this.store.dispatch<any>(
            this.commonActions.errormsg(
              err.error.apierror !== undefined
                ? err.error.apierror.message
                : err.error.message
            )
          );

          notify(
            err.error.apierror !== undefined
              ? err.error.apierror.message
              : err.error.message
          );
        }
      }
    );
  }

  ShowLookupMS = (Id: string) => {
    this.ShowLookupMultiSelection(Id, this.gfilterForm);
  };

  onselectmultiSelected(e, field) {
    this.multiSelectedDataArrayForDelt = new Array();

    this.fieldForDeltArrayLookup = field;

    if (e.target.selectedOptions.length <= 0) {
      return;
    } else {
      for (let i = 0; i < e.target.selectedOptions.length; i++) {
        for (
          let j = 0;
          j < this.gfilterForm.controls[field].value.length;
          j++
        ) {
          if (
            e.target.selectedOptions[i].value ==
            this.gfilterForm.controls[field].value[j]
          ) {
            this.multiSelectedDataArrayForDelt.push(
              e.target.selectedOptions[i].value
            );
          }
        }
      }
    }
  }

  multiSelectedDataUnselect(key, fields) {
    if (this.fieldForDeltArrayLookup == key) {
      for (let k = 0; k < this.multiSelectedDataArrayForDelt.length; k++) {
        fields.forEach(element => {
          this.gfilterForm.controls[element].value.splice(
            this.gfilterForm.controls[key].value.findIndex(
              i => i == this.multiSelectedDataArrayForDelt[k]
            ),
            1
          );
        });
      }

      this.multiSelectedDataArrayForDelt = new Array();
    }
  }

  setDBfieldName() {
    if (this.gfilterForm.controls['reportOutputdisplay'].value == 1) {
      this.gfilterForm.controls['reportOutput'].setValue('pdf');
    } else if (this.gfilterForm.controls['reportOutputdisplay'].value == 2) {
      this.gfilterForm.controls['reportOutput'].setValue('xls');
    }
  }

  setFieldsForMultiLookup() {}

  getStatusList = () => {
    return [
      { id: '1', val: 'All' },
      { id: '10', val: 'Entered' },
      { id: '20', val: 'Modified' },
      { id: '30', val: 'Verified' }
    ];
  };

  onselectStatusType(e) {
    this.gfilterForm.controls['statusValue'].setValue(null);

    for (let i = 0; i < e.target.selectedOptions.length; i++) {
      if (this.gfilterForm.controls['statusValue'].value === null) {
        this.gfilterForm.controls['statusValue'].setValue(
          e.target.selectedOptions[i].value
        );
      } else {
        this.gfilterForm.controls['statusValue'].setValue(
          this.gfilterForm.controls['statusValue'].value +
            ',' +
            e.target.selectedOptions[i].value
        );
      }

      if (e.target.selectedOptions[i].value == '1') {
        this.gfilterForm.controls['statusValue'].setValue('1');
        break;
      }
    }

    console.log(this.gfilterForm.controls['statusValue'].value);
  }
}
