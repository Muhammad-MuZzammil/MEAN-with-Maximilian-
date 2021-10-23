import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { CounterParty } from '../counterparty';
import CustomStore from 'devextreme/data/custom_store';

@Component({
  selector: 'corr-counterparty-lookup',
  templateUrl: './counterparty-lookup.component.html',
  styleUrls: []
})
export class CounterpartyLookupComponent extends LookupComponent<CounterParty>
  implements OnInit {
  incomingSearchText: string = this.store.getState().common.csLookupObject
    .lookupArgs.searchedText;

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

  *Super
 * @param {store}
 * @param {commonActions} 
 * @param {activatedRoute} 
 * @param {router} 
 * @param {route} 
 */

  dataSource = [];
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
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
      'Counter Party'
    );
    this.store.dispatch<any>(this.commonActions.setHostReference(false));
  }
  ngOnInit() {
    this.lookupTitle = this.title + ' Lookup';
    this.lookupDS = new Object() as CounterParty;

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

          // let distparam = this.store.getState().common.inputData
          //   .distLookupPrams;
          // ////commentRemoved

          // for (let i = 0; i < gridData.content.length; i++) {
          //   if (distparam == 'I') {
          //     if (gridData.content[i].isInsurer == 1) {
          //       this.dataSource.push(gridData.content[i]);
          //     }
          //   } else if (distparam == 'P') {
          //     if (gridData.content[i].isUndrWrter == 1) {
          //       this.dataSource.push(gridData.content[i]);
          //     }
          //   } else if (distparam == 'G') {
          //     if (gridData.content[i].isGntr == 1) {
          //       this.dataSource.push(gridData.content[i]);
          //     }
          //   } else {

          //     break;
          //   }
          // }
          // distparam = '';
          this.dataSource = gridData.content;
          return {
            data: this.dataSource || {},

            totalCount: gridData.totalElements || 0,
            groupCount: gridData.groupCount || 0,
            summary: gridData.summary || 0
          };
        });
      }
    });
  }

  closePopup() {
    ////commentRemoved
    //   //commentRemoved(this.store.getState().common.csLookupObject.lookupResultSet);
    const lookupResultSet = this.store.getState().common.csLookupObject
      .lookupResultSet;
    ////commentRemoved().common.csDetailData);
    this.store.dispatch<any>(
      this.commonActions.setLookupParamData(lookupResultSet, this.lookupDS)
    );

    ////commentRemoved().common.csDetailData);
    this.store.dispatch<any>(
      this.commonActions.setInputData('IsClosePopup', true)
    );

    this.store.dispatch<any>(this.commonActions.hideLookup());

    this.inputLookupData$();
    this.store.dispatch<any>(this.commonActions.setHostReference(true));
  }
  /** Setting the value of incomingSearchText in counterparty-lookup.component.html search-panel */
  setTextForSearchPanel = (incomingSearchText: string) => {
    this.incomingSearchText = incomingSearchText;
    if (this.store.getState().common.csLookupObject.lookupArgs != undefined) {
      this.incomingSearchText = this.store.getState().common.csLookupObject.lookupArgs.searchedText;
    }
  };
}
