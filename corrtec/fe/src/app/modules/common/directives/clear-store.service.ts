import { Injectable } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { CountryActions } from 'app/appstore/setup/country/country.actions';
import { RatingActions } from 'app/appstore/setup/Rating/rating.actions';
import { RoutineActions } from 'app/appstore/setup/Routine/routine.actions';
import { PortfoliocapsActions } from 'app/appstore/limit/portfoliocaps/portfolio.actions';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { TransCollateralActions } from 'app/appstore/transaction/transCollateral/transCollateral.actions';
import { TransGuarantorActions } from 'app/appstore/transaction/transGuarantor/transGuarantor.actions';
import { DocumentActions } from 'app/appstore/document/document.actions';
import { ConditionActions } from 'app/appstore/condition/condition.actions';
import { AgreementLimitsActions } from 'app/appstore/limit/agreementLimit/agreementlimits.actions';
@Injectable({
  providedIn: 'root'
})
export class ClearStoreService {
  allAction: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public subTabActions: SubtabActions,
    public countryActions: CountryActions,
    public ratingActions: RatingActions,
    public routineActions: RoutineActions,
    public pfCapsActions: PortfoliocapsActions,
    public transActions: TransactionActions,
    public transCollActions: TransCollateralActions,
    public transGuarantorActions: TransGuarantorActions,
    public documentActions: DocumentActions,
    public conditionActions: ConditionActions,
    public agrLmtActions: AgreementLimitsActions
  ) {
    this.allAction = [
      'commonActions',
      'subTabActions',
      // 'countryActions',
      // 'ratingActions',
      // 'routineActions',
      // 'pfCapsActions',
      'transActions',
      'transCollActions',
      'transGuarantorActions'
      // 'documentActions',
      // 'conditionActions',
      // 'agrLmtActions'
    ];
  }

  clearStore() {
    this.allAction.forEach(element => {
      if (this[element].reInitializeData)
        this.store.dispatch(this[element].reInitializeData());
    });
  }
}
