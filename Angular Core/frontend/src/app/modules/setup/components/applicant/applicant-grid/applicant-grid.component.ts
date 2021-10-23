import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild,
  AfterViewInit
} from '@angular/core';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';

import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

import { Applicant } from '../applicant';
import { HttpClient } from '@angular/common/http';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { DxDataGridComponent } from 'devextreme-angular';

/**
 * Applicant GridComponent contains Grid of Applicant Object.
 */

@Component({
  selector: 'corr-applicant-grid',
  templateUrl: './applicant-grid.component.html',
  styleUrls: []
})
export class ApplicantGridComponent extends GridComponent<Applicant>
  implements AfterViewInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  infoText;

  // @select() common$: Observable<any>;
  // @select(['common', 'isShowGrid']) isShowGrid$;
  // @select(['common', 'csGridData']) gridDS$;

  // selectedItemCode: any;
  // applicantDS: Applicant[];
  // collapsed = false;
  // contentReady = e => {
  //   if (!this.collapsed) {
  //     this.collapsed = true;
  //     e.component.expandRow(['EnviroCare']);
  //   }
  // };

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

*@param {HttpClient}The HttpClient in @angular/common/http offers a simplified client HTTP
 *API for Angular applications that rests on the XMLHttpRequest interface exposed by browsers.
 *Additional benefits of HttpClient include testability features, typed request and response objects,
 *request and response interception, Observable apis, and streamlined error handling.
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
    public route: ActivatedRoute,
    private httpCLient: HttpClient
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
  }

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
          icon: 'plus',
          hint: this.corrLocalize('new'),
          visible: this.isDisplayAdd,
          onClick: this.create
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'refresh',
          hint: this.corrLocalize('refresh'),
          onClick: this.refreshDataGrid.bind(this)
        }
      }
    );
  }
  /**This method use to refresh the applicant grid data
   */
  ngAfterViewInit() {
    // debugger;
    // var pageClas = document.querySelector('.dx-datagrid-pager.dx-pager'); // .dx-page-sizes
    // debugger;
    // let a;
    // console.log('innerHTML', pageClas.innerHTML);
    // a = pageClas.innerHTML;
    // console.log('a', a);
    // // pageClas.innerHTML = 'No. of records to display: ' + a;
    // // pageClas.innerHTML = a + '<pre> some text :</pre>';
    // let test = '<div class="dx-page-sizes"><div class="dx-page-size" role="button" aria-label="Display 5 items on page">Some Text</div>';
    // // document.querySelector('.dx-datagrid-pager.dx-pager').prepend(pageClas.innerHTML);
    // pageClas.innerHTML = test + a;
    // this.infoText =pageClas.innerHTML;
  }

  onInit() {
    // // debugger;
    // super.onRowPrepared(e);
    // if (e.rowType !== 'data') {
    //   return;
    // }
    // setTimeout(() => {
    // var pageClas = document.querySelector('.dx-page-sizes');
    // debugger;
    // let a;
    // console.log('innerHTML', pageClas.innerHTML);
    // a = pageClas.innerHTML;
    // console.log('a', a);
    // pageClas.innerHTML = 'No. of records to display: ' + a;
    //   // pager1._host.element.nativeElement.innerHTML = a
    // }, 1);
  }

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }
}
