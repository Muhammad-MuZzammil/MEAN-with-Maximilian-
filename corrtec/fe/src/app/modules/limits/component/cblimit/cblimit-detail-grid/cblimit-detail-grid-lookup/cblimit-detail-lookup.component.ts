import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { GlobalLimit, cbLookupGrid } from '../cblimit-detail-grid';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import CustomStore from 'devextreme/data/custom_store';
import { CommonComponent } from './../../../common/common.module';
@Component({
  selector: 'corr-cblimit-reservation-lookup',
  templateUrl: './cblimit-detail-lookup.component.html'
})
export class CblimitReservationLookupComponent
  extends LookupComponent<cbLookupGrid>
  implements OnInit {
  incomingSearchText: string = this.store.getState().common.csLookupObject
    .lookupArgs.searchedText;
  gridIntermediateDS = [];
  gridDataSource = [];
  shdTempList = [];
  commonComponent: CommonComponent;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route, '');
  }
  ngOnInit() {
    this.lookupTitle =
      this.title + this.store.getState().common.inputData.resTypelookupTitle;
    this.lookupDS = new Object() as cbLookupGrid;
    this.store.dispatch<any>(this.commonActions.showLookup());
    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisible = this.store.getState().common.isShowLookup;
      //  ////commentRemoved
      this.gInputData.lookupUrl = this.store.getState().common.csLookupObject.lookupUrl;
    });

    this.gLookupDS.store = new CustomStore({
      // key: 'sysSeq',

      load: (loadOptions: any) => {
        this.params.page = loadOptions.skip / loadOptions.take || 0;
        this.params.size = loadOptions.take || 5;
        this.params.requireTotalCount = loadOptions.requireTotalCount || true;
        this.params.requireGroupCount = loadOptions.requireGroupCount || false;

        if (loadOptions.sort) {
          this.params.sort = loadOptions.sort;
        }
        if (loadOptions.filter) {
          this.params.filter = loadOptions.filter;
        }
        if (loadOptions.totalSummary) {
          this.params.totalSummary = loadOptions.totalSummary;
        }
        if (loadOptions.group) {
          this.params.group = loadOptions.group;
        }
        if (loadOptions.groupSummary) {
          this.params.groupSummary = loadOptions.groupSummary;
        }

        // if (loadOptions.groupSummary) {

        this.params.lookupArgs = this.store.getState().common.csLookupObject.lookupArgs;
        //  //commentRemoved(this.params);
        // }

        return Promise.all([
          this.store.dispatch<any>(this.commonActions.loadLookup(this.params))
        ]).then(() => {
          const gridData = this.store.getState().common.csLookupObject
            .lookupGridData;

          for (let i = 0; i < gridData.content.length; i++) {
            if (gridData.content[i].lmtEntitySysSeq != 100) {
              this.gridIntermediateDS.push(gridData.content[i]);
            }
          }
          // //--SHD_A--
          for (let j = 0; j < this.gridIntermediateDS.length; j++) {
            if (this.gridIntermediateDS[j].prntDETSysSeq != null) {
              //  //commentRemoved("filterLmtType: ",this.gridIntermediateDS[j].prntDETSysSeq)
              this.shdTempList.push(this.gridIntermediateDS[j]);
            }
          }

          for (let j = 0; j < this.gridIntermediateDS.length; j++) {
            var flag = false;
            for (let x = 0; x < this.shdTempList.length; x++) {
              if (
                parseInt(this.gridIntermediateDS[j].sysSeq) ==
                parseInt(this.shdTempList[x].prntDETSysSeq)
              ) {
                flag = true;

                break;
              }
            }
            if (flag == false) {
              this.gridDataSource.push(this.gridIntermediateDS[j]);
            }
          }
          // //---

          //   this.gridDataSource = this.commonComponent.filterCBLimit(gridData);
          ////commentRemoved("Data Source:",this.gridDataSource);
          return {
            data: this.gridDataSource || {},
            totalCount: gridData.totalElements || 0,
            groupCount: gridData.groupCount || 0,
            summary: gridData.summary || 0
          };
        });
      }
    });
  }
  setTextForSearchPanel(incomingSearchText: string) {
    this.incomingSearchText = incomingSearchText;
  }
  selectRecord = e => {
    // //commentRemoved(e)
    if (e.rowType === 'filter' || e.rowType === 'header') {
      return;
    }
    const targetControls = this.store
      .getState()
      .common.csLookupObject.targetControls.split(',');
    const targetFields = this.store
      .getState()
      .common.csLookupObject.targetFields.split(',');

    const that = this;

    let i = 0;

    //  ////commentRemoved

    targetControls.forEach(element => {
      that.lookupDS[element.trim()] = e.data[targetFields[i].trim()];
      i++;
    });

    if (e.columnIndex === 0) {
      this.setInputData('cbParentsysSeq', e.data.sysSeq);
    }

    //   //commentRemoved(this.lookupDS);
    // this.closePopup(this.lookupDS);
    this.closePopup();
  };
  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );
}
