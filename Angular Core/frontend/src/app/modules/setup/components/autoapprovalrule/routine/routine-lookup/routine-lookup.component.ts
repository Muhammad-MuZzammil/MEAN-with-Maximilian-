import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';

import { Routine } from '../routine';
import { CommonActions } from '../../../../../../appstore/common/common.actions';
import { LookupComponent } from '../../../../../common/components/CoreScripts/lookup.component';
import { RatingActions } from '../../../../../../appstore/setup/Rating/rating.actions';
import { RoutineActions } from '../../../../../../appstore/setup/Routine/routine.actions';

@Component({
  selector: 'corr-routine-lookup',
  templateUrl: './routine-lookup.component.html',
  styleUrls: []
})
export class RoutineLookupComponent extends LookupComponent<Routine>
  implements OnInit, OnDestroy {
  @select(['common', 'csListData']) listDS$;
  obsListDS: any;
  routineList = [];
  selectedIndex;
  lookupRowObj = [];
  lookupGridData;
  parentSysSeq;
  isSelectedAll = true;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public routineActions: RoutineActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Routine'
    );
  }
  ngOnInit() {
    this.obsListDS = this.listDS$.subscribe(data => {
      this.routineList = data;
      console.log(this.routineList, 'routineList------------------>');
    });
    this.parentSysSeq = this.store.getState().common.inputData.sysSeq;

    // //commentRemoved(this.parentSysSeq, 'parentSysSeq');
    super.ngOnInit();
    const gridData = this.store.getState().common.csLookupObject.lookupGridData;
    console.log(gridData, 'gridData=====>');
  }
  selectRecord = event => {
    //commentRemoved(event.row);
    if (event.row) {
      this.multipleSelection(event);
    } else {
      this.selectAll();
    }
  };
  ngOnDestroy() {
    this.obsListDS.unsubscribe();
    super.ngOnDestroy();
  }
  selectAll() {
    this.lookupGridData = this.store.getState().common.csLookupObject.lookupGridData;
    //commentRemoved(this.store.getState().common.csLookupObject.lookupGridData);
    if (this.isSelectedAll) {
      this.routineList = [];
      for (let i = 0; i < this.lookupGridData.content.length; i++) {
        var multipleLookupObj = {
          sysSeq: null,
          autoApprovalRuleSysSeq: this.parentSysSeq,
          wfLimitCheckRoutineSysSeq: this.lookupGridData.content[i].sysSeq,
          routineSysSeq: this.lookupGridData.content[i].sysSeq
        };
        this.routineList.push(multipleLookupObj);
      }
      // //commentRemoved(this.rrVal);
      this.isSelectedAll = false;
    } else {
      this.isSelectedAll = true;

      this.routineList = [];
      // //commentRemoved(this.rrVal);
    }
  }

  multipleSelection(event) {
    //commentRemoved(event.row);

    if (event.row && !event.row.isSelected) {
      this.isSelectedAll = true;
      // console.log("kane------------------>");

      // //commentRemoved(event.data);
      let index = this.routineList.findIndex(
        i => i.wfLimitCheckRoutineSysSeq === lookupObj.wfLimitCheckRoutineSysSeq
      );
      this.routineList.splice(index, 1);
    }
    var lookupObj = {
      sysSeq: null,
      autoApprovalRuleSysSeq: this.parentSysSeq,
      wfLimitCheckRoutineSysSeq: event.data.sysSeq
      // routineSysSeq: event.data.sysSeq
    };

    if (event.row && event.row.isSelected) {
      this.isSelectedAll = true;
      this.routineList.push(lookupObj);
    }
  }
  select() {
    let uniqueRoutineList = [];
    for (let i = 0; i < this.routineList.length; i++) {
      const element = this.routineList[i];
      if (uniqueRoutineList.includes(element.wfLimitCheckRoutineSysSeq)) {
        this.routineList.splice(i, 1);
        i--;
      } else {
        uniqueRoutineList.push(element.wfLimitCheckRoutineSysSeq);
      }
    }
    console.log(this.routineList, 'routineList------------------>');

    this.store.dispatch<any>(
      this.routineActions.setUcrLookupParamData(this.routineList)
    );
    this.store.dispatch<any>(
      this.routineActions.associateRecord(this.routineList)
    );
    this.routineList = [];

    this.closePopup();
  }
}
