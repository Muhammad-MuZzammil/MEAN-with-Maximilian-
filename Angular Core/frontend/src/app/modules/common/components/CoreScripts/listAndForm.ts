import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver,
  OnDestroy,
  Inject,
  AfterViewInit
} from '@angular/core';

import notify from 'devextreme/ui/notify';
import { CoreComponent } from './core.component';
import { ComponentItem } from '../Host/component-host-item';
import { LookupHostDirective } from '../Host/lookup-host.directive';

import { ActivatedRoute, Router } from '@angular/router';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { DynamicLookupComponent } from '../Lookups/dynamic-lookup.component';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';
import { TaskConstant } from '../../enums-constants/task-const.const';
import { FormGroup } from '@angular/forms';
import { analyzeAndValidateNgModules } from '@angular/compiler';
import { TableEnums } from '../../enums-constants/table-enum.enum';
import { DxDataGridComponent } from 'devextreme-angular';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { CblimitinfoPriv } from 'app/modules/limits/component/cblimit/cblimitinfo';
import {
  clearLookupData,
  getlookupData,
  itemClick
} from '../../../../modules/common/components/Lookups/auto-lookup-functions';
/*
if (!/localhost/.test(document.location.host)) {
    enableProdMode();
}*/

@Component({
  template: ''
})
export class FormAndListComponent<T> extends CoreComponent
  implements OnInit, AfterViewInit, OnDestroy {
  //@select(['common', 'csListData']) listDS$;

  @select(['subtab', 'subtabDetailData']) subtabDetailData$;

  @select(['subtab', 'subtabListData']) listDS$;
  @select(['subtab', 'subtabShareListData']) listForLimitShareDS$;
  @select(['common', 'csLookupObject', 'listResultSet']) listLookupResultSet$;
  @select(['common', 'lookupCounter']) lookupCounter$;
  @select(['common', 'csAutoLookupData']) autoLookupDS$;
  @select(['common', 'csLookupObject', 'lookupResultSet']) lookupResultSet$;
  @select(['common', 'isShowLookup']) isLookup$;

  @ViewChild('dxDataList') dxDataList: DxDataGridComponent;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;
  hideShowLookup = false;
  gActionDS: any;
  obsListDetailDS: any;
  obsLookupResultSetListandDetail: any;

  childActionsList: any; //childAction
  childActionsListDefault: any; //childDefaultAction
  // gchildModuleId: number;

  subtabobsListDS: any;
  subtabLimitSharebsListDS: any;
  isSave: boolean;
  isUpdate: boolean;

  parentUrl: any = '';

  gListDetailForm: FormGroup;
  submitted = false;

  obsAutoLookupDS: any;

  autoLookupDS: any;
  gListDS;
  //gListDS: any = new Object() as T;
  gLimitShareListDS: any = new Object() as T;
  // debugger;
  gformDS: any = new Object() as T;
  // public childModuleId = '';
  gChildModuleId: number;

  regExpressions: any = regExpressions;

  clearLookupData: any;
  itemClick: any;
  count: number;
  lookupData: any;
  formName: any;
  detailName: any;
  sub: any;
  lookupComponents: ComponentItem[];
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
    public subtabActions: SubtabActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute, // public listFormBuilder: FormBuilder
    public childModuleId: number,
    public cblimitinfoPriv: CblimitinfoPriv //, // public childActionsList1: any, // public childActionsListDefault1: any
  ) {
    super(store, router, activatedRoute, commonActions);
    this.itemClick = itemClick;
    this.clearLookupData = clearLookupData;
    this.formName = 'gListDetailForm';
    this.detailName = 'gformDS';
    this.count = 0;
    this.childActionsList = cblimitinfoPriv.childActionsList;
    this.childActionsListDefault = cblimitinfoPriv.childActionsListDefault;
    this.childModuleId = childModuleId;
    this.lookupLevel = this.store.getState().common.lookupLevel;
    //this.hideShowLookup = false;
    ////commentRemoved
    //commentRemoved(this.lookupLevel, 'LOOKUP LEVEL');
    // this.obsAutoLookupDS = this.autoLookupDS$.subscribe(data => {
    //   //commentRemoved(data, 'DATA-->');
    //    ;
    //   this.autoLookupDS = data.content;

    //   //commentRemoved(this.autoLookupDS, 'Dataaaa');
    // });
    //  ;
    // //commentRemoved(a);
    ////commentRemoved(childModuleId);
    this.gChildModuleId = childModuleId;
    //this.gformDS = this.gModelObject;
    // var a= this.store.getState().common.inputData.sysSeq;

    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData(
    //     'lookupResultSet',
    //     'lookupResultSet'
    //   )
    // );

    this.sub = this.isLookup$.subscribe(data => {
      setTimeout(() => {
        this.isShowLookupSubscriber(data);
      }, 0);
    });

    this.lookupCounter$.subscribe(data => {
      setTimeout(() => {
        this.isShowLookupSubscriber(false);
      }, 0);
    });

    // this.isLookup$.subscribe(data => {
    //   if (data === false) {
    //     this.hideShowLookup = false;
    //   }
    // });

    this.obsLookupResultSetListandDetail = this.lookupResultSet$.subscribe(
      data => {
        //////commentRemoved
        if (data === 'lookupResultSet' || data === undefined) {
          return;
        }
        //    debugger
        this.gformDS = this.UpdateDetailDataSet(this.gformDS, data);
        // //commentRemoved(this.gformDS);
        this.initializeForListDataSet();
        // //commentRemoved(this.gListDetailForm.value);
      }
    );

    this.subtabobsListDS = this.listDS$.subscribe(data => {
      // //commentRemoved( "ListData", data);
      this.gListDS = data;
      //  this.initializeForListDataSet();
    });

    this.subtabLimitSharebsListDS = this.listForLimitShareDS$.subscribe(
      data => {
        //    ////commentRemoved
        //   //commentRemoved(this.store.getState().common.inputData.listsysSeq);
        if (
          this.store.getState().common.inputData.listsysSeq !== undefined &&
          this.store.getState().common.inputData.listsysSeq !== ''
        ) {
          this.gLimitShareListDS = data;
          //      //commentRemoved(this.gLimitShareListDS, 'aaaa');
        } else {
          this.gLimitShareListDS = null;
          //     //commentRemoved(this.gLimitShareListDS);
        }
        //    //commentRemoved(this.gLimitShareListDS);
        //  this.initializeForListDataSet();
      }
    );

    this.obsAutoLookupDS = this.autoLookupDS$.subscribe(data => {
      if (data) this.autoLookupDS = data.content; // this.UpdateDataSet(this.gDetailDS, data);
    });

    this.obsListDetailDS = this.subtabDetailData$.subscribe(data => {
      //debugger;
      if (data) {
        this.gformDS = data;
        this.initializeForListDataSet();
        this.store.dispatch<any>(
          this.commonActions.setInputData('subtabversionNo', data.versionNo)
        );
        let statusOfData = data.status;
        ////commentRemoved
        if (statusOfData === undefined)
          statusOfData = this.store.getState().common.csDetailData[0].status;
        if (statusOfData === undefined) statusOfData = this.getVersionNo();
        ////commentRemoved

        this.gActionDS = this.getChileSelectActions(statusOfData);
        console.log(this.gActionDS, 'sort');
        this.sortAction(this.gActionDS);
        // //commentRemoved(data);
      }
    });
  }

  isShowLookupSubscriber(data) {
    let yes = this.store.getState().common.inputData.IsClosePopup;
    //commentRemoved(yes, 'YES', this.hideShowLookup);
    if (data === false && yes) {
      // //commentRemoved(
      //   'hideShowLookup',
      //   this.hideShowLookup,
      //   this.gformDS.toString()
      // );
      // //commentRemoved(this.lstHideShowLookup, 'LOOKUPS', typeof this);

      let stack = this.store.getState().common.inputData.lookupStack;

      // ////commentRemoved
      if (stack && stack.length > 0) {
        let element = stack.pop().split(',');

        if (
          (element[1].includes('LF') &&
            element[2] == window.location.pathname.split('/').pop(),
          this.hideShowLookup && yes)
        ) {
          if (element[0] == this.lookupLevel) {
            ////commentRemoved
            this.store.dispatch<any>(
              this.commonActions.setInputData('lookupStack', stack)
            );
            this.lstHideShowLookup[this.lookupLevel] = false;
            // //commentRemoved(
            //   'MINUS HUA',
            //   window.location.pathname.split('/').pop(),
            //   this.hideShowLookup
            // );
            this.hideShowLookup = false;
            yes = false;
            this.store.dispatch<any>(
              this.commonActions.setInputData('IsClosePopup', false)
            );
            // //commentRemoved(
            //   'MINUS HUA',
            //   window.location.pathname.split('/').pop(),
            //   this.hideShowLookup
            // );
            this.store.dispatch<any>(
              this.commonActions.forLookupLevel(
                this.store.getState().common.lookupLevel - 1
              )
            );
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
      // //commentRemoved(this.lstHideShowLookup, 'LOOKUPS');
    }
  }

  /**
   * The getChileSelectActions function is one of combobox Action.
   * this method updated the status of selected Actions from combo
   * @param {status}
   */
  getVersionNo() {}
  getChileSelectActions(status) {
    debugger;
    // let stsFlag = false;
    // ;
    //debugger;
    let actionList = [];
    // debugger;
    if (status === undefined) {
      actionList = this.childActionsListDefault;
    } else {
      actionList = this.childActionsList;
    }
    //chuti ho gaye bhago...:P
    //  debugger;
    const stt = this.store.getState().login.sysTableTask;
    // if (this.store.getState().common.inputData.tableId === TableEnums.NONE) {
    //   return actionListForBP;
    // }
    const tbl = this.gChildModuleId;
    // ////commentRemoved>' + status);
    //debugger;
    const objectActions = stt.filter(node => node.tblId2 === tbl);
    // ////commentRemoved>' + objectActions.length);
    // debugger;
    const objectActionsPerStatus1 = objectActions.filter(
      node => node.appStatus != null
    );
    // ////commentRemoved1------>' + objectActionsPerStatus1.length);

    let objectActionsPerStatus: any;
    if (status === undefined) {
      objectActionsPerStatus = objectActionsPerStatus1;
    } else {
      objectActionsPerStatus = objectActionsPerStatus1.filter(
        node =>
          node.appStatus.split(',').includes(String(status)) ||
          node.appStatus.split(',').includes('0')
      );
    }

    // ////commentRemoved>' + activateTask);

    // ////commentRemoved>' + objectActionsPerStatus.length);
    let arr2 = [];

    const objectApplicableActions = actionList.forEach(node => {
      if (
        objectActionsPerStatus.find(n => n.tskId === node.prvValue) ||
        node.prvValue === -9999 ||
        node.prvValue === -1
      ) {
        arr2.push(node);
      }
    });

    // let arr3 = [];
    // arr3 =
    // arr2.forEach(element => {
    //   element.val = this.corrLocalize(element.val);
    // });

    return arr2;
  }

  /**
   *The ngOnInit function is one of an Angular component's life-cycle methods.
   *Life cycle methods (or hooks) in Angular components allow you to run a piece
   *of code at different stages of the life of a component.
   *The ngOnInit method is called shortly after the component is created.
   *This method cantains Core code of Grid-component like initialize default variables,
   *initialize reactive form dataset or fill grid etc.
   */

  ngOnInit() {
    this.setInputData('listsysSeq', '');
    // this.store.dispatch<any>(
    //   this.commonActions.setLookupParamData(
    //     'lookupResultSet',
    //     'lookupResultSet'
    //   )
    // );
    // this.gActionDS = this.getSelectActions();
  }
  /**The ngAfterViewInit function is one of an Angular component's life-cycle methods
   *A lifecycle hook that is called after Angular has fully initialized a component's view.
   *this method to handle any additional initialization tasks.
   */

  ngAfterViewInit() {
    // this.store.dispatch<any>(this.subtabActions.getList());
  }

  /** The ngOnDestroy function is one of an Angular component's life-cycle methods.
   *A lifecycle hook that is called when a directive, pipe, or service is destroyed.
   *Use for any custom cleanup that needs to occur when the instance is destroyed.
   *This method destroy DetailDataSet and lookuphost, and unsubcribe the NewRecord,
   * DetailDataSet,AutoLookupDataSet and LookupResultSet of detail-component
   */

  ngOnDestroy() {
    //////commentRemoved
    this.gListDS = null;
    this.gLimitShareListDS = null;
    this.gformDS = null;
    this.store.dispatch<any>(this.commonActions.forLookupLevel(1));
    //  this.obsAutoLookupDS.next();
    this.subtabLimitSharebsListDS.unsubscribe();
    this.subtabobsListDS.unsubscribe();
    this.obsAutoLookupDS.unsubscribe();
    this.obsLookupResultSetListandDetail.next();
    this.obsLookupResultSetListandDetail.unsubscribe();

    this.obsListDetailDS.unsubscribe();

    if (this.gListDetailForm != undefined) {
      this.gListDetailForm.disable();
    }
  }

  get l() {
    return this.gListDetailForm.controls;
  }

  /**
   * The initializeForListDataSet function is one to initialize the dataset in the form.
   * this method use to initializing the data
   */

  initializeForListDataSet = () => {};

  /**A create function is executed When perform create new action.
   * this function provide us to create the new record and initialized the dataset
   * with its default value based on privilege.
   */

  create = () => {
    // this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    // this.gIsNew = true;
    // debugger;
    this.gformDS = new Object() as T;
    this.initializeForListDataSet();
    this.isUpdate = false;
    this.submitted = false;
    this.isSave = true;
    this.gActionDS = this.getChileSelectActions(undefined);
    this.sortAction(this.gActionDS);
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  /** this function fiter action based on user privelege and current record status.
   *
   * @param status current record status like Entered, Modify, Verified etc.
   */

  getSelectActions = (): any => {
    return [
      { prvValue: -9999, val: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: 2, val: this.corrLocalize(TaskConstant.UPDATE) },
      { prvValue: 3, val: this.corrLocalize(TaskConstant.SAVE) },
      { prvValue: 4, val: this.corrLocalize(TaskConstant.CLEAR) },
      { prvValue: 5, val: this.corrLocalize(TaskConstant.VERIFY) },
      { prvValue: 6, val: this.corrLocalize(TaskConstant.REVERTCHANGES) },
      { prvValue: 7, val: this.corrLocalize(TaskConstant.DELETE) }
    ];
  };

  /**Actions list is sorted in alphabetical order*/
  sortAction(gActionDS) {
    if (gActionDS) {
      gActionDS.sort(function(a, b) {
        var nameA = a.val.toLowerCase(),
          nameB = b.val.toLowerCase();
        if (nameA < nameB)
          //sort string ascending
          return -1;
        if (nameA > nameB) return 1;
        return 0; //default return value (no sorting)
      });
    }
  }

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    // ////commentRemoved
    // //commentRemoved(
    //   this.gListDetailForm.controls.isLimitCap,
    //   '_+_+_+_+_+_+_+_+_+_+_+_+_+_'
    // );
    switch (e.itemData.prvValue) {
      case -9999:
        //   this.gLocalListDS = this.gListDetailForm.value;

        this.store.dispatch<any>(this.commonActions.isNewRecord(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.isNewRecord(false));
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case 490:
        if (this.isUpdate === true) {
          //   ////commentRemoved
          this.submitted = true;
          if (this.gListDetailForm.invalid) {
            return;
          }
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;

          this.update();

          this.create();
          this.submitted = false;
        } else {
          // notify(
          //   'New Record. Record is not present in the list',
          //   'success',
          //   3000
          // );
        }
        break;

      case 530:
        if (this.isUpdate === false) {
          // //commentRemoved(this.gformDS);

          this.submitted = true;
          if (this.gListDetailForm.invalid) {
            return;
          }

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;
          //  //commentRemoved(this.gformDS)
          this.save();
          this.create();

          this.submitted = false;
        } else {
          //  notify('Existing record', 'success', 3000);
        }
        break;

      case -1:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gformDS = this.gListDetailForm.value;

        this.create();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case 510:
        if (this.isUpdate === true) {
          //  ////commentRemoved

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;

          this.verify();
          this.create();
        } else {
          // notify( // //commentRemoved(this.gformDS);
          //   'New  // //commentRemoved(this.gformDS); the list',
          //   'succ // //commentRemoved(this.gformDS);
          //   3000
          // );
        }
        break;

      case 520:
        if (this.isUpdate === true) {
          //   ////commentRemoved

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;

          this.revertchanges();
          this.create();
        } else {
          // notify(
          //   'New Record. Record is not present in the list',
          //   'success',
          //   3000
          // );
        }
        break;

      case 500:
        if (this.isUpdate === true) {
          //  ////commentRemoved

          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          this.gformDS = this.gListDetailForm.value;

          this.delete();
          this.create();
        } else {
        }
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.gActionDS = this.getChileSelectActions(undefined);
        break;
    }
  }

  /************************* Lookups Methods ****************************/
  showAutolookup = (lookupId: string, e) => {
    this.store.getState().common.csAutoLookupParams.lookupArgs = {
      lookupUrl: lookupId
    };
    this.getlookupData(
      this.store.getState().common.csAutoLookupParams.lookupArgs,
      e
    );
  };

  getlookupData = (lookupUrlParam, event, additionalUrl?) => {
    this.count++;
    //  ;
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
  };

  /**this method use to perform for displaying loopkup from Lookup Component. when user
  click on any lookup, it takes two parameter (lookupId lookupArgs) and using this
  parameter systems load lookup component.
  * @param {lookupId, lookupArgs}  information about the event that caused the function's execution.
  * @return the lookup component
   */

  ShowLookup = (lookupId: string, lookupArgs: any = {}) => {
    // //commentRemoved(this.hideShowLookup, 'SHOW LOOKUP', this.gformDS.toString());
    this.hideShowLookup = true;
    // //commentRemoved(this.hideShowLookup, 'SHOW LOOKUP');
    this.store.dispatch<any>(
      this.commonActions.forLookupLevel(
        this.store.getState().common.lookupLevel + 1
      )
    );
    // ////commentRemoved
    this.lstHideShowLookup[this.lookupLevel] = true;
    let stack = this.store.getState().common.inputData.lookupStack;
    if (stack) {
      stack.push(
        this.lookupLevel + ',LF,' + window.location.pathname.split('/').pop()
      );
    } else {
      stack = [];
      stack.push(
        this.lookupLevel + ',LF,' + window.location.pathname.split('/').pop()
      );
    }

    // //commentRemoved(stack, this.lookupLevel, 'LOOKUPS');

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
    const targetControls = e.element.attributes['targetControls'].value.split(
      ','
    );
    const targetFields = e.element.attributes['targetFields'].value.split(',');
    const that = this;
    let i = 0;

    targetControls.forEach(element => {
      that.gformDS[element.trim()] = e.itemData[targetFields[i].trim()];
      i++;
    });
  };

  /**this method use to perform to manipulate dataset by adding lookup arguments or lookup data.
   * when user click on any lookup, it takes two parameter (lookupId lookupArgs) and using this
  parameter systems load lookup component.
  * @param {dataSet,lookupData}
  */

  UpdateDetailDataSet = (dataSet, lookupData): any => {
    if (this.gListDetailForm) {
      dataSet = this.gListDetailForm.value;
      //  //commentRemoved(dataSet);
      //  //commentRemoved(lookupData);
    }
    const targetControls = this.store.getState().common.csLookupObject
      .targetControls;
    if (targetControls === undefined) {
      return dataSet;
    }

    //debugger;
    targetControls.split(',').forEach(element => {
      dataSet[element.trim()] = lookupData[element.trim()];
    });

    return dataSet;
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
      this.commonActions.setLookupParamData('lookupArgs', lookupArgs)
    );
  };
  /****************************** Lookups Methods END ***************************/

  /**This action is enable after performing Create New / Modify action.
   * this function provide to Save the record
   *
   */

  save = () => {
    // this.store.dispatch<any>(this.commonActions.addRecord(this.gformDS));

    this.store.dispatch<any>(this.subtabActions.addRecord(this.gformDS));

    // this.store.dispatch<any>(
    //   this.commonActions.addChildRecord(this.gformDS)
    // );
    this.initializeForListDataSet();
    // this.gListDS = null;
  };

  /**This action is enable after performing  Modify / verified action.
   * this function provide  to Update the record
   */

  update = () => {
    this.store.dispatch<any>(this.subtabActions.updateRecord(this.gformDS));
    // notify('Updated successfully', 'success', 3000);
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide  to Delete the record
   */

  delete = () => {
    const currentRecord = this.dxDataList.instance.getSelectedRowsData();
    if (
      currentRecord === null ||
      currentRecord === undefined ||
      currentRecord[0] === undefined
    ) {
      return;
    }

    this.store.dispatch<any>(
      this.subtabActions.deleteRecord(
        currentRecord[0].sysSeq,
        this.gformDS.prntLmtVersionNo
      )
    );
    // notify('Deleted successfully', 'success', 3000);

    // this.initializeForListDataSet();
    this.create();
  };

  /**This action is enable after performing Entered / Modify action.
   * this function provide  to verify the record
   */
  verify = () => {
    this.store.dispatch<any>(
      this.subtabActions.verifyRecord(
        this.gformDS.sysSeq,
        this.gformDS.prntLmtVersionNo
      )
    );
  };

  /**A revertchanges function that is executed after a record  is Save in Lookup.
   * this function provide us to revertchanges the record in lookup.
   * and notify response After record is revert
   */

  revertchanges = () => {
    this.store.dispatch<any>(
      this.subtabActions.revertChanges(
        this.gformDS.sysSeq,
        this.gformDS.prntLmtVersionNo
      )
    );
  };

  getList() {
    this.store.dispatch<any>(this.subtabActions.getList());
  }

  /**A loadData function that is executed after a record  is updated in Lookup.
   * this function provide us to loadData in lookup.
   */

  loadData = (e): void => {
    // //commentRemoved(e);
    this.isUpdate = true;
    this.isSave = false;
    debugger;
    this.store.dispatch<any>(this.subtabActions.getDetail(e.key.sysSeq));
    // this.initializeForListDataSet();
  };
}
