import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver,
  OnDestroy,
  Inject,
  ViewChildren,
  QueryList,
  AfterViewInit
} from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';

import { NgRedux, select } from '@angular-redux/store';

import { FormGroup } from '@angular/forms';
import { analyzeAndValidateNgModules } from '@angular/compiler';

import notify from 'devextreme/ui/notify';

import { CommonActions } from 'app/appstore/common/common.actions';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';

import { DxAccordionComponent } from 'devextreme-angular';

import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { DealLock } from 'app/modules/operations/components/common/deallock';

import { ComponentItem } from '../Host/component-host-item';
import { LookupHostDirective } from '../Host/lookup-host.directive';
import { DynamicLookupComponent } from '../Lookups/dynamic-lookup.component';
import { TableEnums } from '../../enums-constants/table-enum.enum';
import {
  TaskConstant,
  enmFolderCode
} from '../../enums-constants/task-const.const';
import {
  clearLookupData,
  getlookupData,
  itemClick
} from '../../../../modules/common/components/Lookups/auto-lookup-functions';

import { CoreComponent } from './core.component';
import { flattenStyles } from '@angular/platform-browser/src/dom/dom_renderer';
import { AccordianItemComponent } from '../accordian-item/accordian-item.component';

/*
if (!/localhost/.test(document.location.host)) {
    enableProdMode();
}*/

@Component({
  template: ''
})
export class DetailComponent<T> extends CoreComponent
  implements OnInit, OnDestroy, AfterViewInit {
  //work for accordian

  @ViewChildren('bubblebar') bubblebar;

  // @ViewChildren('bubblebar') bubblebar: QueryList<HTMLElement>;
  @ViewChildren(AccordianItemComponent) accordians: QueryList<
    AccordianItemComponent
  >;
  selectindex = '0';
  bubbleBarArr = [];
  accordiansObjArr = [];
  bubbleBarObjArr = [];

  //work for accordian

  @select(['common', 'isNewRecord']) isNewRecord$;
  @select(['common', 'csDetailData']) detailDS$;
  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  @select(['common', 'isShowLookup']) isLookup$;
  @select(['common', 'lookupCounter']) lookupCounter$;
  @select(['common', 'errormsg']) $errorMsg: any;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  /** userDetailData Observable contains User Custom Details data */
  @select(['userData', 'userDetailData']) userData$: any;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  @ViewChild(DxAccordionComponent) dataAccordion: DxAccordionComponent;
  obsIsNewRecord: any;
  obsDetailDS: any;
  obsAutoLookupDS: any;
  obsAutoLookupDS1: any;
  autoLookupStatus: any;
  obsLookupResultSet: any;
  lookupsData: any;
  isFeeAmntGrtrThnMaxTrxAmnt = false;
  gLabelLocation: string;
  gReadOnly: boolean;
  gShowColon: boolean;
  gMinColWidth: number;
  gColCount: number;
  gWidth: any;
  multipleValue = false;
  parentUrl: any = '';

  submitted = false;
  gDetailForm: FormGroup;
  gDetailDS: any;

  DetailDS: any;
  hideShowLookup = false;
  lstHideShowLookup = {};
  gListURL: string;
  gActionbuttonTarget: any;
  gActionbuttonVisible = false;
  gActionSelected: TaskConstant;
  gActionDS: any;
  isDisplayBasicInfo = false;
  selectedIndex = 0;

  autoLookupDS: any;

  selectedSubTab: string;
  lookupComponents: ComponentItem[];

  ctrlDisabled = '';
  ctrlIsValid = true;
  ctrlReadOnly = '';
  ctrlVisible = true;
  ctrlValidationError = {};

  maxDate: Date = new Date();

  clearLookupData: any;
  sub: any;
  count: number;
  lookupData: any;
  formName: any;
  detailName: any;
  /************ Patters ***********/
  // password = '';

  // alphaPattern: any = /^[A-Za-z0-9 ]+$/;
  // nonDigitPattern: any = /^[^0-9]+$/;
  // phonePattern: any = /^\+\s*1\s*\(\s*[02-9]\d{2}\)\s*\d{3}\s*-\s*\d{4}$/;
  // phoneRules: any = {
  //   X: /[02-9]/
  // }

  regExpressions: any = regExpressions;

  /************ Subscribed Observables to Unsubscribed ***********/
  inputData$;
  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );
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
  Super
 * @param {store}
*@param {commonActions}
 * @param {activatedRoute}
 */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute
  ) {
    super(store, router, activatedRoute, commonActions);
    this.clearLookupData = clearLookupData;

    this.formName = 'gDetailForm';
    this.detailName = 'gDetailDS';
    this.gLabelLocation = 'left';
    this.gReadOnly = false;
    this.gShowColon = true;
    this.gMinColWidth = 300;
    this.gColCount = 2;
    // this.isRequest = true;
    this.gIsNew = false;
    this.gDetailDS = this.gModelObject;
    this.selectedSubTab = 'subTab0';
    this.lookupLevel = this.store.getState().common.lookupLevel;
    this.obsIsNewRecord = this.isNewRecord$.subscribe(data => {
      this.gIsNew = data;
    });

    this.sub = this.isLookup$.subscribe(data => {
      ////commentRemoved
      this.store.dispatch<any>(
        this.commonActions.setInputData('LOOKUPDATA', data)
      );
      setTimeout(() => {
        this.isShowLookupSubscriber(data);
      }, 0);
      this.lookupCounter$.subscribe(data => {
        setTimeout(() => {
          this.isShowLookupSubscriber(false);
        }, 0);
      });
    });

    this.lookupsData = [];
    this.count = 0;
    this.obsDetailDS = this.detailDS$.subscribe(dataoriginal => {
      // ;
      if (dataoriginal) {
        const data = dataoriginal[dataoriginal.length - 1];
        this.gDetailDS = new Object() as T;
        this.gActionDS = [];
        this.initializeDataSet();
        // //commentRemoved(data);
        if (data && data.sysSeq) {
          this.gDetailDS = data;
          this.store.dispatch<any>(
            this.commonActions.setInputData('versionNo', data.versionNo)
          );
          console.log('isDeactivated', data.status);
          this.store.dispatch<any>(
            this.commonActions.setInputData(
              'isDeactivated',
              data.status === 120
            )
          );
          this.gActionSelected = TaskConstant.EMPTY;
          let currentStatus = data.status;
          if (data.secStatus) {
            currentStatus = data.secStatus;
          }

          this.gActionDS = this.getSelectActions(currentStatus);
          this.explicitLock(data.secStatus);
          this.sortAction(this.gActionDS);
          // ////commentRemoved>' + data.status);
          this.initializeDataSet();
        }
      }
    });

    this.obsAutoLookupDS = this.autoLookupDS$.subscribe(data => {
      this.autoLookupDS = data.content;
    });
    this.obsLookupResultSet = this.lookupResultSet$.subscribe(data => {
      // ////commentRemoved
      if (data === 'lookupResultSet' || data === undefined) {
        return;
      }
      ////commentRemoved(data);
      this.gDetailDS = this.UpdateDataSet(this.gDetailDS, data);

      this.initializeDataSet();
    });
  }

  // clearLookupData(name, map) {
  //   // //commentRemoved(this.gDetailForm.controls[name].value)

  //   let mapObject = map[name];

  //   //commentRemoved(mapObject, 'MAPOBJECT');
  //   let controls = mapObject[0].split(',');
  //   //commentRemoved(this.gDetailForm.controls);
  //   //commentRemoved(controls);
  //   //commentRemoved(controls[1], this.gDetailForm.controls[controls[1].trim(1)]);
  //   //commentRemoved(this.gDetailForm);
  //   let value = this.gDetailForm.controls[controls[1].trim()];
  //   if (name && value && (value.value === null || value.value === '')) {
  //     for (let index = 0; index < controls.length; index++) {
  //       const element = controls[index];
  //       if (this.gDetailForm.controls[controls[index].trim()])
  //         this.gDetailForm.controls[element.trim()].setValue('');
  //     }
  //   }
  // }
  ngAfterViewInit() {}
  itemClick(event, name, map) {
    //commentRemoved(event.itemData + 'Item Click', name);
    let mapObject = map[name];

    let controls = mapObject[0].split(',');
    let fields = mapObject[1].split(',');
    //commentRemoved(event.itemData, fields, controls);

    for (let index = 0; index < fields.length; index++) {
      const element = fields[index].trim();
      // //commentRemoved(
      //   controls[index].trim(),
      //   element,
      //   event.itemData[element.trim()]
      // );
      if (this.gDetailForm.controls[controls[index].trim()]) {
        this.gDetailForm.controls[controls[index].trim()].setValue(
          event.itemData[element.trim()]
        );
        this.gDetailDS[controls[index].trim()] = event.itemData[element.trim()];
      }
    }
    this.gDetailDS = this.gDetailForm.value;
    //commentRemoved(this.gDetailDS, 'FORM DATA TO GDETAILDATA');
  }

  testFilter(val, lookupControlsMap) {
    console.log(lookupControlsMap);
    let arrValues = this.store.getState().common.csAutoLookupData;
    let arr = arrValues.content;
    let targetControls = lookupControlsMap[0].split('');
    let sourceControls = lookupControlsMap[1].split('');

    let pickedOrNot = arr.filter(
      alias => alias[sourceControls[1].trim()] === val
    );

    if (pickedOrNot.length > 0) {
      // everything's fine. return no error. therefore it's null.
      this.autoLookupStatus = 'VALID';
    } else {
      //there's no matching selectboxvalue selected. so return match error.
      this.autoLookupStatus = 'INVALID';
      notify('NOT FOUND');
      for (let index = 0; index < sourceControls.length; index++) {
        const element = targetControls[index].trim();
        this.gDetailForm.controls[element].setValue('');
        this.gDetailDS[element] = '';
      }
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
  };

  getlookupData = (lookupUrlParam: any = {}, event, additionalUrl?) => {
    if (
      lookupUrlParam.lookupUrl !== this.lookupData &&
      event.value.length > 0
    ) {
      getlookupData(
        lookupUrlParam,
        event,
        this.store,
        this.commonActions,
        additionalUrl
      );

      this.lookupData = lookupUrlParam.lookupUrl;
    }

    // ////commentRemoved121 ');
    // this.count++;
    // if (
    //   this.count === 1 &&
    //   event.value.length === 1 &&
    //   lookupUrlParam.lookupUrl !== this.lookupData
    // ) {
    //   ////commentRemoved
    //   //commentRemoved(event.value, 'length');
    //   this.store.dispatch<any>(
    //     this.commonActions.loadAutoLookup({
    //       filter: lookupUrlParam,
    //       lookupUrl: `/${lookupUrlParam.lookupUrl}`,
    //       ConditionObjUrl: additionalUrl
    //     })
    //   );

    //   this.lookupData = lookupUrlParam.lookupUrl;
    //   //commentRemoved(lookupUrlParam, 'uurrrllll');
    // }
    // if (event.value.length === 0) {
    //   this.count = 0;
    // }
  };

  /**Actions list is sorted in alphabetical order*/
  sortAction(gActionDS) {
    if (gActionDS) {
      gActionDS.sort(function(a, b) {
        var nameA = a.action.toLowerCase(),
          nameB = b.action.toLowerCase();
        if (nameA < nameB)
          //sort string ascending
          return -1;
        if (nameA > nameB) return 1;
        return 0; //default return value (no sorting)
      });
    }
  }

  isShowLookupSubscriber(data) {
    // ;
    let yes = this.store.getState().common.inputData.IsClosePopup;
    //commentRemoved(yes, 'YES', this.hideShowLookup, this.lookupLevel);
    if (data === false && yes) {
      //commentRemoved(this.lstHideShowLookup, 'LOOKUPS');

      let stack = this.store.getState().common.inputData.lookupStack;
      ////commentRemoved
      if (stack && stack.length > 0) {
        let element = stack.pop().split(',');
        //commentRemoved(element, typeof element[0]);
        // //commentRemoved(
        //   Number.parseInt(element[0]),
        //   this.lookupLevel,
        //   Number.parseInt(element[0]) == this.lookupLevel
        // );
        // ;
        if (
          (element[1].includes('D') &&
            element[2] == window.location.pathname.split('/').pop(),
          this.hideShowLookup && yes)
        ) {
          if (Number.parseInt(element[0]) == this.lookupLevel) {
            this.store.dispatch<any>(
              this.commonActions.setInputData('lookupStack', stack)
            );
            this.store.dispatch<any>(
              this.commonActions.forLookupLevel(
                this.store.getState().common.lookupLevel - 1
              )
            );
            this.hideShowLookup = false;
            yes = false;
            this.store.dispatch<any>(
              this.commonActions.setInputData('IsClosePopup', false)
            );
            // //commentRemoved(
            //   'MINUS HUA',
            //   Number.parseInt(element[0]),
            //   this.lookupLevel,
            //   Number.parseInt(element[0]) == this.lookupLevel
            // );

            this.lstHideShowLookup[this.lookupLevel] = false;
          } else {
            stack.push(element.join(','));
          }
        } else {
          stack.push(element.join(','));
        }
      } else {
        this.lstHideShowLookup = [];
      }

      //this.lstHideShowLookup[] = false;

      //this.lstHideShowLookup[this.lookupLevel] = false;
      //commentRemoved(this.lstHideShowLookup, 'LOOKUPS');
    }
  }

  initializeDataSet = () => {};

  /** The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */
  ngOnDestroy() {
    ////commentRemoved
    // this.accordiansArrSubscription.unsubcribe()
    // this.bubblebarArrSubscription.unsubcribe()
    this.lookupHost = null;
    this.gDetailDS = {};
    this.store.dispatch<any>(this.commonActions.forLookupLevel(1));
    this.obsIsNewRecord.unsubscribe();
    this.obsDetailDS.unsubscribe();
    this.obsAutoLookupDS.unsubscribe();
    // this.obsAutoLookupDS1.unsubscribe();
    this.obsLookupResultSet.unsubscribe();
  }
  /**A function that is executed when user cancel record from detail component .
   * its return first sysSeq of current grid.
   *
   */
  getFirstSysSeq = (): number => {
    const gridData = this.store.getState().common.csGridData.content; // this.getClientStorage(this.datasource);

    if (gridData.length > 0) {
      return gridData[0].sysSeq;
    } else {
      return 0;
    }
  };
  /**This method get detail when click on any record in the list
   *the check where the data is belong any specific group or not
   * @param {e} Information about the event that caused the function's execution.
   */
  getDetail = () => {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    const { sysSeq } = this.store.getState().common.inputData;
    //commentRemoved(sysSeq, 'check');
    //commentRemoved(this.gDetailDS, 'Detail');
    //commentRemoved(this.store.getState().common.inputData.sysSeq, 'Value');
    // //commentRemoved(
    //   this.store.getState().common.inputData.sysSeq,
    //   'test ---->>> sysSeq'
    // );
    if (this.store.getState().common.inputData.sysSeq !== 0) {
      // //commentRemoved(this.constructor, 'HERE...');
      this.store.dispatch<any>(this.commonActions.getDetail(this.constructor));
    } else {
      this.create();
    }

    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  /**This method check the privilege when user login the system
   * @param {number} tsk  information about the task that caused the function's execution.
   */

  checkPrv = (tsk: number) => {
    let stt = this.store.getState().login.sysTableTask;
    const tbl = this.store.getState().common.inputData.tableId;
    //  //commentRemoved(tbl);

    let prvFlag = false;
    let stsFlag = false;
    stt = stt.filter(node => {
      return node.tblId === tbl && node.tskId === tsk;
    });

    if (stt.length > 0) {
      stsFlag = stt[0].appStatus.split(',').includes('10');
      prvFlag = true;
    }

    return prvFlag && stsFlag;
  };

  /**Not in use
   * @param {pFilter,pLookupUrl}
   */

  toggleActions = () => {
    // //commentRemoved(e);
    // this.gActionbuttonTarget = e.srcElement;
    this.gActionbuttonVisible = true;
  };

  /** this function fiter action based on user privelege and current record status.
   *
   * @param status current record status like Entered, Modify, Verified etc.
   */
  getSelectActions(status) {
    // let stsFlag = false;
    // ////commentRemoved
    const actionList = [
      // { prvValue : 0, action: '' },
      { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: -9899, action: this.corrLocalize(TaskConstant.REFRESH) },
      { prvValue: 10, action: this.corrLocalize(TaskConstant.CREATENEW) },
      { prvValue: 30, action: this.corrLocalize(TaskConstant.VERIFY) },
      { prvValue: 20, action: this.corrLocalize(TaskConstant.UPDATE) },
      { prvValue: -1, action: this.corrLocalize(TaskConstant.SAVE) },
      { prvValue: -0.1, action: this.corrLocalize(TaskConstant.CANCEL) },
      { prvValue: 40, action: this.corrLocalize(TaskConstant.DELETE) },
      { prvValue: 250, action: this.corrLocalize(TaskConstant.ACTIVATE) },
      { prvValue: 50, action: this.corrLocalize(TaskConstant.DEACTIVATE) },
      { prvValue: 210, action: this.corrLocalize(TaskConstant.REVERTCHANGES) },
      { prvValue: 620, action: this.corrLocalize(TaskConstant.SUBMIT) },
      { prvValue: 1100, action: this.corrLocalize(TaskConstant.RESUBMIT) },
      { prvValue: 580, action: this.corrLocalize(TaskConstant.APPROVE) },
      { prvValue: 690, action: this.corrLocalize(TaskConstant.BOOK) },
      { prvValue: 650, action: this.corrLocalize(TaskConstant.DECLINE) },
      { prvValue: 610, action: this.corrLocalize(TaskConstant.REBOUND) },
      { prvValue: 710, action: this.corrLocalize(TaskConstant.MATURED) },
      { prvValue: 630, action: this.corrLocalize(TaskConstant.PULLBACK) },
      { prvValue: 730, action: this.corrLocalize(TaskConstant.RESERVELIMIT) },
      { prvValue: 640, action: this.corrLocalize(TaskConstant.UNBOUND) },
      { prvValue: 670, action: TaskConstant.SUBMIT_DIST_REQUEST },
      { prvValue: 680, action: TaskConstant.PULLBACK_DIST_REQUEST },
      { prvValue: 740, action: TaskConstant.RELEASE_DIST_REQUEST },
      { prvValue: 1180, action: TaskConstant.REJECT_DIST_REQUEST },
      { prvValue: 1060, action: this.corrLocalize(TaskConstant.ROLLBACK) },
      {
        prvValue: 970,
        action: this.corrLocalize(TaskConstant.UNRESERVE_LIMIT)
      },

      { prvValue: 3370, action: TaskConstant.DEAL_PERMITTED },
      { prvValue: 3380, action: TaskConstant.DEAL_DECLINE },

      // { prvValue: -9997, action: this.corrLocalize(TaskConstant.COMMENT) },
      {
        prvValue: 1780,
        action: this.corrLocalize(TaskConstant.INSERT_VIEW_COMMENTS)
      },
      {
        prvValue: 1510,
        action: this.corrLocalize(TaskConstant.VIEW_LIMIT_AVAILABILITY)
      },
      { prvValue: 1260, action: TaskConstant.DISTRIBUTE },
      {
        prvValue: 1190,
        action: this.corrLocalize(TaskConstant.EXCESS_APPROVAL_REQUEST)
      },

      {
        prvValue: 1210,
        action: this.corrLocalize(TaskConstant.APPROVE_EXCESS)
      },
      {
        prvValue: 1220,
        action: this.corrLocalize(TaskConstant.DECLINE_EXCESS)
      },
      {
        prvValue: 1200,
        action: this.corrLocalize(TaskConstant.PULLBACK_EXCESS_APPROVAL_REQUEST)
      },
      // {
      //   prvValue: 1990,
      //   action: this.corrLocalize(TaskConstant.REBOUNDRESERVELIMIT)
      // },
      { prvValue: 700, action: this.corrLocalize(TaskConstant.CANCELRECORD) },

      {
        prvValue: 660,
        action: this.corrLocalize(TaskConstant.MANUAL_LOCK_DEAL)
      },

      {
        prvValue: 5030,
        action: this.corrLocalize(TaskConstant.UNLOCK_MANUAL_LOCK_DEAL)
      },
      {
        prvValue: 720,
        action: this.corrLocalize(TaskConstant.VIEW_APPROVED_EXCEPTIONS)
      },
      {
        prvValue: 1280,
        action: this.corrLocalize(TaskConstant.FORCE_UNLOCK_MANUAL_LOCK_DEAL)
      },
      {
        prvValue: 1360,
        action: this.corrLocalize(TaskConstant.VALIDITY_OF_APPROVAL)
      }
    ];
    const actionListForBP = [
      { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: 10, action: this.corrLocalize(TaskConstant.CREATENEW) },
      { prvValue: 20, action: this.corrLocalize(TaskConstant.UPDATE) },
      { prvValue: 40, action: this.corrLocalize(TaskConstant.DELETE) }
    ];
    //;
    const stt = this.store.getState().login.sysTableTask;
    if (this.store.getState().common.inputData.tableId === TableEnums.NONE) {
      return actionListForBP;
    }
    //;
    const tbl = this.store.getState().common.inputData.tableId;
    // ////commentRemoved>' + status);

    const objectActions = stt.filter(node => node.tblId === tbl);
    // ////commentRemoved>' + objectActions.length);
    //;
    const objectActionsPerStatus1 = objectActions.filter(
      node => node.appStatus != null
    );
    // ////commentRemoved1------>' + objectActionsPerStatus1.length);

    const objectActionsPerStatus = objectActionsPerStatus1.filter(
      node =>
        node.appStatus.split(',').includes(String(status)) ||
        node.appStatus.split(',').includes('0')
    );

    const activateTask = this.corrLocalize(TaskConstant.ACTIVATE);
    const deActivateTask = this.corrLocalize(TaskConstant.DEACTIVATE);

    // ////commentRemoved>' + activateTask);

    // ////commentRemoved>' + objectActionsPerStatus.length);
    const arr2 = [];
    // const objectApplicableActions = actionList.forEach(node => {
    //   if (
    //     objectActionsPerStatus.find(n => n.tskId === node.prvValue) ||
    //     node.prvValue === -9999 ||
    //     (String(status) === '120' && node.prvValue === 50 && node.action === activateTask) ||
    //     (String(status) === '120' && node.prvValue === 10)
    //   ) {
    //     arr2.push(node);
    //     //////commentRemoved(status) === '120' && node.prvValue === 50 && node.action === activateTask);
    //   }
    // });

    const objectApplicableActions = actionList.forEach(node => {
      if (
        objectActionsPerStatus.find(n => n.tskId === node.prvValue) ||
        node.prvValue === -9999 ||
        node.prvValue === -9899
      ) {
        arr2.push(node);
      }
    });

    // //commentRemoved(arr2);

    if (String(status) !== '120') {
      // ////commentRemoved> if ((String(status) !== 120');
      const arr3 = arr2.filter(
        n => !(n.prvValue === 50 && n.action === activateTask)
      );
      // //commentRemoved(arr3);
      return arr3;
    }

    if (String(status) === '120') {
      // ////commentRemoved> if ((String(status) !== 120');
      const arr3 = arr2.filter(
        n => !(n.prvValue === 50 && n.action === deActivateTask)
      );
      // //commentRemoved(arr3);
      return arr3;
    }

    // ////commentRemoved2 --->' + arr2.length);
    //return arr2;
    // const actionList2 = actionList.reduce((arr, cv, index) => {
    //   const stt2 = stt.filter(node => {
    //     return (
    //       (node.tblId === tbl && node.tskId === cv.prvValue) ||
    //       cv.prvValue === 0 ||
    //       cv.prvValue === -9999
    //     );
    //   });
    //   // //commentRemoved(stt2);
    //   if (stt2.length > 0) {
    //     ////commentRemoved>' + stt2[0].appStatus);
    //     stsFlag = stt2[0].appStatus.split(',').includes(status);
    //     arr.push(
    //       actionList.filter(actionNode => {
    //         return actionNode.prvValue === cv.prvValue; // && stsFlag;
    //       })[0]
    //     );
    //   }
    //   // //commentRemoved(arr);
    //   return arr;
    // }, []);

    // switch (status) {
    //   case 10:
    //     return actionList.filter(action => {
    //       return (
    //         action.action !== this.corrLocalize(TaskConstant.ACTIVATE) &&
    //         action.action !== this.corrLocalize(TaskConstant.DEACTIVATE)
    //       );
    //     });
    //   case 20:
    //   case 30:
    //     return actionList.filter(action => {
    //       return action.action !== this.corrLocalize(TaskConstant.ACTIVATE);
    //     });

    //   case 120:
    //     return actionList.filter(action => {
    //       return action.action !== this.corrLocalize(TaskConstant.DEACTIVATE);
    //     });

    //   default:
    //     return actionList;
    // }

    //return actionList2;
  }

  /**
   * This function get action list and FolderCode
   * based on that filter action list
   */
  getActionListBasedOnFolderCode(actionList, fldrcode) {
    if (actionList != undefined || actionList != null) {
      if (actionList.length > 2) {
        let removeActionList = [];
        removeActionList.push(740);
        removeActionList.push(1180);
        //removeActionList.push(-9997);
        removeActionList.push(1260);

        if (this.store.getState().common.inputData.backsearch != true) {
          removeActionList.push(-9799);
        }
        if (this.gDetailDS.isResrvLmt === 1) {
          removeActionList.push(630);
        }
        switch (fldrcode) {
          case enmFolderCode.ENTERED:
            removeActionList.push(640);
            break;
          case enmFolderCode.PENDING_DISTRIBUTION:
            //we want these action in this queue that's why we are removing from
            // RemoveList Queue
            // removeActionList.splice(removeActionList.indexOf(740), 1);
            // removeActionList.splice(removeActionList.indexOf(1180), 1);
            // removeActionList.splice(removeActionList.indexOf(1260), 1);
            if (
              this.store.getState().common.inputData.tableId !==
              TableEnums.DISTRIBUTION
            ) {
              removeActionList = [];
              actionList = [
                {
                  prvValue: -9999,
                  action: this.corrLocalize(TaskConstant.BACK)
                },
                {
                  prvValue: -9899,
                  action: this.corrLocalize(TaskConstant.REFRESH)
                },
                {
                  prvValue: 1780,
                  action: this.corrLocalize(TaskConstant.INSERT_VIEW_COMMENTS)
                },
                {
                  prvValue: 1510,
                  action: this.corrLocalize(
                    TaskConstant.VIEW_LIMIT_AVAILABILITY
                  )
                },
                { prvValue: 740, action: TaskConstant.RELEASE_DIST_REQUEST },
                { prvValue: 1180, action: TaskConstant.REJECT_DIST_REQUEST },
                { prvValue: 1260, action: TaskConstant.DISTRIBUTE }
              ];
            }
            break;

          case enmFolderCode.TRANS_EXCESS_APP:
            removeActionList.push(10);
            removeActionList.push(10);
            removeActionList.push(1780);
            removeActionList.push(1190);
            removeActionList.push(1200);
            removeActionList.push(1360);
            break;

          case enmFolderCode.PENDING_APPROVAL:
            removeActionList.push(1210);
            removeActionList.push(1220);
            removeActionList.push(3370);
            removeActionList.push(3380);
            break;
          case enmFolderCode.REBOUNDED:
            removeActionList.push(10);
            removeActionList.push(20);
            removeActionList.push(40);
            removeActionList.push(1100);
            break;
          // case enmFolderCode.BOOKED:
          //   removeActionList.splice(removeActionList.indexOf(-9997), 1);
          //   break;
          // case enmFolderCode.APPROVED:
          //   removeActionList.splice(removeActionList.indexOf(-9997), 1);
          //   break;
          // case enmFolderCode.MATURED_AND_PAID:
          //   removeActionList.splice(removeActionList.indexOf(-9997), 1);
          //   break;
          case enmFolderCode.PENDING_NOTFCTN_TRANS:
            removeActionList.splice(removeActionList.indexOf(1260), 1);
            break;
        }

        for (let i = 0; i < actionList.length; i++) {
          if (removeActionList.includes(actionList[i].prvValue)) {
            actionList.splice(i, 1);
            i--;
          }
        }

        return actionList;
      }
    }
    return actionList;
  }

  /**A create function is executed When perform create new action.
   * this function provide us to create the new record and initialized the dataset
   * with its default value based on privilege.
   */

  create = () => {
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    // this.gIsNew = true;
    this.gDetailDS = new Object() as T;
    this.initializeDataSet();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));

    if (
      this.store.getState().common.inputData.tableId === TableEnums.DISTRIBUTION
    ) {
      this.Down(1);
    } else {
      this.Down(0); // fixation for bug no 870....Performing the New action for any record does not take display view to the Detail
    }
    // this.gDetailDS.rateUnit = 1;
  };

  /**This action is enable after performing Create New / Modify action.
   * its check if there is any record exist then load first record of current grid, otherwise
   * move to Grid Component
   */
  clear = () => {
    this.gDetailDS = new Object() as T;
    this.initializeDataSet();
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));

    // this.gDetailDS.rateUnit = 1;
  };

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
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  get f() {
    return this.gDetailForm.controls;
  }
  expandAccordion() {
    ////commentRemoved
    if (this.dataAccordion.items.length != 0) {
      // this.dataAccordion.multiple=true;
      this.multipleValue = true;
      for (var i = 0; i < this.dataAccordion.items.length; i++) {
        this.dataAccordion.instance.expandItem(i);
      }
    }

    ////commentRemoved
  }

  collapseAccordion() {
    // debugger;
    if (this.dataAccordion.items.length != 0) {
      //this.dataAccordion.multiple=false;
      // this.dataAccordion.selectedIndex=0;
      this.multipleValue = false;
      this.selectedIndex = 0;
      for (var i = 0; i < this.dataAccordion.items.length; i++) {
        this.dataAccordion.instance.collapseItem(i);
      }
    }
  }

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    this.store.dispatch<any>(this.commonActions.errormsg(null));
    //commentRemoved(e, 'submit--->');

    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        ////commentRemoved!');
        return;
      }

      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;
      ////commentRemoved(this.gDetailDS);

      this.gDetailDS.isReferrerRequired = this.gDetailDS.isReferrerRequired
        ? 1
        : 0;
      this.gDetailDS.dayLightSaving = this.gDetailDS.dayLightSaving ? 1 : 0;

      this.gDetailDS.colReduceFromTransAmount = this.gDetailDS
        .colReduceFromTransAmount
        ? 1
        : 0;
      this.save();
      //this.collapseAccordion();
      this.submitted = false;

      return;
    }

    //commentRemoved(this.gActionSelected);
    switch (this.gActionSelected) {
      // dispatch(this.errormsg('Client-side error occured.'));

      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          //  this.expandAccordion();
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;

        this.save();
        this.submitted = false;
        //this.collapseAccordion();
        break;

      case this.corrLocalize(TaskConstant.REFRESH):
        this.submitted = false;
        if (this.gDetailForm.invalid) {
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.getDetail();
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          //this.expandAccordion();
          return;
        }

        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.update();
        this.submitted = false;
        //this.collapseAccordion();
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }

    // this.submitted = true;
    // if (this.gDetailForm.invalid) {
    //   return;
    // }
    // this.gDetailDS = this.gDetailForm.value;

    // if (e.toLowerCase() === 'save') {
    //   this.save();
    // } else {
    //   this.update();
    // }
    // this.submitted = false;
  }

  getDetailScreenCountMap() {
    return {
      postedPaymentAmount: 2,
      postedPaymentAmountCv: 2,
      inProcessPaymentAmount: 2,
      inProcessPaymentAmountCv: 2,
      inProcessCreditDealAmount: 2,
      inProcessCreditDealAmountCv: 2,
      linkedCreditDealAmount: 2,
      linkedCreditDealAmountCv: 2,
      guarantorAmountCv: 2,
      collateralAmountCv: 2
    };
  }

  showGrid = () => {
    const moduleUrl = this.store.getState().menu.currentModule;
    this.router.navigate(
      [AppLinks.BASE_APP_URL + moduleUrl + this.currentObjectUrl],
      { skipLocationChange: false }
    );
    this.store.dispatch(this.commonActions.errormsg('NULL'));
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide to Save the record
   *
   */
  save = () => {
    // save() {
    //   ;
    ////commentRemoved4);
    this.store.dispatch<any>(
      this.commonActions.addRecord(this.gDetailDS, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    this.store.dispatch<any>(this.commonActions.setIsNewFromMenu(false));
  };

  /**This action is enable after performing  Modify / verified action.
   * this function provide  to Update the record
   */

  update = () => {
    ////commentRemoved
    this.store.dispatch<any>(
      this.commonActions.updateRecord(this.gDetailDS, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    // notify('Updated successfully', 'success', 3000);
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide  to Delete the record
   */

  delete = () => {
    //////commentRemoved

    // this.store.dispatch<any>(this.commonActions.deleteRecord());

    return Promise.all([
      this.store.dispatch<any>(this.commonActions.deleteRecord())
    ]).then(() => {
      if (!this.store.getState().common.isActionError) {
        setTimeout(() => {
          this.store.dispatch<any>(this.commonActions.isNewRecord(true));
          this.showGrid();
          this.store.dispatch<any>(this.commonActions.isNewRecord(false));
        }, 100);
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    });

    // notify('Deleted successfully', 'success', 3000);
  };
  /**This action is enable after performing Entered / Modify action.
   * this function provide  to verify the record
   *
   */
  verify = () => {
    this.store.dispatch<any>(this.commonActions.verifyRecord(this.constructor));
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    // notify('Verified successfully', 'success', 3000);
  };

  revertchanges = () => {
    this.store.dispatch<any>(this.commonActions.revertRecord(this.constructor));
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  /** A activate function is executed When perform create new action..
   * this function provide to activate the record
   */

  activate = () => {
    this.store.dispatch<any>(
      this.commonActions.activateRecord(this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    // notify('Activated successfully', 'success', 3000);
  };

  /** This action is enable after performing Verified action.
  * this function provide to deactivate the record

   */

  deactivate = () => {
    this.store.dispatch<any>(
      this.commonActions.deactivateRecord(this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    // notify('Deactivated successfully', 'success', 3000);
  };
  /**
   * this is action change status to submitted
   */

  // submit = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
  //       isBidDeal: this.gDetailDS.isBidDeal ? this.gDetailDS.isBidDeal : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       bidTrxSysSeq: this.gDetailDS.bidTrxSysSeq
  //         ? this.gDetailDS.bidTrxSysSeq
  //         : null,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.submitRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  /**
   * this is action change status to re-submit
   */

  // resubmit = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
  //       isBidDeal: this.gDetailDS.isBidDeal ? this.gDetailDS.isBidDeal : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       bidTrxSysSeq: this.gDetailDS.bidTrxSysSeq
  //         ? this.gDetailDS.bidTrxSysSeq
  //         : null,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.resubmitRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // /**
  //  * this is action change status to decline
  //  */

  // decline = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.declineRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  /**This is chnage status from awaiting permission to permitted */
  // permitDeal = () => {
  //   let data = {
  //     stringData: {},
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo
  //     },

  //     longData: {
  //       sysSeq: this.gDetailDS.sysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       status: this.gDetailDS.status
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.permitRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // /**Release Manual lock  */
  // releaseManualLock = () => {
  //   let data = {
  //     stringData: {},
  //     intData: {
  //       status: this.gDetailDS.status,
  //       lockId: this.gDetailDS.lockId
  //     },
  //     longData: {
  //       sysSeq: this.gDetailDS.sysSeq,
  //       secStatus: this.gDetailDS.secStatus
  //     }
  //   };
  //   this.store.dispatch<any>(
  //     this.commonActions.releaseDealLock(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };
  // /**This is chnage status from awaiting permission to decline deal*/
  // declineDeal = () => {
  //   let data = {
  //     stringData: {},
  //     intData: {},

  //     longData: {
  //       sysSeq: this.gDetailDS.sysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       status: this.gDetailDS.status
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.declineDealRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  /**
   * this is action change status to rebound
   */

  // rebound = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.reboundRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // book = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.bookRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // approve = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   } else {
  //     if (this.gDetailDS.isBidDeal === 0)
  //       prntDealSysSeq = this.gDetailDS.bidTrxSysSeq;
  //   }

  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
  //       isBidDeal: this.gDetailDS.isBidDeal ? this.gDetailDS.isBidDeal : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     },
  //     resrvSelected: false,
  //     statusDescr: this.gDetailDS.statusDescr
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.approveRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // cancelRecord = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
  //       isDetached: this.gDetailDS.isDetached ? this.gDetailDS.isDetached : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.cancelRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // pullBack = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };
  //   this.store.dispatch<any>(
  //     this.commonActions.pullBackRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // matured = () => {
  //   let prntDealSysSeq = null;
  //   let prntDealTypeSysSeq = this.gDetailDS.trxType == 'T' ? 1 : 3;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       dealTypeSysSeq: prntDealTypeSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };
  //   this.store.dispatch<any>(
  //     this.commonActions.maturedRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // pullbackDlDistReq = () => {
  //   let data = {
  //     stringData: {},
  //     intData: {
  //       status: this.gDetailDS.status
  //     },
  //     longData: {
  //       sysSeq: this.gDetailDS.sysSeq,
  //       secStatus: this.gDetailDS.secStatus
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.pullbackDlDistReqRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };
  // releaseDlDistReq = () => {
  //   let data = {
  //     stringData: {},
  //     intData: {},
  //     longData: {
  //       sysSeq: this.gDetailDS.sysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       status: this.gDetailDS.status
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.releaseDlDistReqRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // rejectDlDistReq = () => {
  //   let data = {
  //     stringData: {},
  //     intData: {},
  //     longData: {
  //       sysSeq: this.gDetailDS.sysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       status: this.gDetailDS.status
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.rejectDlDistReqRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };
  // reserveLimit = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.reserveLimitRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // reboundReserveLimit = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.reboundWithReserveRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // unbound = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0,
  //       isResrvLmt: this.gDetailDS.isResrvLmt
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.unboundRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // unboundwithReserve = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.unboundRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  // unReserve = () => {
  //   let prntDealSysSeq = null;
  //   if (this.gDetailDS.prntDlType) {
  //     prntDealSysSeq = this.gDetailDS.trxPbSysSeq
  //       ? this.gDetailDS.trxPbSysSeq
  //       : this.gDetailDS.trxSysSeq;
  //   }
  //   let data = {
  //     stringData: {
  //       prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
  //     },
  //     intData: {
  //       versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
  //     },
  //     longData: {
  //       leSysSeq: this.gDetailDS.leSysSeq,
  //       sysSeq: this.gDetailDS.sysSeq,
  //       prntDealSysSeq: prntDealSysSeq,
  //       trxSysSeq: prntDealSysSeq,
  //       secStatus: this.gDetailDS.secStatus,
  //       lstActnStatus: this.gDetailDS.lstActnStatus
  //         ? this.gDetailDS.lstActnStatus
  //         : 0
  //     }
  //   };

  //   this.store.dispatch<any>(
  //     this.commonActions.unreserveRecord(data, this.constructor)
  //   );
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  rollBack = () => {
    let prntDealSysSeq = null;
    if (this.gDetailDS.prntDlType) {
      prntDealSysSeq = this.gDetailDS.trxPbSysSeq
        ? this.gDetailDS.trxPbSysSeq
        : this.gDetailDS.trxSysSeq;
    }
    let data = {
      stringData: {
        prntDlType: this.gDetailDS.prntDlType ? this.gDetailDS.prntDlType : null
      },
      intData: {
        versionNo: this.gDetailDS.versionNo ? this.gDetailDS.versionNo : 0
      },
      longData: {
        leSysSeq: this.gDetailDS.leSysSeq,
        sysSeq: this.gDetailDS.sysSeq,
        prntDealSysSeq: prntDealSysSeq,
        trxSysSeq: prntDealSysSeq,
        secStatus: this.gDetailDS.secStatus,
        lstActnStatus: this.gDetailDS.lstActnStatus
          ? this.gDetailDS.lstActnStatus
          : 0
      }
    };

    this.store.dispatch<any>(
      this.commonActions.rollbackRecord(data, this.constructor)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  /************* Call Selected Actions From Combo **********************/

  /** this function fiter action based on user privelege and current record status.
   *
   */
  goSelectedAction = () => {
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.BACK):
        this.store.dispatch<any>(
          this.commonActions.setInputData('hideAccordianHtml', false)
        );

        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case this.corrLocalize(TaskConstant.REFRESH):
        this.getDetail();
        break;

      case this.corrLocalize(TaskConstant.CREATENEW):
        this.create();
        console.log('Create me aya');
        // this.store.dispatch<any>(this.commonActions.setInputData("hideAccordianHtml",false))
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case this.corrLocalize(TaskConstant.DELETE):
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.delete();
        break;

      case this.corrLocalize(TaskConstant.CLEAR):
        this.clear();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case this.corrLocalize(TaskConstant.ACTIVATE):
        this.activate();
        break;

      case this.corrLocalize(TaskConstant.DEACTIVATE):
        this.deactivate();
        break;

      case this.corrLocalize(TaskConstant.VERIFY):
        this.verify();
        break;

      case this.corrLocalize(TaskConstant.REVERTCHANGES):
        this.revertchanges();
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    }
  };

  invokeFormSubmit = submitType => {};

  /*************************Lookups Methods *****************************/

  /**this method use to perform for displaying loopkup from Lookup Component. when user
  click on any lookup, it takes two parameter (lookupId lookupArgs) and using this
  parameter systems load lookup component.
  * @param {lookupId, lookupArgs}  information about the event that caused the function's execution.
  * @return the lookup component
   */
  // accordionLevelIncrement() {
  //   this.store.dispatch(this.commonActions.incrementLevel()); //will increase accordion level

  //   let accordianStack = []; // for selected Index

  //   if (this.store.getState().common.inputData.accordionSelectedIndexStack) {
  //     accordianStack = this.store.getState().common.inputData
  //       .accordionSelectedIndexStack;
  //   }

  //   accordianStack.push(this.selectindex);
  //   this.store.dispatch(
  //     this.commonActions.setInputData(
  //       'accordionSelectedIndexStack',
  //       accordianStack
  //     )
  //   );
  //   // for keeping previous selectedIndex
  // }
  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    // this.accordionLevelIncrement();

    this.hideShowLookup = true;
    this.store.dispatch<any>(
      this.commonActions.forLookupLevel(
        this.store.getState().common.lookupLevel + 1
      )
    );
    ////commentRemoved
    this.lstHideShowLookup[this.lookupLevel] = true;
    let stack = this.store.getState().common.inputData.lookupStack;
    if (stack) {
      stack.push(
        this.lookupLevel + ',D,' + window.location.pathname.split('/').pop()
      );
    } else {
      stack = [];
      stack.push(
        this.lookupLevel + ',D,' + window.location.pathname.split('/').pop()
      );
    }
    //commentRemoved(stack, this.lookupLevel, 'LOOKUPS');
    this.store.dispatch<any>(
      this.commonActions.setInputData('lookupStack', stack)
    );

    setTimeout(() => {
      this.lookupData = '';
      this.store.dispatch<any>(this.commonActions.showLookup());
      const lookupIndex = this.lookupComponents.findIndex(element => {
        return element.componentId === lookupId;
      });

      this.loadLookupComponent(lookupIndex, lookupArgs);
    }, 0);
  };

  /**Not in use
   * @param {pFilter,pLookupUrl}
   */

  filterAutoLookup = (pFilter, pLookupUrl) => {
    this.store.dispatch<any>(
      this.commonActions.loadAutoLookup({
        filter: pFilter,
        lookupUrl: pLookupUrl
      })
    );
  };

  /**Not in use
   * @param {e}
   */

  updateTargetInfo = e => {
    // ////commentRemoved
    const targetControls = e.element.attributes['targetControls'].value.split(
      ','
    );
    const targetFields = e.element.attributes['targetFields'].value.split(',');
    const that = this;
    let i = 0;

    targetControls.forEach(element => {
      that.gDetailDS[element.trim()] = e.itemData[targetFields[i].trim()];
      i++;
    });
  };

  /**this method use to perform to manipulate dataset by adding lookup arguments or lookup data.
   * when user click on any lookup, it takes two parameter (lookupId lookupArgs) and using this
  parameter systems load lookup component.
  * @param {dataSet,lookupData}
  */

  UpdateDataSet = (dataSet, lookupData): any => {
    //////commentRemoved
    if (this.gDetailForm) {
      dataSet = this.gDetailForm.value;
    }
    const targetControls = this.store.getState().common.csLookupObject
      .targetControls;
    if (targetControls === undefined) {
      return dataSet;
    }

    // //commentRemoved(targetControls);
    // //commentRemoved(lookupData);
    targetControls.split(',').forEach(element => {
      dataSet[element.trim()] = lookupData[element.trim()];
    });

    return dataSet;
  };

  /****************************** END ************************************/

  //  showGrid = (pBackUrl) => {
  //     //this.router.navigate([pBackUrl], { skipLocationChange: false })
  //     this.router.navigate([AppLinks.BASE_APP_URL + AppLinks.SETUP_BASE + this.currentObjectUrl], { skipLocationChange: false })
  //   }

  valueChanged = e => {};

  ValidateInput = () => {
    alert('Validated in Detail');
  };

  onChangeFunctions = e => {
    // this.validateValue(e);
  };

  /** A function that is executed after the widget's value is changed.
   * To process a new form item value, you need to handle the fieldDataChanged event.
   * @param {e} information about the event that caused the function's execution.
   */

  validateValue = e => {
    /*switch (this.textMode) {
          case 'ALPHA':
              if (!e.value.match(this.alphaPattern)) {
                  this.ctrlValidationError = {message: 'Field cannot be empty'};
                  this.ctrlIsValid = true;
                  return;
              }

          break;

          case 'ALPHANUM':
              if (e.value.match('')) {}

          break;
      }*/

    this.ctrlValidationError = { message: '' };
    this.ctrlIsValid = true;
    return;
  };

  onFocusOutFunctions = e => {};

  onKeyPressFunctions = e => {};

  onPasteFunctions = e => {};
  Change(accoridion) {
    this.reSetbubbleCircleClass();
    if (this.selectedIndex >= 0)
      document.getElementsByClassName('bb_circle add-pointer')[
        this.selectedIndex
      ].className = 'bb_circle add-pointer bb_selected';
  }

  // reSetbubbleCircleClass() { this function tranfered into core.component
  //   const bb_object = document.getElementsByClassName('bb_circle add-pointer');
  //   for (let i = 0; i < bb_object.length; i++) {
  //     bb_object[i].className = 'bb_circle add-pointer';
  //   }
  // }
  //work for accordian

  moveUpAndDownIndex(arr, index) {
    let i = parseInt(index);
    this.BubbleBarFn(arr[i], i, true);
  }
  //work for accordian

  forwardIndex(arr, index) {
    let i = parseInt(index);
    this.BubbleBarFn(arr[i + 1], i + 1, true);
  }
  //work for accordian

  backwardIndex(arr, index) {
    let i = parseInt(index);
    this.BubbleBarFn(arr[i - 1], i - 1, true);
  }
  //work for accordian

  accordianItemClicked(bubbleBarObjArr, accordianArr, accordianObj) {
    // debugger;
    if (accordianObj.arrow !== 'clickAccordItem') {
      return;
    }
    // debugger;
    if (!accordianObj.isHidden) {
      this.reSetbubbleCircleClass();
      this.BubbleBarFn(bubbleBarObjArr[accordianObj.index], accordianObj.index);
    } else if (accordianObj.isHidden) {
      // if (accordianArr && accordianArr.toArray()) {
      //   accordianArr = accordianArr.toArray()
      // }
      this.reSetbubbleCircleClass();
      for (let i = 0; i < accordianArr.length; i++) {
        if (!accordianArr[i].isHidden) {
          this.BubbleBarFn(
            bubbleBarObjArr[accordianArr[i].index],
            accordianArr[i].index
          );
          break;
        } else if (accordianArr[i].isHidden) {
          let pObj = bubbleBarObjArr[accordianArr[i].index];
          if (pObj) {
            if (pObj.currentTarget) {
              pObj.currentTarget.className = 'bb_circle add-pointer ';
            } else if (pObj['nativeElement']) {
              console.log(pObj['nativeElement'], 'saad');

              pObj['nativeElement'].setAttribute(
                'class',
                'bb_circle add-pointer '
              );
            }
          }
        }
      }
    }
  }
  // alreadyClicked = false;
  //work for accordian

  BubbleBarFn(pObj, openIndex, args?) {
    // if (this.alreadyClicked) {
    //   this.alreadyClicked = false;
    //   return;
    // } else if (args) {
    //   this.alreadyClicked = true;
    // }

    console.log(pObj, 'saad');
    console.log(args, 'args');

    this.reSetbubbleCircleClass();

    if (pObj) {
      if (pObj.currentTarget) {
        pObj.currentTarget.className = 'bb_circle add-pointer bb_selected';
      } else if (pObj['nativeElement']) {
        console.log(pObj['nativeElement'], 'saad');

        pObj['nativeElement'].setAttribute(
          'class',
          'bb_circle add-pointer bb_selected'
        );
      }
    }
    this.Downward(openIndex);
  }

  Downward(index?) {
    if (index !== undefined) {
      this.selectindex = index;
      return;
    }
    // let selectindex = parseInt(this.selectindex);
    // selectindex = selectindex;
  }
  Upward(index?) {
    if (index) {
      this.selectindex = index;
      return;
    }
    let selectindex = parseInt(this.selectindex);
    selectindex = selectindex - 1;
  }
  BubbleBarClick(pObj, openIndex) {
    this.reSetbubbleCircleClass();

    pObj.currentTarget.className = 'bb_circle add-pointer bb_selected';

    this.Down(openIndex - 1);
  }
  Down(index?) {
    if (index !== undefined) {
      this.selectedIndex = index;
      return;
    }
    this.selectedIndex += 1;
  }
  Up(index?) {
    if (index) {
      this.selectedIndex = index;
      return;
    }
    this.selectedIndex -= 1;
  }
  reSetbubbleCircleClass() {
    console.log(this.bubblebar.toArray(), 'bubblebar');
    // const bb_object = document.getElementsByClassName('bb_circle add-pointer');
    // for (let i = 0; i < bb_object.length; i++) {
    // console.log("I",i,"SI",this.selectindex);
    // if(i === parseInt(this.selectindex)){
    //   continue;
    // }
    // bb_object[i].className = 'bb_circle add-pointer';
    // }

    this.bubblebar.toArray().map(bblObj => {
      // bblObj.nativeElement.className = 'bb_circle add-pointer';
      bblObj.nativeElement.setAttribute('class', 'bb_circle add-pointer');
    });
  }
  accordiansArrSubscription;
  bubblebarArrSubscription;
  createBubbleBar() {
    // debugger;
    if (this.accordians && this.accordians.changes) {
      console.log(this.accordians, this.accordians.changes, 'this.accordians');

      if (this.accordiansArrSubscription) {
      } else {
        this.accordiansArrSubscription = this.accordians.changes.subscribe(
          accordian => {
            console.log(accordian, 'accordian');

            this.bubbleBarArr = this.accordians.toArray();
            this.accordiansObjArr = this.accordians.toArray();

            console.log(this.accordians.toArray(), 'accordians');
          }
        );
      }

      if (this.bubblebarArrSubscription) {
        if (this.bubbleBarObjArr.length === this.bubblebar.length) {
          if (
            this.bubbleBarObjArr &&
            this.bubbleBarObjArr[this.selectindex] &&
            this.bubbleBarObjArr[this.selectindex].nativeElement
          ) {
            this.reSetbubbleCircleClass();
            console.log(
              this.store.getState().common.accordianLevel,
              this.selectindex,
              'accordianLevel'
            );

            this.bubbleBarObjArr[this.selectindex].nativeElement.setAttribute(
              'class',
              'bb_circle add-pointer bb_selected'
            );
          }
        }
      } else {
        this.bubblebarArrSubscription = this.bubblebar.changes.subscribe(
          bar => {
            this.reSetbubbleCircleClass();
            console.log(
              this.store.getState().common.accordianLevel,
              this.selectindex,
              'accordianLevel'
            );

            console.log(bar, 'bar');
            console.log(this.bubblebar, 'saad');

            this.bubbleBarObjArr = this.bubblebar.toArray();
            console.log(this.bubblebar.toArray(), 'saad');

            if (
              this.bubbleBarObjArr &&
              this.bubbleBarObjArr[this.selectindex] &&
              this.bubbleBarObjArr[this.selectindex].nativeElement
            )
              this.bubbleBarObjArr[this.selectindex].nativeElement.setAttribute(
                'class',
                'bb_circle add-pointer bb_selected'
              );
          }
        );
      }

      if (this.accordians && this.accordians.toArray()) {
        this.bubbleBarArr = this.accordians.toArray();
        this.accordiansObjArr = this.accordians.toArray();
        // for create  single bubbleBarObjArr and manage active colors

        this.bubbleBarObjArr = this.bubblebar.toArray();
        // if(this.bubbleBarObjArr && this.bubbleBarObjArr[this.selectindex] && this.bubbleBarObjArr[this.selectindex].nativeElement)
        // this.bubbleBarObjArr[this.selectindex].nativeElement.setAttribute('class','bb_circle add-pointer bb_selected')
      }
    }
  }
  // Deal Locking mechanism
  //Add Deallock while acquire any type of lock
  addDealLockData(lockid: number) {
    //
    let gDealLock = new Object() as DealLock;
    if (this.store.getState().common.inputData.sysSeq !== 0) {
      gDealLock.trxPbSysSeq = null;
      gDealLock.trxDistSysSeq = null;
      gDealLock.sysSeq = 0;
      gDealLock.trxSysSeq = this.gDetailDS.sysSeq;
      gDealLock.lockId = lockid;
      gDealLock.dlTypeSysSeq = 1;
      this.userData$.subscribe(usrData => {
        gDealLock.lockBySysSeq = usrData.sysSeq;
      });
      gDealLock.expireOn = new Date();
      gDealLock.lockOn = new Date();
      this.store.dispatch<any>(this.commonActions.addDealLockRecord(gDealLock));
    }
  }

  /** A function  is executed when a tab is clicked or tapped.
   * @param {id} id about the event that caused the function's execution.
   */

  selectSubTab = id => {
    const pObjTab = document.getElementById(id);
    const subTabs = document.getElementsByName('subTab');
    for (let i = 0; i < subTabs.length; i++) {
      subTabs[i].className = ' SubTabUnSelect';
    }

    if (id === 'subTab0') {
      // ////commentRemoved11');
      this.isDisplayBasicInfo = false;
    } else {
      // ////commentRemoved12');
      this.isDisplayBasicInfo = true;
    }
    pObjTab.className = '  SubTabSelect';
    this.selectedSubTab = pObjTab.id;
  };

  /**this method use to perform for displaying lookup from Lookup Component. when user
  click on any lookup, it takes two parameter (clickIndex lookupArgs) and using this
  parameter systems load lookup component.
  * @param {clickIndex, lookupArgs}  information about the event that caused the function's execution.
   */

  loadLookupComponent = (clickIndex, lookupArgs: any = {}) => {
    const componentItem = this.lookupComponents[clickIndex];
    const componentObject =
      componentItem.component === null
        ? DynamicLookupComponent
        : componentItem.component;
    const componentFactory = this.componentFactoryResolver.resolveComponentFactory(
      componentObject
    );
    ////commentRemoved=>>', this.lookupHost);
    const viewContainerRef = this.lookupHost.viewContainerRef;
    viewContainerRef.clear();

    const componentRef = viewContainerRef.createComponent(componentFactory);
    this.gDynamicComponents.push(viewContainerRef);

    // this.appState.setInputLookupData('actionUrl', componentItem.data.actionUrl);
    // this.SetCommonStoreObject('LookupParams', 'csLookupParamsObject', 'lookupUrl', componentItem.data.actionUrl);
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupResultSet',
        'lookupResultSet'
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'additionalUrl',
        componentItem.data.additionalUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'ConditionObjUrl',
        componentItem.data.ConditionObjUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupUrl',
        componentItem.data.lookupUrl
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'commentUrl',
        componentItem.data.commentUrl
      )
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'targetControls',
        componentItem.data.targetControls
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'targetFields',
        componentItem.data.targetFields
      )
    );
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'onValueChange',
        componentItem.data.onValueChange
      )
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'fromComponent',
        componentItem.data.fromComponent
      )
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('case', componentItem.data.case)
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('lookupArgs', lookupArgs)
    );
  };
  explicitLock(sec) {
    if (this.gDetailDS.isExplicitLock != undefined) {
      let currentUserSysSeq;
      this.userData$.subscribe(usrData => {
        currentUserSysSeq = usrData.sysSeq;
      });
      if (
        this.gDetailDS.isExplicitLock != undefined &&
        this.gDetailDS.isExplicitLock === 1 &&
        this.gDetailDS.lockBySysSeq === currentUserSysSeq
      ) {
        let index = this.gActionDS.findIndex(x => x.prvValue === 660);
        debugger;
        this.gActionDS.splice(index, 1, {
          prvValue: 5030,
          action: this.corrLocalize(TaskConstant.UNLOCK_MANUAL_LOCK_DEAL)
        });
        debugger;
        this.gDetailForm.controls['secStatusDescr'].setValue('Locked');
      } else if (
        this.gDetailDS.isExplicitLock != undefined &&
        this.gDetailDS.isExplicitLock === 1
      ) {
        this.gActionDS = this.getSelectActions(140);
        this.gDetailForm.controls['secStatusDescr'].setValue('Locked');
      }
    }
  }
}
