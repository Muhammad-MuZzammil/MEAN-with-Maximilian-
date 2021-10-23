import { CommonState } from '../appstore/common/common.state';
import { MenuState } from './menu/menu.state';
import { LoginState } from './login/login.state';
import { CountryState } from './setup/country/country.state';
import { GroupPrivilegeState } from './security/group-privilege/group-privilege.state';
import { LimitTypeLookupState } from './limit/cbLimit/cblimit.state';
import { SysparamsState } from './sysparams/sysparams.state';
import { UserdataState } from './userdata/userdata.state';
import { SubtabState } from './subtab/subtab.state';
import { RatingState } from './setup/Rating/rating.state';
import { DocumentState } from './document/document.state';
import { TransactionState } from './transaction/transaction.state';
import { TransCollateralState } from './transaction/transCollateral/transCollateral.state';
import { ConditionState } from './condition/condition.state';
import { TransGuarantorState } from './transaction/transGuarantor/transGuarantor.state';
import { PortfoliocapsState } from './limit/portfoliocaps/portfolio.state';
import { AgreementLimitState } from './limit/agreementLimit/agreementlimits.state';
import { RoutineState } from './setup/Routine/routine.state';
import { GlobalSearchState } from './globalSearch/globalsearch.state';
import { MISState } from './mis/mis.state';
import { from } from 'rxjs';
export interface AppStateRedux {
  /*========= COMMON =========== */
  login: LoginState;
  menu: MenuState;
  common: CommonState;
  sysParams: SysparamsState;
  userData: UserdataState;
  subtab: SubtabState;

  /*========= SECURITY ============ */
  groupPrivilege: GroupPrivilegeState;

  /*========= SETUP ============ */
  country: CountryState;
  rating: RatingState;
  routine: RoutineState;

  /*========= LIMITS =========== */
  lookLimitType: LimitTypeLookupState;
  portfoliocap: PortfoliocapsState;

  /*========= OPERATIONS ======= */
  transaction: TransactionState;
  transcollateral: TransCollateralState;
  transguarantor: TransGuarantorState;
  /*========= FileDocument ======= */
  document: DocumentState;
  /*========= Condition ==========*/
  condition: ConditionState;

  agrmntLmt: AgreementLimitState;

  globalSearch: GlobalSearchState;

  mis: MISState;
}
