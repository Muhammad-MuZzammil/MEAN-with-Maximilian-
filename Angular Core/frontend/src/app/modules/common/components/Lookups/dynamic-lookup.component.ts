import {
  Component,
  enableProdMode,
  Input,
  Output,
  EventEmitter,
  OnInit,
  Inject,
  ComponentFactoryResolver
} from '@angular/core';

import { HttpErrorResponse } from '@angular/common/http';

import { CoreComponent } from '../CoreScripts/core.component';
// import { DataService } from '../../../../data.service';
import { LookupObject } from './lookupObject';

import { AppStateRedux } from '../../../../appstore/app.state';
import * as Redux from 'redux';
import { AppStore } from '../../../../appstore/app.store';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

if (!/localhost/.test(document.location.host)) {
  enableProdMode();
}

@Component({
  // tslint:disable-next-line:component-selector
  selector: 'corr-dynamic-lookup',
  templateUrl: './dynamic-lookup.component.html'
})
export class DynamicLookupComponent<T> extends CoreComponent {
  lookupTitle: string;
  dynamicLookupVisible: boolean;
  collapsed = false;
  lukupObject: LookupObject;

  inputLookupData$;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute
  ) {
    super(store, router, activatedRoute, commonActions);

    this.lookupTitle =
      (this.gobjLookupName === undefined ? '' : this.gobjLookupName) +
      ' Lookup';

    this.inputLookupData$ = this.store.subscribe(() => {
      this.dynamicLookupVisible = this.store.getState().common.isShowLookup;
      this.gInputData.lookupUrl = this.store.getState().common.csLookupParamsObject.lookupUrl;
    });
    this.OnInit();
  }

  OnInit = () => {
    setTimeout(() => {
      // this.appState.getShowLookupObservable().subscribe(value => this.dynamicLookupVisible = value);
      // this.gInputLookupData$ =  this.appState.getInputLookupDataObservable().subscribe(data => {this.gInputData.actionUrl = data.actionUrl; });

      // this.appState.showLookup();
      this.store.dispatch<any>(this.commonActions.showLookup());
      this.getLookup();
    }, 0);
  };

  getLookup = () => {
    /* Should Move to Actions
      this.service.getAll(this.gInputData.actionUrl).subscribe( data => {
        this.gLookupDS = data;
      },
      (err: HttpErrorResponse) => {
        if (err.error instanceof Error) {
          ////commentRemoved
        } else {
          //commentRemoved(err.error);
        }
      });
      */
  };

  contentReady = e => {
    this.lookupTitle = ' Lookup';
    if (!this.collapsed) {
      this.collapsed = true;
      e.component.expandRow(['EnviroCare']);
    }
  };

  selectRecord = e => {
    this.lukupObject.code = e.data.code;
    this.lukupObject.name = e.data.name;
    this.lukupObject.statusSysSeq = e.data.statusSysSeq;

    this.closePopup(this.lukupObject);
  };

  closePopup = e => {
    // this.appState.setOutputLookupData('lookupData', this.lukupObject);
    this.SetCommonStoreObject(
      'LookupParams',
      'csLookupParamsObject',
      'result',
      this.lukupObject
    );
    // this.appState.closeLookup();
    this.store.dispatch<any>(this.commonActions.hideLookup());
    this.inputLookupData$();
  };
}
