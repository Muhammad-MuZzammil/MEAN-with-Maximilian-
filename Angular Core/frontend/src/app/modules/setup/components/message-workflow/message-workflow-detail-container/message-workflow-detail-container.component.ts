import {
  Component,
  OnInit,
  OnChanges,
  ComponentFactoryResolver
} from '@angular/core';
import { CoreContainerComponent } from 'app/modules/common/components/CoreScripts/core-container.component';
import { Messageworkflow } from '../message-work';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
@Component({
  selector: 'corr-message-workflow-detail-container',
  templateUrl: './message-workflow-detail-container.component.html',
  styleUrls: ['./message-workflow-detail-container.component.scss']
})
export class MessageWorkflowDetailContainerComponent
  extends CoreContainerComponent<Messageworkflow>
  implements OnInit, OnChanges {
  @select(['common', 'csDetailData']) detailDS$;
  @select(['common', 'csChildDetailData']) childDetailDS$;
  obsDetail: any;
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
*
*Super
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
   * This method cantains some specific code of lgd-detail-container-component like initialize Tab's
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
        id: 'divTodo',
        label: '2. ' + this.corrLocalize('tabTodo'),
        actionUrl: '/todoRecipient'
      },
      {
        id: 'divEmail',
        label: '3. ' + this.corrLocalize('tabEmail'),
        actionUrl: '/emailRecipient'
      },
      {
        id: 'divLog',
        label: '4. ' + this.corrLocalize('tabLog'),
        actionUrl: 'log'
      }
    ];
  }

  ngAfterContentInit() {
    super.ngAfterContentInit();
    this.obsDetail = this.detailDS$.subscribe(dataoriginal => {
      const detailData = dataoriginal[dataoriginal.length - 1];

      if (
        detailData != null ||
        (detailData != undefined && this.detailContainerDS.length != null)
      ) {
        if (detailData.generateEmail === 0) {
          for (
            let index = 2;
            index < this.detailContainerDS.length - 1;
            index++
          ) {
            this.detailContainerDS[index].disabled = true;
          }
        } else {
          console.log('else');
          if (this.detailContainerDS.length !== null) {
            console.log('null');
            for (
              let index = 2;
              index < this.detailContainerDS.length;
              index++
            ) {
              console.log(index, this.detailContainerDS.length, 'length');
              this.detailContainerDS[index].disabled = false;
            }
          }
        }
      }
    });
  }
  ngOnDestroy() {
    super.ngOnDestroy();
    this.obsDetail.unsubscribe();
  }

  //   ngAfterViewInit(): void {
  //     this.childDetailDS$.subscribe(childdata => {
  // // debugger;
  //       //commentRemoved(childdata, 'dataaa');
  //        if (childdata != null || childdata != undefined) {
  //         if (childdata === false ||childdata === 0  ) {
  //           for (
  //             let index = 2;
  //             index < this.detailContainerDS.length - 1;
  //             index++
  //           ) {
  //             this.detailContainerDS[index].disabled = true;
  //           }
  //         } else {
  //           for (let index = 2; index < this.detailContainerDS.length; index++) {
  //             this.detailContainerDS[index].disabled = false;
  //           }
  //         }
  //       }
  //     });
  //   }
}
