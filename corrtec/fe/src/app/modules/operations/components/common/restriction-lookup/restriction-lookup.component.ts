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
import { RestrictionDetailDto } from './restrictionDetailDto';
import { DxDataGridComponent } from 'devextreme-angular';

@Component({
  selector: 'corr-restriction-lookup',
  templateUrl: './restriction-lookup.component.html',
  styleUrls: ['./restriction-lookup.component.scss']
})
export class RestrictionLookupComponent extends CoreComponent
  implements OnInit, AfterViewInit {
  @ViewChild('lookupGrid') lookupGrid: DxDataGridComponent;
  @select(['common', 'restrictionListData']) ReslistDS$;

  params: any = {};
  dynamicLookupVisibleRes: boolean;
  collapsed = false;
  // lukupObject: LookupObject;
  inputLookupData$;
  lookupResDS: any;
  lookupTitle: string;

  restrictionDetailDto = [];
  restrictionDetailDto1;
  restrictionsSubscriber: any;

  popupWidth = 660;
  popupHeight = 540;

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

    this.restrictionsSubscriber = this.ReslistDS$.subscribe(corrdata => {
      if (corrdata != null) {
        this.restrictionDetailDto = [];
        this.restrictionDetailDto1 = corrdata;

        for (let i = 0; i < this.restrictionDetailDto1.length; i++) {
          if (
            this.restrictionDetailDto1[i].exceptionalRestrictions ||
            this.restrictionDetailDto1[i].generalRestrictions
          ) {
            this.restrictionDetailDto.push(this.restrictionDetailDto1[i]);
          }
        }

        console.log(this.restrictionDetailDto);
        // this.lookupGrid.instance.refresh();
      }
    });
  }

  ngOnDestroy() {
    this.restrictionsSubscriber.unsubscribe();
  }

  ngOnInit() {
    this.lookupTitle = 'Limit Restrictions';

    this.store.dispatch<any>(this.commonActions.showLookupRes());

    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisibleRes = this.store.getState().common.isShowLookupRes;
    });
  }

  ngAfterViewInit() {
    if (this.store.getState().common.inputData.actionUrl === '/slac') {
      this.store.dispatch<any>(this.commonActions.getSLaccommittedResLookup());
    } else {
      this.store.dispatch<any>(this.commonActions.getRestriction());
    }
  }

  OnInitCond = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  expandAll = () => {
    this.lookupGrid.instance.expandAll();
  };

  collapseAll = () => {
    this.lookupGrid.instance.collapseAll();
  };

  closePopupCond() {
    ////commentRemoved
    this.store.dispatch<any>(this.commonActions.hideLookupRes());
  }

  ViewAllRestriction() {
    if (
      this.store.getState().common.csLookupObject.lookupUrl ===
      '/limitcheck/restricts/'
    ) {
      this.store.dispatch<any>(
        this.commonActions.setLookupParamData(
          'CommittedRes',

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
          'CommittedRes',

          this.store.getState().common.inputData.sysSeq +
            '/commitedrestrictions/' +
            this.store.getState().common.LacListData[0].legalEntitySysSeq
        )
      );
    }
    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData('lookupUrlResActor', '/all')
    // );
    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData(
    //     'committedLimitLookup',

    //     this.store.getState().common.inputData.LimitExcessData.data.limitCheckWindowDto.dealViolationSysSeq + '/all'
    //   )
    // );
    this.store.dispatch<any>(this.commonActions.getRestriction());
  }
}
