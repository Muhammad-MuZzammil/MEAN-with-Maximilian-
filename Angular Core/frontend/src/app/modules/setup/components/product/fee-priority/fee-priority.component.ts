import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { ListComponent } from '../../../../common/components/CoreScripts/list.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { FeePriority } from './fee-priority';
import notify from 'devextreme/ui/notify';

@Component({
  selector: 'corr-fee-priority',
  templateUrl: './fee-priority.component.html',
  styleUrls: ['./fee-priority.component.scss']
})
export class FeePriorityComponent extends ListComponent<FeePriority>
  implements OnInit {
  j: number;
  gLocalListDS: any = new Object() as FeePriority;
  isUpdate: boolean;
  feePriorityList: any;

  feePriorityRank: any;

  id: number;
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
 * @param {router} 
 * @param {route} 
 */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of FeePriority-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */
  ngOnInit() {
    this.isUpdate = false;

    this.gListURL = '/feepriority';

    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );

    this.feePriorityList = this.getfeePriorityList();
    this.feePriorityRank = this.getfeePriorityRank();
  }

  /**
   * Data source of feePriorityList
   */

  getfeePriorityList = (): any => {
    return [
      { id: 1, val: 'Counter Party' },
      { id: 2, val: 'Country' },
      { id: 3, val: 'Product' },
      { id: 4, val: 'Region' },
      { id: 5, val: 'Risk Rating (IG) Tier' }
    ];
  };

  /**
   * Data source of setupPricingFor list
   */

  displayValue = id => {
    switch (id) {
      case '1':
        return 'Counter party';
      case '2':
        return 'Country';
      case '3':
        return 'Product';
      case '4':
        return 'Region';
      case '5':
        return 'Risk Rating (IG) Tier';
      default:
        return 'null';
    }
  };

  /**
   * Data source of feePriorityRank
   */

  getfeePriorityRank = (): any => {
    return [
      { id: 1, val: '1' },
      { id: 2, val: '2' },
      { id: 3, val: '3' },
      { id: 4, val: '4' },
      { id: 5, val: '5' }
    ];
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide to Save the record
   *
   */

  save = () => {
    this.j = 0;
    // tslint:disable-next-line:forin
    for (const i in this.gListDS) {
      if (
        this.gLocalListDS.setuppricingFor === this.gListDS[i].setuppricingFor
      ) {
        this.j = 1;
        //commentRemoved(this.j);
        break;
      }
      if (this.gLocalListDS.priority === this.gListDS[i].priority) {
        this.j = 2;
        //commentRemoved(this.j);
        break;
      }
    }

    if (this.j === 0) {
      this.store.dispatch<any>(
        this.commonActions.addChildRecord(this.gLocalListDS)
      );
      ////commentRemoved
      // notify('Add successfully', 'success', 3000);
      //this.gLocalListDS = null;
    }
    if (this.j === 1) {
      ////commentRemoved
      notify('Same Prioritry object already exist', 'success', 3000);
    }
    if (this.j === 2) {
      ////commentRemoved
      notify('Same Prioritry already exist', 'success', 3000);
    }
    /// this.store.dispatch<any>(this.commonActions.addRecord(this.gListDS));
    // notify('Add successfully', 'success', 3000);
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide  to Delete the record
   * @param {e} Information about the event that caused the function's execution.
   */

  delete = e => {
    // const currentRecord = this.dxDataList.instance.getSelectedRowsData();
    // if (
    //   currentRecord === null ||
    //   currentRecord === undefined ||
    //   currentRecord[0] === undefined
    // ) {
    //   return;
    // }

    // this.store.dispatch<any>(
    //   this.commonActions.deleteChildRecord(currentRecord[0].sysSeq)
    // );

    if (e.data.sysSeq === null || e.data.sysSeq === undefined) {
      return;
    }
    this.store.dispatch<any>(
      this.commonActions.deleteChildRecord(e.data.sysSeq)
    );
    // notify('Deleted successfully', 'success', 3000);

    // this.gLocalListDS = null;
  };

  deleteAll = () => {};

  /**This action is enable after performing  Modify / verified action.
   * this function provide  to Update the record
   */

  update = () => {
    ////commentRemoved
    this.store.dispatch<any>(
      this.commonActions.updateChildRecord(this.gLocalListDS)
    );
    // notify('Updated successfully', 'success', 3000);
    this.isUpdate = false;
  };

  /**A loadData function that is executed after a record  is updated in Lookup.
   * this function provide us to loadData in lookup.
   * @param {e}
   */

  loadData = (e): void => {
    this.isUpdate = true;
    //commentRemoved(e);
    this.gLocalListDS = e.key;

    //commentRemoved(this.gListDS);
  };
  /**This action is enable after performing Create New / Modify action.
   * its check if there is any record exist then load first record of current grid, otherwise
   * move to Grid Component
   */

  clear = () => {
    this.gLocalListDS.sysSeq = null;
    this.gLocalListDS.setuppricingFor = null;
    this.gLocalListDS.priority = null;
    this.isUpdate = false;
  };
  /**
   * For customizing DevExtreme DataGrid Toolbar
   * @param e  Information about the event that caused the function's execution.
   */

  onToolbarPreparing(e) {
    e.toolbarOptions.items.unshift(
      {
        location: 'after',
        template: ' '
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'arrowleft',
          onClick: this.showGrid
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'plus',
          onClick: this.save
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'edit',
          onClick: this.update
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'clear',
          onClick: this.clear
        }
      }
    );
  }
}
