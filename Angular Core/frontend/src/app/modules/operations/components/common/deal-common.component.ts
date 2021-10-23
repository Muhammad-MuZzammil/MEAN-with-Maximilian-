import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';

export class DealCommonComponent {
  currencyDirectiveFunctions: CurrencyDirectiveFunctions;

  /** Error objects for Lesser(<) Than Validations */
  public ErrorForLcExpiryCheckByExposure = {
    isError: false,
    message: ''
  };

  public ErrorForAmendExposureDateCheckByExposureDate = {
    isError: false,
    message: ''
  };

  public ErrorForLcExpiryCheckByOriginalExposure = {
    isError: false,
    message: ''
  };

  public ErrorForLatestShipmentCheckByExposure = {
    isError: false,
    message: ''
  };

  public ErrorForMaturityDateCheckByCurrentBusinessDate = {
    isError: false,
    message: ''
  };

  public ErrorForPartMatDateCheckByBusinessDate = {
    isError: false,
    message: ''
  };

  public ErrorForPartPuchaseDateCheckByOrigPurchaseDate = {
    isError: false,
    message: ''
  };

  public ErrorForMaturityDateCheckByLcExpiryDate = {
    isError: false,
    message: ''
  };
  /** Error objects for Lesser(<) Than Validations */

  /** Error objects for Greater(>) Than Validations */
  public ErrorForLatestShipmentCheckByLcExpiry = {
    isError: false,
    message: ''
  };

  public ErrorForPartMatDateCheckByTransMatDate = {
    isError: false,
    message: ''
  };

  public ErrorForPartMatDateCheckByOrigPurchaseDate = {
    isError: false,
    message: ''
  };

  public ErrorForApprovalDateCheckByMatDate = {
    isError: false,
    message: ''
  };
  /** Error objects for Greater(>) Than Validations */

  /** Error objects for Less Than Or Equal To (<=) Validtions */
  public ErrorForMaturityDateCheckByExposure = {
    isError: false,
    message: ''
  };

  public ErrorForMaturityDateCheckByAmdPurchaseDate = {
    isError: false,
    message: ''
  };
  /** Error objects for Less Than Or Equal To (<=) Validtions */

  /** Error objects for Greater Than or Equal To (>=) Validations */
  public ErrorForPartPurchaseDateCheckByPartMatDate = {
    isError: false,
    message: ''
  };

  public OperationErrorState = {
    isError: false,
    message: ''
  };
  /* *Error Object for less than (<) Validation   */
  public ErrorForExposureDateCheckByTransOrigExpDte: any = {
    isError: false,
    message: ''
  };
  /**Error Object for less than (<) validation */
  public ErrorForExposureDateCheckByPurchaseDte: any = {
    isError: false,
    message: ''
  };
  /** Error object for less than , greater than  and less than equals to (>,<,<=) */
  public ErrorForMaturityDate: any = {
    isError: false,
    message: ''
  };
  /** Error object for less than  (<) validation */
  public ErrorForMaturityDateByBussinessDate: any = {
    isError: false,
    message: ''
  };

  /** Error object for greater than (>) amount validation */
  public AmountValueCheckWithPercentageValidation = {
    isError: false,
    message: ''
  };

  public ErrorForAmountByBidAmount: any = {
    isError: false,
    message: ''
  };

  public ErrorForChildDistAmountByParentTransaction: any = {
    isError: false,
    message: ''
  };

  public ErrorForApprovalDateCheckByBusinessDate: any = {
    isError: false,
    message: ''
  };

  /** Error objects for Greater Than or Equal To (>=) Validations */

  /**
   * @param pFirstDate Date which is passed from the Object
   * @param pSecondDate Date which is passed from the Object
   *
   * @summary Compares the params date and gives result in true/false.
   * This method only checks for lesser than validations.
   */
  checkDateLessThanCheck = (pFirstDate, pSecondDate) => {
    this.ErrorForExposureDateCheckByTransOrigExpDte.isError = false;
    this.ErrorForExposureDateCheckByTransOrigExpDte.message = '';
    this.ErrorForExposureDateCheckByPurchaseDte.isError = false;
    this.ErrorForExposureDateCheckByPurchaseDte.message = '';
    this.ErrorForMaturityDate.isError = false;
    this.ErrorForMaturityDate.message = '';

    // this.ErrorForLcExpiryCheckByExposure = {
    //   isError: false,
    //   message: ''
    // };

    // this.ErrorForLcExpiryCheckByOriginalExposure = {
    //   isError: false,
    //   message: ''
    // };

    this.ErrorForLatestShipmentCheckByExposure = {
      isError: false,
      message: ''
    };

    this.ErrorForMaturityDateCheckByLcExpiryDate = {
      isError: false,
      message: ''
    };

    if (pSecondDate < pFirstDate) {
      return true;
    }
    return false;
  };

  /**
   * @param pFirstDate which is passed from the Object
   * @param pSecondDate which is passed from the Object
   *
   * @summary Compares the params date and gives result in true/false.
   * This method only checks for greater than validations.
   */
  checkDateGreaterThanCheck = (pFirstDate, pSecondDate) => {
    this.ErrorForLatestShipmentCheckByLcExpiry = {
      isError: false,
      message: ''
    };

    this.ErrorForPartMatDateCheckByTransMatDate = {
      isError: false,
      message: ''
    };
    this.ErrorForMaturityDate.isError = false;
    this.ErrorForMaturityDate.message = '';

    this.ErrorForPartMatDateCheckByOrigPurchaseDate = {
      isError: false,
      message: ''
    };

    this.ErrorForApprovalDateCheckByMatDate = {
      isError: false,
      message: ''
    };

    if (pFirstDate > pSecondDate) {
      return true;
    }
    return false;
  };

  /**
   * @param pFirstDate which is passed from the Object
   * @param pSecondDate which is passed from the Object
   *
   * @summary Compares the params date and gives result in true/false.
   * This method only checks for lesser than or equal to validations.
   */
  checkDateLessThanOrEqualCheck = (pFirstDate, pSecondDate) => {
    this.ErrorForMaturityDateCheckByExposure = {
      isError: false,
      message: ''
    };
    this.ErrorForMaturityDate.isError = false;
    this.ErrorForMaturityDate.message = '';

    if (pFirstDate <= pSecondDate) {
      return true;
    }
    return false;
  };

  /**
   * @param pFirstDate which is passed from the Object
   * @param pBusinessDate which is passed from the Object
   *
   * @summary Compares the params date and gives result in true/false.
   * This method only checks for lesser than to validations.
   */
  checkDateLessThanBusinessDate = (pFirstDate, pBusinessDate) => {
    this.ErrorForMaturityDateCheckByCurrentBusinessDate = {
      isError: false,
      message: ''
    };
    this.ErrorForMaturityDateByBussinessDate.isError = false;
    this.ErrorForMaturityDateByBussinessDate.message = '';

    this.ErrorForPartMatDateCheckByBusinessDate = {
      isError: false,
      message: ''
    };

    this.ErrorForApprovalDateCheckByBusinessDate = {
      isError: false,
      message: ''
    };

    if (pFirstDate < pBusinessDate) {
      return true;
    }
    return false;
  };

  /**
   * @param pFirstDate which is passed from the Object
   * @param pBusinessDate which is passed from the Object
   *
   * @summary Compares the params date and gives result in true/false.
   * This method only checks for greater than or equal to validations.
   */
  checkDateGreaterThanOrEqualCheck = (pFirstDate, pSecondDate) => {
    this.ErrorForPartPurchaseDateCheckByPartMatDate = {
      isError: false,
      message: ''
    };

    if (pFirstDate >= pSecondDate) {
      return true;
    }
    return false;
  };

  checkDateGreaterThanOrEqualCheck1 = (pFirstDate, pSecondDate) => {
    this.OperationErrorState.isError = false;
    this.OperationErrorState.message = '';
    if (pFirstDate >= pSecondDate) {
      this.OperationErrorState.isError = true;
      return this.OperationErrorState.isError;
    }
    return this.OperationErrorState.isError;
  };

  checkAmountIsGreaterThan = (pFirstAmount, pSecondAmount) => {
    this.AmountValueCheckWithPercentageValidation.isError = false;
    this.AmountValueCheckWithPercentageValidation.message = '';

    this.ErrorForAmountByBidAmount.isError = false;
    this.ErrorForAmountByBidAmount.message = '';

    this.ErrorForChildDistAmountByParentTransaction = false;
    this.ErrorForChildDistAmountByParentTransaction = '';

    if (pFirstAmount > pSecondAmount) {
      return true;
    }
    return false;
  };

  calculateCounterValues(amount: any, rate: any) {
    return amount / rate;
  }

  setCurrencyDirective(cf) {
    this.currencyDirectiveFunctions = cf;
  }

  feeAmntCalculationDist = (controlName: any, gDetailForm) => {
    const currencyRate = Number.parseInt(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        gDetailForm.controls['ccyRate'].value
      )
    );
    const premiumAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        gDetailForm.controls[controlName].value
      )
    );
    let assetAnulIncmBpa = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        gDetailForm.controls['maxTrxAmount'].value
      )
    );

    //Set Asset Annul Income Bppa
    //gDetailForm.controls['asstAnulizeFeeBppa'].setValue(assetAnulIncmBpa);

    //premium amount counter value calculation
    if (currencyRate !== null || undefined || 0) {
      gDetailForm.controls[controlName + 'Cntrval'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(
          premiumAmount / currencyRate,
          2
        )
      );
    }

    // Formula to calculate Anualized  Bppa.
    // premium amount / Distribution Amount * 10,0000
    // Amount from formula -> set this in Anualized premium Bppa.
    let distAmount = Number.parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        gDetailForm.controls['amount'].value
      )
    );
    const annulizePremiumBppa = (premiumAmount / distAmount) * 10000;

    // setting the value of AnnulizePremiumBppa to the control 'anulizePremiumBpa'
    gDetailForm.controls['anulizeInsPremBppa'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(annulizePremiumBppa, 2)
    );

    //Formula form Skim Bpa
    //skimBpa =  Asset Annulization fee Bpa - Annulize premium Bpa
    //skim Bpa set to skimBpa
    const skimBpa = assetAnulIncmBpa - annulizePremiumBppa;
    gDetailForm.controls['insSkimBppa'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(skimBpa, 2)
    );

    //Formula for calculating skimAmt
    // SkimAmount = Insurance Skim Bppa/10,000 * distribution Amount
    //SkimAmount set to skimAmt

    const skimAmount = (skimBpa / 10000) * distAmount;
    gDetailForm.controls['insSkimAmt'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(skimAmount, 2)
    );

    //Set Skim Amount Counter Value
    gDetailForm.controls['insSkimAmtCntrval'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        skimAmount / currencyRate,
        2
      )
    );
  };

  feeAmntCalculation = (controlName: any, gDetailForm) => {
    let isFeeAmntGrtrThnMaxTrxAmnt = false;

    if (gDetailForm.controls['ccyRate'].value === null || undefined || 0) {
      const ccySysSeq = gDetailForm.controls['ccySysSeq'].value;

      // this.dataService.getDetail('/currency', ccySysSeq).subscribe(data => {
      gDetailForm.controls['ccyRate'].setValue(1);
      // });

      gDetailForm.controls[controlName + 'Cntrval'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(
          this.currencyDirectiveFunctions.convertToSimpleValue(
            gDetailForm.controls[controlName].value
          ) /
            this.currencyDirectiveFunctions.convertToSimpleValue(
              gDetailForm.controls['ccyRate'].value
            ),
          2
        )
      );
    } else {
      gDetailForm.controls[controlName + 'Cntrval'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(
          this.currencyDirectiveFunctions.convertToSimpleValue(
            gDetailForm.controls[controlName].value
          ) /
            this.currencyDirectiveFunctions.convertToSimpleValue(
              gDetailForm.controls['ccyRate'].value
            ),
          2
        )
      );
    }

    // We have fee Amount here.
    let feeAmount = parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        gDetailForm.controls['feeAmt'].value
      )
    );

    // Formula to calculate Anualized Fee Bppa.
    // Fee amount / Max. Trans Amount * 10,000
    // Amount from formula -> set this in Anualized Fee Bppa.
    let maxTransAmount = parseFloat(
      this.currencyDirectiveFunctions.convertToSimpleValue(
        gDetailForm.controls['maxTrxAmount'].value
      )
    );
    const multiplyingNumber: number = 10000;
    // debugger;
    const feeBppa = (feeAmount / maxTransAmount) * multiplyingNumber;
    if (feeAmount > maxTransAmount) {
      isFeeAmntGrtrThnMaxTrxAmnt = true;
    }
    // setting the value of feeBppa to the control 'anulizeFeeBpa'
    this.currencyDirectiveFunctions.convertToSimpleValue(
      gDetailForm.controls['anulizeFeeBpa'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(feeBppa, 2)
      )
    );

    this.currencyDirectiveFunctions.convertToSimpleValue(
      gDetailForm.controls['anulizeFee'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(feeAmount, 2)
      )
    );

    gDetailForm.controls['anulizeFeeCntrval'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          gDetailForm.controls['anulizeFee'].value
        ) /
          this.currencyDirectiveFunctions.convertToSimpleValue(
            gDetailForm.controls['ccyRate'].value
          ),
        2
      )
    );

    this.currencyDirectiveFunctions.convertToSimpleValue(
      gDetailForm.controls['totalGrosMrgn'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(feeAmount, 2)
      )
    );

    let totalGrosMrgn = feeAmount;

    gDetailForm.controls['totalGrosMrgnCntrval'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          gDetailForm.controls['totalGrosMrgn'].value
        ) /
          this.currencyDirectiveFunctions.convertToSimpleValue(
            gDetailForm.controls['ccyRate'].value
          ),
        2
      )
    );

    // formula to calculate Net Total Margin Amount
    // Gross Total Margin Amount - Sum Of all Distribution Expense Fee Amount
    // Note: Distributions linked with the specific deal only
    let netTotalMarginAmnt = totalGrosMrgn - 0; // where 0 is here sum of all dist expense will come
    this.currencyDirectiveFunctions.convertToSimpleValue(
      gDetailForm.controls['totalNetMrgn'].setValue(
        this.currencyDirectiveFunctions.localizeAmount(netTotalMarginAmnt, 2)
      )
    );

    gDetailForm.controls['totalNetMrgnCntrval'].setValue(
      this.currencyDirectiveFunctions.localizeAmount(
        this.currencyDirectiveFunctions.convertToSimpleValue(
          gDetailForm.controls['totalNetMrgn'].value
        ) /
          this.currencyDirectiveFunctions.convertToSimpleValue(
            gDetailForm.controls['ccyRate'].value
          ),
        2
      )
    );

    return isFeeAmntGrtrThnMaxTrxAmnt;
  };
}
