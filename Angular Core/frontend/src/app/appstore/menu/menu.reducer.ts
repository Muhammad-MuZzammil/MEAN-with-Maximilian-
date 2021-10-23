import * as MenuActions from './menu.actions';
import { MenuState } from './menu.state';

const initialState: MenuState = {
  menuData: [],
  menuDataOriginal: [],
  currentUrl: '',
  currentModule: '',
  currentfFldrCod: null,
  currentFldrKey: '',
  currentMenuSysSeq: null
};

export const MenuReducer = function(
  state: MenuState = initialState,
  action: any
): MenuState {
  switch (action.type) {
    case MenuActions.SET_CURRENT_URL:
      return { ...state, currentUrl: action.payload };

    case MenuActions.SET_CURRENT_MODULE:
      return { ...state, currentModule: action.payload };

    case MenuActions.LOAD_MENU:
      return {
        ...state,
        menuDataOriginal: action.payload
      };

    case MenuActions.LOAD_LOCALIZE_MENU:
      return {
        ...state,
        menuData: action.payload
      };
    case MenuActions.SET_CURRENT_FLDR_CODE:
      return {
        ...state,
        currentfFldrCod: action.payload
      };
    case MenuActions.SET_CURRENT_FLDR_KEY:
      return {
        ...state,
        currentFldrKey: action.payload
      };
    case MenuActions.SET_MENU_SYS_SEQ:
      return {
        ...state,
        currentMenuSysSeq: action.payload
      };

    default:
      return state;
  }
};
