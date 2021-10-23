import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreComponent } from './core.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import CustomStore from 'devextreme/data/custom_store';
import { FormGroup } from '@angular/forms';

@Component({
  template: ''
})
export class LookupComponent<T> extends CoreComponent
  implements OnInit, OnDestroy {
  gridData;
  params: any = {};
  gDetailForm: FormGroup;

  dynamicLookupVisible: boolean;
  collapsed = false;
  // lukupObject: LookupObject;
  inputLookupData$;
  lookupDS: any;
  lookupTitle: string;

  popupWidth = 660;
  popupHeight = 540;

  multiselection;
  multiSelectedDataArray: any = new Array();

  multiSelectedDataArrayForDelt: any = new Array();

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
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public title: string = ''
  ) {
    super(store, router, activatedRoute, commonActions);

    this.OnInit();
  }

  OnInit = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece
   * of code at different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains Core code of Lookup-component like initialize default variables,
   * initialize reactive form dataset or fill lookup etc.
   */

  ngOnInit() {
    this.lookupTitle = this.title + ' Lookup';
    this.lookupDS = new Object() as T;

    this.multiselection = this.store.getState().common.csLookupObject.multiselection;

    this.store.dispatch<any>(this.commonActions.showLookup());
    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisible = this.store.getState().common.isShowLookup;
      //  ////commentRemoved
      this.gInputData.lookupUrl = this.store.getState().common.csLookupObject.lookupUrl;
    });

    this.gLookupDS.store = new CustomStore({
      // key: 'sysSeq',

      load: (loadOptions: any) => {
        ////commentRemoved
        this.params.page = loadOptions.skip / loadOptions.take || 0;
        this.params.size = loadOptions.take || 5;
        this.params.requireTotalCount = loadOptions.requireTotalCount || true;
        this.params.requireGroupCount = loadOptions.requireGroupCount || false;

        // this.params.searchExpr = loadOptions.searchExpr
        // this.params.searchOperation = loadOptions.searchOperation
        // this.params.searchValue = loadOptions.searchValue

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
          // debugger;
          /*---------------------- mutli Selection Lookup Working --------------------------*/
          if (this.multiselection == true) {
            const targetFields = this.store
              .getState()
              .common.csLookupObject.targetFields.split(',');
            const lookupSelectedData = this.store.getState().common
              .csLookupObject.lookupArgs.forSendingDataToLookupDS;

            for (let i = 0; i < gridData.content.length; i++) {
              for (let j = 0; j < lookupSelectedData.length; j++) {
                if (
                  gridData.content[i][targetFields[0]] == lookupSelectedData[j]
                ) {
                  this.multiSelectedDataArray.push(gridData.content[i]);
                }
              }
            }
          }

          /*------------------------------------------- --------------------------------------------*/

          return {
            data: gridData.content || gridData || {},
            totalCount: gridData.totalElements || 0,
            groupCount: gridData.groupCount || 0,
            summary: gridData.summary || 0
          };
        }); // .then((data) => {//commentRemoved(data); return data;});
      }
    });
  }
  /*
The ngOnDestroy function is one of an Angular component's life-cycle methods.
A lifecycle hook that is called when a directive, pipe, or service is destroyed.
Use for any custom cleanup that needs to occur when the instance is destroyed.
This method destroy lookupDataSource of lookup-component
*/
  ngOnDestroy() {
    this.lookupDS = null;
  }
  /** A function that is executed when the widget's content is ready and each time the content is changed.
   * The ContentReady event raises each time the grid rendering is changed.
   * When you switch a cell into Edit mode, grid rendering is also changed partially
   * (a corresponding row is re-rendered) and so the event raises.
   * @param {e} Information about the event that caused the function's execution.
   */
  contentReady = e => {
    if (!this.collapsed) {
      this.collapsed = true;
      e.component.expandRow(['EnviroCare']);
    }
  };
  /**A function that is executed after a record is click.
   * this function provide us to select lookup data
   * @param {e} Information about the event that caused the function's execution.
   */
  selectRecord = e => {
    if (e.rowType === 'filter' || e.rowType === 'header') {
      return;
    }

    if (this.store.getState().common.csLookupObject.multiselection === true) {
      let sameSelection = 0;
      if (this.multiSelectedDataArray.length > 0) {
        this.multiSelectedDataArray.forEach(element => {
          if (element.sysSeq == e.data.sysSeq) {
            sameSelection++;
            return;
          }
        });
      }
      if (sameSelection == 0) {
        this.multiSelectedDataArray.push(e.data);
      }
    } else {
      const targetControls = this.store
        .getState()
        .common.csLookupObject.targetControls.split(',');
      const targetFields = this.store
        .getState()
        .common.csLookupObject.targetFields.split(',');

      const that = this;

      let i = 0;
      let sysSeq = -1;
      targetControls.forEach(element => {
        that.lookupDS[element.trim()] = e.data[targetFields[i].trim()];
        if (i == 0) {
          sysSeq = e.data[targetFields[i].trim()];
        }
        i++;
      });

      let onValChange = this.store.getState().common.csLookupObject
        .onValueChange;

      let fromComponent = this.store.getState().common.csLookupObject
        .fromComponent;
      console.log('METHOD', onValChange);
      if (onValChange) {
        console.log('METHOD FOUND -- ', fromComponent);
        onValChange({}, fromComponent, sysSeq);
      }

      this.closePopup();
    }
  };
  /************ Subscribed Observables to Unsubscribed ***********/
  inputData$;
  setInputData: (key, value) => void = this.contructAction(
    this.commonActions.setInputData
  );
  /** A closePopup function close the lookup component.
   * @param {e} Information about the event that caused the function's execution.
   */
  // accordionLevelDecrement() {
  //   // [
  //   this.store.dispatch(this.commonActions.decrementLevel());

  //   let previousAccordionSelectedIndex = this.store.getState().common.inputData
  //     .accordionSelectedIndexStack;
  //   if (previousAccordionSelectedIndex) {
  //     let getSelectedIndex = previousAccordionSelectedIndex.pop();

  //     this.store.dispatch(
  //       this.commonActions.setInputData(
  //         'accordionSelectedIndexStack',
  //         previousAccordionSelectedIndex
  //       )
  //     );
  //     this.store.dispatch(
  //       this.commonActions.setInputData('lastSelectedIndex', getSelectedIndex)
  //     );
  //   }
  //   // ]
  // }

  closePopup() {
    // this.accordionLevelDecrement();
    const lookupResultSet = this.store.getState().common.csLookupObject
      .lookupResultSet;

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(lookupResultSet, this.lookupDS)
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('IsClosePopup', true)
    );

    this.store.dispatch<any>(this.commonActions.hideLookup());

    this.inputLookupData$();

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(
        'lookupResultSet',
        'lookupResultSet'
      )
    );

    this.store.dispatch<any>(
      this.commonActions.setLookupParamData('multiselection', false)
    );
  }
  /**A noSelectionclosePopup function hide the lookup component.
   * @param {e} Information about the event that caused the function's execution.
   */

  noSelectionclosePopup = e => {
    if (this.store.getState().common.csLookupObject.multiselection === true) {
      this.selectFunc();
      this.closePopup();
    }

    // this.store.dispatch<any>(
    //   this.commonActions.setInputData('IsClosePopup', true)
    // );
    // this.decideAction();
  };

  decideAction() {
    let yes = this.store.getState().common.isShowLookup;
    if (yes == false) {
      this.store.dispatch<any>(this.commonActions.addLookupCounter());
    } else {
      this.store.dispatch<any>(this.commonActions.hideLookup());
    }
  }

  onselectmultiSelectedData(e) {
    this.multiSelectedDataArrayForDelt = new Array();

    if (e.target.selectedOptions.length <= 0) {
      return;
    } else {
      for (let i = 0; i < e.target.selectedOptions.length; i++) {
        for (let j = 0; j < this.multiSelectedDataArray.length; j++) {
          if (
            e.target.selectedOptions[i].value ==
            this.multiSelectedDataArray[j].sysSeq
          ) {
            this.multiSelectedDataArrayForDelt.push(
              e.target.selectedOptions[i].value
            );
          }
        }
      }
    }
  }

  multiSelectedDataUnselect() {
    for (let k = 0; k < this.multiSelectedDataArrayForDelt.length; k++) {
      this.multiSelectedDataArray.splice(
        this.multiSelectedDataArray.findIndex(
          i => i.sysSeq == this.multiSelectedDataArrayForDelt[k]
        ),
        1
      );
    }

    this.multiSelectedDataArrayForDelt = new Array();

    this.selectFunc();
  }

  multiSelectedDataUnselectAll() {
    this.multiSelectedDataArray = new Array();

    this.selectFunc();
  }

  multiSelectedDataSelect() {
    this.selectFunc();

    this.closePopup();
  }

  selectFunc() {
    this.lookupDS = new Object() as T;

    const targetControls = this.store
      .getState()
      .common.csLookupObject.targetControls.split(',');
    const targetFields = this.store
      .getState()
      .common.csLookupObject.targetFields.split(',');

    const that = this;

    let j = 0;
    targetControls.forEach(element => {
      let elementDataArray = [];
      for (let i = 0; i < this.multiSelectedDataArray.length; i++) {
        elementDataArray.push(
          this.multiSelectedDataArray[i][targetFields[j].trim()]
        );
      }

      that.lookupDS[element.trim()] = elementDataArray;
      j++;
    });
  }
}
