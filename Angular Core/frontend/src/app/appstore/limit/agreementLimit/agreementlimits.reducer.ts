import { AgreementLimitState } from './agreementlimits.state';
import * as AgreementLimitsActions from './agreementlimits.actions';

const initialState: AgreementLimitState = {
  ishowLimitForLookup: false,
  extrnlLmtAlcGridData: {},
  extrnlLmtAlcDetailData: {},
  intrnlLmtAlcDetailData: {},
  errormsg: ''
};

export const AgreementLimitReducer = function(
  state: AgreementLimitState = initialState,
  action: any
): AgreementLimitState {
  switch (action.type) {
    case AgreementLimitsActions.RE_INITIALIZE:
      return initialState;
    case AgreementLimitsActions.ERROR_MSG:
      return { ...state, errormsg: action.payload };

    case AgreementLimitsActions.SHOW_LMT_FOR_LOOKUP:
      return { ...state, ishowLimitForLookup: action.payload };

    case AgreementLimitsActions.EXTERNAL_LMTALC_GRID_DATA:
      return { ...state, extrnlLmtAlcGridData: action.payload };

    case AgreementLimitsActions.EXTERNAL_LMTALC_DETAIL_DATA:
      return { ...state, extrnlLmtAlcDetailData: action.payload };

    case AgreementLimitsActions.INTERNAL_LMTALC_DETAIL_DATA:
      return { ...state, intrnlLmtAlcDetailData: action.payload };

    default:
      return state;
  }
};
