import { Component, Inject } from '@angular/core';
import { CoreComponent } from './modules/common/components/CoreScripts/core.component';
import { OverlayContainer } from '@angular/cdk/overlay';

import * as Redux from 'redux';
import { AppStateRedux } from './appstore/app.state';
import { AppStore } from './appstore/app.store';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from './appstore/common/common.actions';

/**
 * AppComponent is a bootstrap component of our application.
 * This class has two properties title and breadCrumb
 */

@Component({
  selector: 'corr-root',
  templateUrl: './app.component.html',
  styleUrls: []
})
export class AppComponent {
  @select(['common', 'loadingVisible']) loadVisible$;
  /**
   * title is a Property of any type.
   */
  title: any;
  isLoadVisible: boolean;
  isDarkTheme: boolean;

  /**
   * breadCrumb$ will contain breadCrumb data.
   */
  // public breadCrumb$;

  // /**
  // *@param {NgRedux<any>} store It is a NgRedux type object and it contains whole app state.
  // * @param {CommonActions} commonActions These actions are required for a corrrisk object.
  // */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public overlayContainer: OverlayContainer
  ) {
    // this.breadCrumb$ =  this.appState.getBreadCrumbObservable();

    let localeValue = localStorage.getItem('locale');
    localeValue = localeValue != null ? localeValue : 'en';
    this.store.dispatch<any>(
      this.commonActions.setUserPreferences('locale', localeValue)
    );

    this.title = 'CorrRisk';
    // this.setOverlayClass();

    /* APPLY THEME */
    // let currentTheme = localStorage.getItem('theme');
    let currentTheme = this.store.getState().common.currentTheme;
    if (!currentTheme) {
      currentTheme = 'dark';
    }
    // localStorage.setItem('theme', currentTheme);

    if (currentTheme === 'dark') {
      document.body.className = document.body.className.replace(
        'ct-light-theme',
        'ct-dark-theme'
      );
    } else {
      document.body.className = document.body.className.replace(
        'ct-dark-theme',
        'ct-light-theme'
      );
    }
    this.loadVisible$.subscribe(data => {
      this.isLoadVisible = data;
    });
  }

  // toggleTheme = () => {
  //   debugger;
  //   this.isDarkTheme = !this.isDarkTheme;

  //   this.store.dispatch<any>(this.commonActions.setcurrentTheme(this.isDarkTheme ? 'dark' : 'light'));
  //   this.setOverlayClass();
  // };

  // private setOverlayClass = () => {
  //   // this.overlayContainer.themeClass = (this.isDarkTheme ? 'dark-theme' : 'light-theme');
  // };
}
