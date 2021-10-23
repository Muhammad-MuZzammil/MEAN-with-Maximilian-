import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild,
  AfterViewInit
} from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { DxDataGridComponent } from 'devextreme-angular';
import { CommitedDetailDto } from './commitedDetailDto';
import { localizeData } from 'app/modules/common/directives/currency-directive-functions';
import { formatMessage } from 'devextreme/localization';

@Component({
  selector: 'corr-commited-lookup',
  templateUrl: './commited-lookup.component.html',
  styleUrls: ['./commited-lookup.component.scss']
})
export class CommitedLookupComponent extends CoreComponent
  implements OnInit, AfterViewInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @select(['common', 'commitedListData']) ComListDS$;
  @select(['sysParams', 'sysParamsDetailData']) sysParams$;

  params: any = {};
  dynamicLookupVisibleCom: boolean;
  collapsed = false;
  // lukupObject: LookupObject;
  inputLookupData$;
  lookupComDS: any;
  lookupTitle: string;

  commitedDetailDto1;
  commitedDetailDto = [];
  commitedSubscriber: any;

  popupWidth = 660;
  popupHeight = 540;

  amountValues;
  localizeData;
  sysCurrency;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public componentFactoryResolver: ComponentFactoryResolver,
    public route: ActivatedRoute
  ) {
    super(store, router, activatedRoute, commonActions);
    this.OnInitCond();

    this.localizeData = localizeData;
    this.commitedSubscriber = this.ComListDS$.subscribe(corrdata => {
      this.commitedDetailDto = [];
      this.commitedDetailDto1 = this.localizeData(corrdata, this.amountValues);

      for (let i = 0; i < this.commitedDetailDto1.length; i++) {
        if (
          this.commitedDetailDto1[i].committedLimitAmt ||
          this.commitedDetailDto1[i].committedLimitAmtCV ||
          this.commitedDetailDto1[i].committedLimitComments
        ) {
          this.commitedDetailDto.push(this.commitedDetailDto1[i]);
        }
      }

      // if(this.commitedDetailDto1.committedLimitAmt !== null || this.commitedDetailDto1.committedLimitAmtCV !== null || this.commitedDetailDto1.committedLimitComments !== null){
      //   this.commitedDetailDto.push(this.commitedDetailDto1);
      // }
      // for (let i = 0; i < this.commitedDetailDto1.length; i++) {
      //   if (this.commitedDetailDto1[i].isCommitedLimitCommentEmpty === 0) {
      //     this.commitedDetailDto.push(this.commitedDetailDto1[i]);
      //   }
      // }
      console.log(this.commitedDetailDto);
    });

    this.sysParams$.subscribe(data => {
      this.sysCurrency = '[' + data.sbcCode + ']';
    });
  }

  ngOnDestroy() {
    this.commitedSubscriber.unsubscribe();
  }

  ngOnInit() {
    this.amountValues = ['committedLimitAmt', 'committedLimitAmtCV'];

    this.lookupTitle = this.corrLocalize('committedLimit');

    this.store.dispatch<any>(this.commonActions.showLookupCom());

    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisibleCom = this.store.getState().common.isShowLookupCom;
    });
  }

  ngAfterViewInit() {
    if (this.store.getState().common.inputData.actionUrl === '/slac') {
      this.store.dispatch<any>(this.commonActions.getSLaccommittedResLookup());
    } else {
      this.store.dispatch<any>(this.commonActions.getCommited());
    }
  }

  OnInitCond = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  expandAll = () => {
    this.dataGrid.instance.expandAll();
  };

  collapseAll = () => {
    this.dataGrid.instance.collapseAll();
  };

  closePopupCond() {
    ////commentRemoved
    this.store.dispatch<any>(this.commonActions.hideLookupCom());
  }

  ViewAllCommited() {
    if (
      this.store.getState().common.csLookupObject.lookupUrl ===
      '/limitcheck/committed/'
    ) {
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'committedLimitLookup',

          this.store.getState().common.inputData.LimitExcessData.data
            .limitCheckWindowDto.dealViolationSysSeq + '/all'
        )
      );
    } else if (
      this.store.getState().common.csLookupObject.lookupUrl ===
      this.store.getState().common.inputData.actionUrl + '/'
    ) {
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'committedLimitLookup',

          this.store.getState().common.inputData.sysSeq +
            '/commitedrestrictions/' +
            this.store.getState().common.LacListData[0].legalEntitySysSeq
        )
      );
    }
    // if
    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData('lookupUrlComActor', '/all')
    // );

    this.store.dispatch<any>(this.commonActions.getCommited());
  }

  CVFieldLocalizationCrncy(key) {
    return formatMessage(key, '') + ' ' + this.sysCurrency;
  }

  myfunc(e) {
    console.log(e);
  }
}
