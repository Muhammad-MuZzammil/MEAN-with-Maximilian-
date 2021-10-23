/* tslint:disable:typedef */

import { Reducer, combineReducers, Action } from 'redux';
import { AppStateRedux } from './app.state';
import { CommonReducer } from '../appstore/common/common.reducer';
import { MenuReducer } from './menu/menu.reducer';
import { LoginReducer } from './login/login.reducer';
import { CountryReducer } from './setup/country/country.reducer';
import { GroupPrivilegeReducer } from './security/group-privilege/group-privilege.reducer';
import { LookupLimitTypeReducer } from './limit/cbLimit/cblimit.reducer';
import { SysparamsReducer } from './sysparams/sysparams.reducer';

import { userdataReducer } from './userdata/userdata.reducer';
import { SubtabsReducer } from './subtab/subtabs.reducer';
import { RatingReducer } from './setup/Rating/rating.reducer';

import { DocumentReducer } from './document/document.reducer';
import { TransactionReducer } from './transaction/transaction.reducer';
import { TransCollateralReducer } from './transaction/transCollateral/transCollateral.reducers';
import { ConditionaReducer } from './condition/condition.reducer';
import { TransGuarantorReducer } from './transaction/transGuarantor/transGuarantor.reducers';
import { PortfoliocapReducer } from './limit/portfoliocaps/portfolio.reducer';
import { AgreementLimitReducer } from './limit/agreementLimit/agreementlimits.reducer';
import { RoutineReducer } from './setup/Routine/routine.reducer';
import { GlobalSearchReducer } from './globalSearch/globalsearch.reducer';
import { MISReducer } from './mis/mis.reducer';
import { ActionReducerMap } from '@ngrx/store';

// import { UsersState, UsersReducer } from './user/users.reducer';
// export * from './user/users.reducer';

// import { ThreadsState, ThreadsReducer } from './thread/threads.reducer';
// export * from './thread/threads.reducer';

//   export interface AppState {
//    users: UsersState;
//    threads: ThreadsState;
//   }

const appReducer: Reducer<AppStateRedux> = combineReducers<AppStateRedux>({
  login: LoginReducer,
  menu: MenuReducer,
  common: CommonReducer,
  sysParams: SysparamsReducer,
  userData: userdataReducer,
  subtab: SubtabsReducer,

  /*========= SECURITY ============ */
  groupPrivilege: GroupPrivilegeReducer,

  /*========= SETUP ============ */
  country: CountryReducer,
  rating: RatingReducer,
  routine: RoutineReducer,

  /*========= LIMITS =========== */
  lookLimitType: LookupLimitTypeReducer,
  portfoliocap: PortfoliocapReducer,

  /*========= OPERATIONS ======= */
  transaction: TransactionReducer,
  transcollateral: TransCollateralReducer,
  transguarantor: TransGuarantorReducer,
  /*========= FileDocument ======= */
  document: DocumentReducer,
  /*========= Condition ==========*/
  condition: ConditionaReducer,

  agrmntLmt: AgreementLimitReducer,

  globalSearch: GlobalSearchReducer,

  mis: MISReducer
});

const rootReducer = (state, action) => {
  if (action.type === ActionTypes.LOGOUT) {
    // storage.removeItem('persist:root')
    state = undefined;
  }

  return appReducer(state, action);
};

export class ActionTypes {
  static LOGOUT = '[App] logout';
}

export default rootReducer;
