import { Component, OnInit, Inject, ViewChild } from '@angular/core';
import { Routes, Router } from '@angular/router';

import { NgRedux, select } from '@angular-redux/store';

import { MenuActions } from 'app/appstore/menu/menu.actions';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { CommonActions } from 'app/appstore/common/common.actions';

import { DxDrawerComponent } from 'devextreme-angular';

import { formatMessage } from 'devextreme/localization';

import { SysparamsActions } from 'app/appstore/sysparams/sysparams.actions';
import { UserdataActions } from 'app/appstore/userdata/userdata.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';

import { Menu } from '../menu';
import { AppService } from '../../../../../app.service';
import { ClearStoreService } from 'app/modules/common/directives/clear-store.service';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';

export const MenuStyle = {
  horizontal: 'HORIZOANTAL',
  vertical: 'VERTICAL'
};

@Component({
  selector: 'corr-menu',
  templateUrl: './menu.component.html',
  styleUrls: [],
  providers: [ClearStoreService]
})
export class MenuComponent implements OnInit {
  @ViewChild(DxDrawerComponent) drawer: DxDrawerComponent;

  // @select(['common', 'userPreferences', 'menu']) menuObs$;
  @select(['menu', 'menuData']) menu$;
  @select(['menu', 'currentUrl']) currentUrl$;

  // menuLayout =  'vertical';  // MenuStyle.horizontal;
  // menuLayout =  'horizontal'; // MenuStyle.horizontal;
  selectedOpenMode = 'shrink';
  selectedPosition = 'left';
  selectedRevealMode = 'slide';
  x: any;

  MenuList: Menu[];
  showSubmenuModes: any;
  showFirstSubmenuModes: any;

  trueRoute = false;
  allRoutes: Routes;
  appRoutes: Routes = [{ path: '', redirectTo: 'goods', pathMatch: 'full' }];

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
    public menuActions: MenuActions,
    public sysparamsActions: SysparamsActions,
    public userdataActions: UserdataActions,
    public appService: AppService,
    public router: Router,
    public clearService: ClearStoreService
  ) {}

  ngOnInit() {
    // this.menuObs$.subscribe(data => {
    //   this.menuLayout = data;
    // });
    this.x = Window.length;
    ////commentRemoved

    this.store.dispatch<any>(this.menuActions.getMenu());
    this.store.dispatch<any>(this.sysparamsActions.getDetail());
    this.store.dispatch<any>(this.userdataActions.getDetail());
  }

  setMenuItems = () => {
    this.allRoutes = this.router.config;

    for (let route = 0; route < this.allRoutes.length; route++) {
      this.trueRoute = true;
      for (let element = 0; element < this.MenuList.length; element++) {
        if (this.MenuList[element].items.length > 0) {
          const MenuItem = this.MenuList[element].items;
          for (let item = 0; item < MenuItem.length; item++) {
            if (
              MenuItem[item].routerPath !== '' &&
              MenuItem[item].routerPath !== undefined &&
              this.allRoutes[route].path === MenuItem[item].routerPath
            ) {
              // this.appRoutes.push(this.allRoutes[route])
              // this.trueRoute = false;
              break;
            }
          }
        }
        if (!this.trueRoute) {
          break;
        }
      }
    }

    // this.router.resetConfig(this.appRoutes);

    this.showSubmenuModes = [
      {
        name: 'onHover',
        delay: { show: 0, hide: 500 }
      },
      {
        name: 'onClick',
        delay: { show: 0, hide: 300 }
      }
    ];
    this.showFirstSubmenuModes = this.showSubmenuModes[0];
  };

  onMenuClick(data) {
    ////commentRemoved
    this.store.dispatch<any>(
      this.commonActions.setInputData('CurrentRoute', window.location.pathname)
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('isMoveToGrid', false)
    );

    ////commentRemoved(data.itemData.routerPath);
    ////commentRemoved(data.itemData.actionUrl);
    //////commentRemoved
    //////commentRemoved
    // ////commentRemoved

    // //commentRemoved(window.location.pathname);

    this.store.dispatch<any>(
      this.menuActions.setCurrentMenuSysSeq(data.itemData.id)
    );

    this.store.dispatch<any>(
      this.menuActions.setCurrentFldrKey(data.itemData.fldrKey)
    );
    this.store.dispatch<any>(
      this.menuActions.setCurrentFldrCode(data.itemData.fldrCod)
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('CurrentRoute', '')
    );

    let tabelId = this.store.getState().common.inputData.tableId;
    if (
      tabelId !== TableEnums.SYSTEM_PARAMETERS &&
      tabelId !== TableEnums.LIMIT_PARAMETERS
    ) {
      this.store.dispatch<any>(this.commonActions.resetLoadedDetail());
      this.store.dispatch<any>(this.commonActions.releaseAutoAndParentLocks());
    }
    console.log(this.store.getState().menu.currentFldrKey);
    console.log(this.store.getState().menu, 'MENU');
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'currentFolderCode',
        this.store.getState().menu.currentfFldrCod
      )
    );

    if (
      window.location.pathname
        .split('/')
        .pop()
        .includes('corrrisk')
    ) {
      this.store.dispatch(this.commonActions.isNewRecord(false));
    }
    let x = this.store.getState().common.isNewRecord;
    //commentRemoved(x, window.location.pathname);

    if (x === true) {
      alert('The record being worked on needs to be saved or cancelled first.');
      return;
    }

    this.store.dispatch<any>(this.commonActions.forLookupLevel(1));
    if (data.itemData.routerPath === null) {
      return;
    }
    if (data.itemData.actionUrl === null) {
      return;
    }

    let msActionUrl = data.itemData.actionUrl.split('?');
    if (msActionUrl.length > 1) {
      let misNewFromGrid = msActionUrl[1];
      let isQueryString = misNewFromGrid.split('=');
      this.store.dispatch<any>(
        this.commonActions.setIsNewFromMenu(JSON.parse(isQueryString[1]))
      );
      //store variable isNewFromGrid = misNewFromGrid.split('=');
    }
    //   let st = '/transaction?abc=true'
    //   let t= st.split('?');
    //   let y = t[1].split('=');
    //   //commentRemoved(">>>HomeWork y[1]:",y[1]);
    //   let st1 = '/transaction'.split('?')
    //  //commentRemoved("ST1:",st1)
    // grid refreshes on same route in operations
    // started
    let navigation = this.router.navigate(
      [AppLinks.BASE_APP_URL + data.itemData.routerPath + msActionUrl[0]],
      { skipLocationChange: false }
    );

    navigation.then(isNavigated => {
      //commentRemoved(isNavigated, 'DATA');
      if (isNavigated) {
        this.store.dispatch<any>(
          this.commonActions.setInputData('filterText', '')
        );

        console.log(this.store.getState());
        // debugger;
        // let storeData = this.store.getState();
        // this.clearService.clearStore();
        // storeData = this.store.getState();
      } else {
        if (
          (data.itemData.routerPath + msActionUrl[0])
            .toLowerCase()
            .includes('operations')
        ) {
          // let getGlobalGridObjFromStore = this.store.getState().common.inputData
          //   .globalGridObj;
          let getGlobalGridObjFromStore = this.store.getState().common
            .globalGridObj;
          getGlobalGridObjFromStore.refreshDataGrid();
        }
      }
    });
    // ended

    // this.appState.setBreadCrumb(data.itemData.path, true);
    this.store.dispatch(this.commonActions.resetGridParams());
    this.store.dispatch(
      this.menuActions.setMenuModule(data.itemData.routerPath)
    );
    this.store.dispatch(this.menuActions.setMenuUrl(msActionUrl[0]));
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

  onSelectionChanged(data) {}

  corrLocalize = key => {
    return formatMessage(key, '');
  };
}
