import { Component, OnInit, ComponentFactoryResolver, ViewChild } from '@angular/core';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { Site } from '../site';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import {HttpClient} from '@angular/common/http';
import { DxDataGridComponent } from 'devextreme-angular';
@Component({
  selector: 'corr-site-grid',
  templateUrl: './site-grid.component.html',
  styleUrls: []
})
export class SiteGridComponent extends GridComponent<Site> {

  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;

  constructor(public store: NgRedux<any>, 
    public commonActions: CommonActions, 
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    private httpCLient: HttpClient) {
     super(store, commonActions, componentFactoryResolver, router, route);    
}

onToolbarPreparing(e) {
  e.toolbarOptions.items.unshift({
      location: 'after',
      template: ' '
  }, {
          location: 'after',
          widget: 'dxButton',
          options: {
              icon: 'plus',
              hint:this.corrLocalize('new'),
              visible: this.isDisplayAdd,
              onClick: this.create
          }

    }, {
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

refreshDataGrid() {
  this.dataGrid.instance.refresh();
}

}
