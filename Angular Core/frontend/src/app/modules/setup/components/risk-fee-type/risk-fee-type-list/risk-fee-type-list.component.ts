import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { ListComponent } from '../../../../common/components/CoreScripts/list.component';
import { RiskFeeType } from '../risk-fee-type';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ComponentItem } from '../../../../common/components/Host/component-host-item';
import { RiskFeeTypeLookupComponent } from '../risk-fee-type-lookup/risk-fee-type-lookup.component';
import notify from 'devextreme/ui/notify';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { FormBuilder, Validators, FormGroup } from '@angular/forms';
import { empty } from 'rxjs';

@Component({
  selector: 'corr-risk-fee-type-list',
  templateUrl: './risk-fee-type-list.component.html',
  styleUrls: ['./risk-fee-type-list.component.scss']
})
export class RiskFeeTypeListComponent extends ListComponent<RiskFeeType>
  implements OnInit {
  @select(['common', 'csListData']) addlistDS$;
  // listActions: any;
  gActionDS: any;

  submitted = false;

  j: number;
  isUpdate: boolean;
  isInterestFee: any;
  isMandatory: any;
  gLocalListDS: any = new Object() as RiskFeeType;
  gAddLocalListDS: any = new Object() as RiskFeeType;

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

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.lookupResultSet$.subscribe(data => {
      this.gLocalListDS = this.UpdateDataSet(this.gLocalListDS, data);
    });
    // this.addlistDS$.subscribe((data) => {
    // this.gAddListDS = data;
    // });
  }

  ngAfterViewInit() {
    this.ngAfterChildViewInit();
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of region-list-component ,
   * Dispatch input data to store and initialize region list
   */

  ngOnInit() {
    this.gActionDS = this.getSelectActions();

    this.isUpdate = false;
    this.gListURL = '/applicablefee';

    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
    this.lookupComponents = [
      new ComponentItem('riskfeetypelookup', RiskFeeTypeLookupComponent, {
        lookupUrl: '/riskfeetype',
        targetControls:
          'riskFeeTypeSysSeq, riskFeeTypeCode, riskFeeTypeName,isInterestFee',
        targetFields: 'sysSeq, riskFeeTypeCode, riskFeeTypeName,isInterestFee'
      })
    ];

    this.gLocalListDS.isMandatory = 0;
  }

  /*----------------List Component Actions------------------*/
  /** this function fiter action based on user privelege and current record status.
   *
   * @param status current record status like Entered, Modify, Verified etc.
   */

  getSelectActions = (): any => {
    return [
      { id: 1, val: this.corrLocalize(TaskConstant.BACK) },
      { id: 2, val: this.corrLocalize(TaskConstant.UPDATE) },
      { id: 3, val: this.corrLocalize(TaskConstant.SAVE) },
      { id: 4, val: this.corrLocalize(TaskConstant.CLEAR) }
    ];
  };

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    ////commentRemoved

    switch (e.itemData.id) {
      case 1:
        //this.gLocalListDS = this.gDetailForm.value;
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.showGrid();
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        break;

      case 2:
        if (this.isUpdate === true) {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          ////commentRemoved

          this.update();
        }
        break;

      case 3:
        if (this.isUpdate === false) {
          this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
          ////commentRemoved

          this.save();
        }
        break;

      case 4:
        this.clear();
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.getSelectActions();
        break;
    }
  }
  /*----------------List Component Actions End------------------*/

  displayValue = id => {
    switch (id) {
      case '0':
        return 'No';
      case '1':
        return 'Yes';

      default:
        return 'null';
    }
  };

  mandatoryFee = (e): void => {
    this.gLocalListDS.isMandatory = e.value ? 1 : 0;
  };

  /**This action is enable after performing Create New / Modify action.
   * this function provide to Save the record
   *
   */

  save = () => {
    this.j = 0;
    for (let i in this.gListDS) {
      if (
        this.gLocalListDS.riskFeeTypeCode == this.gListDS[i].riskFeeTypeCode
      ) {
        this.j = 1;
        break;
      }
    }

    if (this.j === 0) {
      this.gAddLocalListDS.riskFeeTypeSysSeq = this.gLocalListDS.riskFeeTypeSysSeq;
      this.gAddLocalListDS.isMandatory = this.gLocalListDS.isMandatory;
      this.store.dispatch<any>(
        this.commonActions.addChildRecord(this.gAddLocalListDS)
      );
      /// this.store.dispatch<any>(this.commonActions.addRecord(this.gListDS));
      // notify('Add successfully', 'success', 3000);
      ////commentRemoved

      this.gListDS = null;
    } else {
      ////commentRemoved

      notify('Already Exist', 'success', 3000);
    }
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
      this.commonActions.deleteChildRecord(currentRecord[0].sysSeq)
    );
    // notify('Deleted successfully', 'success', 3000);
  };

  deleteAll = () => {};
  /**This action is enable after performing  Modify / verified action.
   * this function provide  to Update the record
   */
  update = () => {
    this.store.dispatch<any>(
      this.commonActions.updateChildRecord(this.gLocalListDS)
    );
    // notify('Updated successfully', 'success', 3000);
    this.isUpdate = false;
  };

  /**A loadData function that is executed after a record  is updated in List.
   * this function provide us to loadData in list.
   */

  loadData = (e): void => {
    this.isUpdate = true;
    //commentRemoved(e);
    this.gLocalListDS = e.key;

    //commentRemoved(this.gLocalListDS);
  };

  /**This action is enable after performing Create New / Modify action.
   * its check if there is any record exist then load first record of current list, otherwise
   * move to list Component
   */

  clear = () => {
    //  this.gLocalListDS.riskFeeTypeSysSeq = null;
    // this.gLocalListDS = new Object() as RiskFeeType;

    this.gLocalListDS.riskFeeTypeName = null;
    this.gLocalListDS.isInterestFee = 0;
    this.gLocalListDS.isMandatory = 0;

    this.isUpdate = false;
  };

  InterestFee = (e): void => {
    this.gLocalListDS.isInterestFee = e.value ? 1 : 0;

    //commentRemoved(this.gLocalListDS.isInterestFee);
  };
}
