import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnChanges,
  AfterContentInit
} from '@angular/core';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { Cblimit } from '../cblimit';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
/**
 * This Component is used to contain other components of CustomerBankLimit Object expect gridComponent
 */
@Component({
  selector: 'corr-cblimit-detail-container',
  templateUrl: './cblimit-detail-container.component.html',
  styleUrls: []
})
export class CblimitDetailContainerComponent
  extends CoreContainerComponent<Cblimit>
  implements OnInit, OnChanges, AfterContentInit {
  @select(['common', 'csDetailData']) detailDS$;
  obsDetail: any;

  tabdisableUnlimtd;
  isNewRecordForCbCtry: false;
  /**
     * The constructor is feature of Typescript class, which is called when class is instantiated.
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
     * @param store
     * @param commonActions
     * @param componentFactoryResolver
     * @param router
     * @param route
     */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.isUnlmtd$.subscribe(data => {
      this.tabdisableUnlimtd = data;
    });
  }

  ngAfterContentInit() {
    this.isNewRecord$.subscribe(data => {
      this.isNewRecordForCbCtry = data;
      if (
        this.store.getState().common.inputData.actionUrl === '/cblimit' ||
        this.store.getState().common.inputData.actionUrl === '/ctrylimit'
      ) {
        if (data === true) {
          if (this.detailContainerDS !== null) {
            for (
              let index = 1;
              index < this.detailContainerDS.length;
              index++
            ) {
              let obj = this.detailContainerDS[index];
              if (
                obj.actionUrl.includes(
                  window.location.pathname.split('/').pop()
                )
              ) {
                this.detailContainerDS[0].disabled = data;
                continue;
              }
              this.detailContainerDS[index].disabled = data;
            }
          }
        }
      }
    });

    if (
      this.store.getState().common.inputData.actionUrl === '/cblimit' ||
      this.store.getState().common.inputData.actionUrl === '/ctrylimit'
    ) {
      this.obsDetail = this.detailDS$.subscribe(dataoriginal => {
        const detailData = dataoriginal[dataoriginal.length - 1];
        if (this.isNewRecordForCbCtry === false) {
          // debugger;
          if (this.detailContainerDS !== null) {
            if (detailData) {
              if (detailData.status === 10) {
                for (
                  let index = 1;
                  index < this.detailContainerDS.length - 1;
                  index++
                ) {
                  this.detailContainerDS[index].disabled = true;
                }
                this.detailContainerDS[
                  this.detailContainerDS.length - 1
                ].disabled = false;
              } else {
                for (
                  let index = 1;
                  index < this.detailContainerDS.length - 1;
                  index++
                ) {
                  this.detailContainerDS[
                    index
                  ].disabled = this.tabdisableUnlimtd;
                }
              }
            }
          }
        }
      });
    }
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece
   * of code at different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * Here it is used for :
   * setting selected data sysseq in store's sysseq key
   * defing tab panel datasource.
   *
   */

  ngOnInit() {
    this.route.params.subscribe(params => {
      this.setInputData('sysSeq', this.getParamId(params['id']));
    });

    this.detailContainerDS = [
      {
        id: 'divDetail',
        label: '1. ' + this.corrLocalize('tabDetail'),
        actionUrl: this.store.getState().menu.currentUrl
      },
      {
        id: 'divcblimitinfo',
        label: '2. ' + this.corrLocalize('tabcblimitinfo'),
        //label: '2. tabcblimitinfo',
        actionUrl: '/cblimittypeinfo'
      },
      {
        id: 'divcblimitsharing',
        label: '3. ' + this.corrLocalize('tabcblimitsharing'),
        //label: '2. tabcblimitinfo',
        actionUrl: '/cblimitshare'
      },
      {
        id: 'divReservedLmt',
        label: '4. ' + this.corrLocalize('tabReserved/TempAllocatedLimits'),
        //label: '4. Reserved / Temp Allocated Limits',
        actionUrl: '/cblimitreservation'
      },
      {
        id: 'divLog',
        label: '5. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];

    //  //commentRemoved(this.detailContainerDS);
  }

  ngOnDestroy() {
    super.ngOnDestroy();
    this.obsDetail.unsubscribe();
  }
}
