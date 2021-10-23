import {
  Component,
  OnInit,
  Output,
  Input,
  Inject,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';

import { NgRedux, select } from '@angular-redux/store';

import { Router, ActivatedRoute } from '@angular/router';
import { registerLocaleData } from '@angular/common';
import zh from '@angular/common/locales/zh';
import de from '@angular/common/locales/de';

import { CommonActions } from 'app/appstore/common/common.actions';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { LoginActions } from 'app/appstore/login/login.actions';
import { MenuActions } from 'app/appstore/menu/menu.actions';

import { DxDrawerComponent } from 'devextreme-angular';

import { UserdataActions } from 'app/appstore/userdata/userdata.actions';

import { CoreComponent } from '../../CoreScripts/core.component';
import { AppActions } from 'app/appstore/app.actions';
registerLocaleData(zh);
registerLocaleData(de);
@Component({
  selector: 'corr-header',
  templateUrl: './header1.component.html',
  styleUrls: []
})
export class HeaderComponent<T> extends CoreComponent implements OnInit {
  //  s = new Observable((observer) =>{
  //  document.getElementById('1');
  // });
  @select(['common', 'currentTheme']) currentTheme$;

  @ViewChild(DxDrawerComponent) drawer: DxDrawerComponent;
  assetsPath = './../../assets'; // only for development
  // assetsPath="assets" // only for deployment
  userPreferencesMenuDS = [];
  actionSheetVisible = false;
  actionSheetTarget = '';
  defaultLanguage = '';
  defaultTheme = '';
  initialheight = window.innerHeight;
  initialWidth = window.innerWidth;
  lastChanged = 'h';
  @Input() isShowIcons;

  toolbarContent = [
    {
      widget: 'dxButton',
      location: 'before',
      options: {
        icon: 'menu',
        onClick: () => {
          this.drawer.instance.toggle();
        }
      }
    }
  ];

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public userDataActions: UserdataActions,
    public menuActions: MenuActions,
    public loginActions: LoginActions,
    public appActions: AppActions,
    public router: Router,
    public activatedRoute: ActivatedRoute
  ) {
    super(store, router, activatedRoute, commonActions);
    //commentRemoved(window['assetsPath']);
    this.defaultLanguage = localStorage.getItem('locale');
    // this.defaultTheme = localStorage.getItem('theme');

    this.currentTheme$.subscribe(data => {
      if (data) {
        this.defaultTheme = data;
        console.log(this.defaultTheme);
      }
    });

    // this.initialheight = window.innerHeight;
    // this.initialWidth = window.innerWidth;
    this.userPreferencesMenuDS = [
      {
        id: '1',
        icon: 'user',
        text: 'My Profile',
        value: 'userProfile',
        type: 'userProfile',
        items: null
      },
      {
        id: '2',
        icon: 'doc',
        text: 'Theme',
        value: 'light',
        type: 'theme',
        items: [
          {
            id: '2-1',

            text: 'Light',
            value: 'light',
            type: 'theme',
            items: null
          },
          { id: '2-2', text: 'Dark', value: 'dark', type: 'theme', items: null }
        ]
      },
      {
        id: '3',
        icon: 'globe',
        text: 'Language',
        value: 'en',
        type: 'locale',
        items: [
          {
            id: '3-2',
            text: 'Chinese',
            value: 'cn',
            type: 'locale',
            items: null
          },
          {
            id: '3-1',
            text: 'English',
            value: 'en',
            type: 'locale',
            items: null
          },
          {
            id: '3-2',
            text: 'Deutsch',
            value: 'de',
            type: 'locale',
            items: null
          },
          {
            id: '3-2',
            text: 'French',
            value: 'fr',
            type: 'locale',
            items: null
          }
        ]
      }
      // {id: '4', icon: 'menu', text: 'Menu layout', value: 'horizontal', type: 'menu', items: [
      //                                 {id: '4-1', text: 'Horizontal', value: 'horizontal', type: 'menu', items: null},
      //                                 {id: '4-2', text: 'Vertical' , value: 'vertical', type: 'menu', items: null}
      //                               ]},
    ];

    this.store.dispatch<any>(
      this.commonActions.setInputData('toggleMenu', true)
    );
  }

  getChange() {
    if (this.initialheight != window.innerHeight) {
      this.lastChanged = 'h';
      this.initialheight = window.innerHeight;
    }

    if (this.initialWidth != window.innerWidth) {
      this.lastChanged = 'w';
      this.initialWidth = window.innerWidth;
    }

    if (this.lastChanged === 'h')
      return 'main-heading-height col-xs-9 col-sm-7 col-md-8';

    return 'main-heading-width col-xs-9 col-sm-7 col-md-8';
  }

  backToHome = () => {
    this.store.dispatch<any>(this.commonActions.releaseAutoAndParentLocks());
    this.router.navigate([AppLinks.BASE_APP_URL], {
      skipLocationChange: false
    });
  };

  logout = () => {
    // This will release current user auto and parent lock
    this.store.dispatch<any>(this.commonActions.releaseAutoAndParentLocks());
    this.store.dispatch<any>(this.commonActions.isNewRecord(false));
    this.store.dispatch<any>(this.loginActions.authLogout());
    // this.store.dispatch<any>(this.commonActions.resetState());
    console.log(this.store.getState(), 'STORE-PREV');
    let msTheme = this.defaultTheme;
    this.store.dispatch(this.appActions.resetState());
    this.store.dispatch(this.commonActions.setcurrentTheme(msTheme));
    console.log(this.store.getState(), 'STORE-NEW');
    // window.location.href = '/';
    this.router.navigate(['./'], { skipLocationChange: false });
    this.isShowIcons = false;
    localStorage.clear();
    sessionStorage.clear();
  };

  globalSearch = () => {
    // alert(
    //   'We are working locally. Once we start globally, we will search for you. :)'
    // );
    this.store.dispatch<any>(this.commonActions.releaseAutoAndParentLocks());
    this.router.navigate([AppLinks.BASE_APP_URL + '/search/globalsearch'], {
      skipLocationChange: false
    });
  };

  toggleMenu = () => {
    this.store.dispatch<any>(this.commonActions.toggleMenu());
  };

  userPreferences = e => {
    this.actionSheetTarget = e.srcElement;

    //commentRemoved(e.srcElement);
    this.actionSheetVisible = true;
  };

  onMenuClick(data) {
    //(localStorage.getItem('item.type')==item.value)
    ////commentRemoved(localStorage.getItem('theme')) ;
    const clickedItem = data.itemData.value;

    if (clickedItem == 'Theme' || clickedItem == 'Language') return;
    switch (data.itemData.type) {
      case 'theme':
        this.setClientStorage('theme', data.itemData.value);
        this.store.dispatch<any>(
          this.commonActions.setcurrentTheme(data.itemData.value)
        );
        if (data.itemData.value === 'dark') {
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
        break;
      case 'locale':
        this.setClientStorage('locale', data.itemData.value);
        this.store.dispatch(
          this.userDataActions.loadLocale(data.itemData.value)
        );
        this.store.dispatch<any>(
          this.commonActions.setUserPreferences('locale', data.itemData.value)
        );

        // TO DO: Instead of calling getMenu, we should use localizeMenu
        this.store.dispatch<any>(this.menuActions.getMenu());
        break;
        // case 'menu':
        //       this.setClientStorage('menu', data.itemData.value);
        //       this.store.dispatch<any>(this.commonActions.setUserPreferences('menu', data.itemData.value));

        // TO DO: Instead of calling getMenu, we should use localizeMenu
        // this.store.dispatch<any>(this.menuActions.getMenu());
        break;
      default:
        return;
    }
  }
  onItemRenderedEventHandler(data) {
    data.itemElement.setAttribute('id', data.itemData.text);
  }

  onSubmenuShowing(data) {
    const menuNodes = document.getElementsByClassName('dx-menu-item-text');
    for (let i = 0; i < menuNodes.length; i++) {
      menuNodes[i].id = menuNodes[i].innerHTML;
    }
  }
  OnDestroy() {
    // remove local Storage from browser
    localStorage.clear();
    sessionStorage.clear();
  }
}
