import { Injectable } from '@angular/core';
import { DataService } from '../data.service';
import { HttpErrorResponse } from '@angular/common/http';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
import * as _ from 'lodash';
import { NgRedux } from '@angular-redux/store';
import { forEach } from '@angular/router/src/utils/collection';

export const GET_MENU = 'Get_MENU';
export const LOAD_MENU = 'LOAD_MENU';
export const LOAD_LOCALIZE_MENU = 'LOAD_LOCALIZE_MENU';
export const SET_CURRENT_URL = 'SET_CURRENT_URL';
export const SET_CURRENT_MODULE = 'SET_CURRENT_MODULE';
export const SET_CURRENT_FLDR_CODE = 'SET_CURRENT_FLDR_CODE';
export const SET_CURRENT_FLDR_KEY = 'SET_CURRENT_FLDR_KEY';
export const SET_MENU_SYS_SEQ = 'SET_MENU_SYS_SEQ';

@Injectable({
  providedIn: 'root'
})
export class MenuActions {
  // storing filtered privilege list with view rights === 60
  privilegeList: any[];
  privilegesTableIds = [];
  index = 0;

  constructor(
    // added store to access login state property sysTableTask
    private store: NgRedux<any>,
    private dataservice: DataService,
    private localizeService: CorrLocaleService
  ) {}

  setMenuUrl(url: String) {
    return { type: SET_CURRENT_URL, payload: url };
  }

  setMenuModule(module: String) {
    return { type: SET_CURRENT_MODULE, payload: module };
  }

  setCurrentFldrCode(code: number) {
    return { type: SET_CURRENT_FLDR_CODE, payload: code };
  }

  public setEnteredFldrKey() {
    return (dispatch, getState) => {
      let fldrKey: string = getState().menu.currentFldrKey;
      if (fldrKey.toLowerCase().includes('enternew')) {
        fldrKey = fldrKey.replace('EnterNew', 'Entered');
        dispatch(this.setCurrentFldrKey(fldrKey));
      }
    };
  }

  setCurrentFldrKey(key: string) {
    return { type: SET_CURRENT_FLDR_KEY, payload: key };
  }
  setCurrentMenuSysSeq(key: number) {
    return { type: SET_MENU_SYS_SEQ, payload: key };
  }

  getMenu() {
    return (dispatch, getState) => {
      return this.dataservice.fetchMenu().subscribe(
        (data: any) => {
          // getting filtered privilege list
          this.gettingFilteredPrivilegeList();
          // filtering menu list
          this.filterMenuList(data.corrdata);

          // passing the filtered menu here also sorting the menu list
          dispatch(this.loadMenu(data.corrdata));
          // tip: this method sorts the menu items
          dispatch(this.localizeMenu());
        },
        (err: HttpErrorResponse) => {
          if (err.error instanceof Error) {
            ////commentRemoved
          } else {
            //commentRemoved(err.error);
          }
        }
      );
    };
  }

  /**
   * filtering orignal privilege list w.r.t tskId === 60
   */
  gettingFilteredPrivilegeList() {
    this.privilegeList = this.filterPrivilegeList(
      this.store.getState().login.sysTableTask
    );
  }

  /**
   * filtering the original menu list received from the database
   */
  filterMenuList(menuList: any) {
    menuList.filter(x => {
      // checking if table id is null, if not null then it contains a list of items
      if (x.tblId === null) {
        // checking if tblId is null and items are not null
        if (x.items !== null) {
          this.filterMenuList(x.items);
          x.items = x.items.filter(y => {
            return (
              this.privilegesTableIds.indexOf(y.tblId) !== -1 ||
              y.tblId === null
            );
          });
        }
      }
    });
  }

  /**
   * filter privilege list -> returns all with view right 60.
   */
  filterPrivilegeList = (originalPrivilegeList: any) => {
    return originalPrivilegeList.filter(x => {
      // checking if tblId and tskId of 60 exist.
      if (x.tblId && x.tskId === 60) {
        this.privilegesTableIds.push(x.tblId);
        return true;
      }
    });
  };

  localizeMenu() {
    return (dispatch, getState) => {
      const { menuDataOriginal } = getState().menu;

      dispatch(this.loadlocalizeMenu(menuDataOriginal));

      const { menuData } = getState().menu;

      menuData.forEach(element => {
        const localizeValue = this.localizeService.corrLocalize(element.text);
        element.text =
          localizeValue === null || localizeValue === undefined
            ? element.text
            : localizeValue;
        if (element.items !== null) {
          this.applyLocalizeOnMenu(element.items);
        }
      });

      menuData.forEach(element => {
        element.items = _.sortBy(element.items, 'position');

        element.items.forEach(level1 => {
          level1.items = _.sortBy(level1.items, 'position');
        });
      });

      dispatch(this.loadlocalizeMenu(menuData));
    };
  }

  applyLocalizeOnMenu(items: any) {
    if (items === null) {
      return;
    }

    items.forEach(element => {
      const localizeValue = this.localizeService.corrLocalize(element.text);
      element.text =
        localizeValue === null || localizeValue === undefined
          ? element.text
          : localizeValue;
      if (element.items !== null) {
        this.applyLocalizeOnMenu(element.items);
      }
    });
  }

  loadMenu(menu) {
    return {
      type: LOAD_MENU,
      payload: menu
    };
  }

  loadlocalizeMenu(menu) {
    return {
      type: LOAD_LOCALIZE_MENU,
      payload: menu
    };
  }
}
