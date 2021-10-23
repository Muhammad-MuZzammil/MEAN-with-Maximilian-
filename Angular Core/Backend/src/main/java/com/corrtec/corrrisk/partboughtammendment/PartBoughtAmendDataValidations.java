package com.corrtec.corrrisk.partboughtammendment;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Calendar;

import org.springframework.stereotype.Component;

import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.CommonDataValidations;

@Component
public class PartBoughtAmendDataValidations extends CommonDataValidations<PartBoughtAmmendmentModel> {

	public PartBoughtAmendDataValidations() {

	}

	@Override
	public boolean ValidateAmounts(PartBoughtAmmendmentModel modelObject) {

		boolean bResult;
		bResult = this.ValidatePartBoughtToleranceAmountPercent(modelObject);
		bResult = this.ValidatePartBoughtAmountPercent(modelObject);
		return bResult;
	}

	@Override
	public boolean ValidateDates(PartBoughtAmmendmentModel modelObject) {

		boolean bResult;
		bResult = true;
		if (bResult)
			return true;
//		ExpDate				=	LC Expiry Date
//		GetLastShipDate		=	Latest Shipment Date 
//		MatDate				=	Maturity Date
//		StDate				=	Exposure Date
//		DeffPyDays			=	Tenor Period
//		DocDays				=	Documentation Days
//		BusinessDate		=	Current Date
//		OrigPurchaseDate	=	Original Purchase Date
//		PurchaseDate		=	Purchase Date
//		PurchaseMatDate		=	Maturity Date (PartBought

		java.util.Date date = new java.util.Date();
		Calendar calendarMat = Calendar.getInstance();
		int days = (int) (modelObject.getDeffPyDays() + modelObject.getDocDays());
		calendarMat.setTime(modelObject.getExpDate());
		calendarMat.add(calendarMat.DATE, days);

		if (modelObject.getExpDate().compareTo(modelObject.getStDate()) < 0) {
			bResult = false;
			throw new CorrCustomException("partBought.LCExpiryDateCANNOTbeLessThantheExposureDate", null);
		}

		if (modelObject.getLastShipDate().compareTo(modelObject.getOrigStDate()) < 0) {
			bResult = false;
			throw new CorrCustomException("partBought.LatestShipmentDateCANNOTbeLessThantheOriginalExposureDate", null);
		}

		if (modelObject.getLastShipDate().compareTo(modelObject.getExpDate()) > 0) {
			bResult = false;
			throw new CorrCustomException("partBought.LatestShipmentDateCANNOTbeGreaterThantheLCExpiryDate", null);
		}

		if (modelObject.getMatDate().compareTo(modelObject.getOrigStDate()) <= 0) {
			bResult = false;
			throw new CorrCustomException("partBought.MaturityDateCANNOTbeLessThanOrEqualToOriginalExposureDate", null);
		}

		if (modelObject.getMatDate().compareTo(modelObject.getStDate()) > 0
				&& modelObject.getMatDate().compareTo(calendarMat.getTime()) < 0) {
			bResult = false;
			throw new CorrCustomException(
					"partBought.MaturityDateCANNOTbeLessThansumofLCExpiryDatePlusTenorPeriodPlusDocumentationDays",
					null);
		}

		if (modelObject.getMatDate().compareTo(date) < 0) {
			bResult = false;
			throw new CorrCustomException("partBought.MaturityDateCANNOTbeLessThanCurrentBusinessDate", null);
		}

		if (modelObject.getPurchaseMatDate().compareTo(date) < 0) {
			bResult = false;
			throw new CorrCustomException("partBought.ParticipationMaturityDateCANNOTbeLessThanCurrentBusinessDate",
					null);
		}

		if (modelObject.getPurchaseMatDate().compareTo(modelObject.getMatDate()) > 0) {
			bResult = false;
			throw new CorrCustomException(
					"partBought.ParticipationMaturityDateCANNOTbeGreaterThanTransactionMaturityDate", null);
		}

		if (modelObject.getPurchaseDate().compareTo(modelObject.getOrigStDate()) < 0) {
			bResult = false;
			throw new CorrCustomException("partBought.PurchaseDateCANNOTbeLessThantheOriginalExposureDate", null);
		}

		if (modelObject.getPurchaseMatDate().compareTo(modelObject.getOrigPurchaseDate()) <= 0) {
			bResult = false;
			throw new CorrCustomException(
					"partBought.ParticipationMaturityDateCANNOTbeLessThanOrEqualToOriginalPurchaseDate", null);
		}
		return bResult;
	}

	private boolean ValidatePartBoughtToleranceAmountPercent(PartBoughtAmmendmentModel modelObject) {

		boolean bResult;
		bResult = true;

		BigDecimal valueAmount = BigDecimal.ZERO;
		BigDecimal valueAmountAdded = BigDecimal.ZERO;
		valueAmount = (modelObject.getPostvTlrnce().multiply(modelObject.getAmount())).divide(new BigDecimal(100));
		valueAmountAdded = modelObject.getAmount().add(valueAmount);
		if (modelObject.getMaxTrxAmount().compareTo(valueAmountAdded) != 0) {
			bResult = false;
			throw new CorrCustomException(
					"partBought.SumofTransCCY&AmountandToleranceAmountisnotequaltoMaximumTransAmount", null);
		}
		BigDecimal valueAmountCv = BigDecimal.ZERO;
		BigDecimal valueAmountAddedCv = BigDecimal.ZERO;
		valueAmountCv = (modelObject.getPostvTlrnce().multiply(modelObject.getAmountCv())).divide(new BigDecimal(100));
		valueAmountAddedCv = modelObject.getAmountCv().add(valueAmountCv);
		if (modelObject.getMaxTrxAmountCv().compareTo(valueAmountAddedCv) != 0) {
			bResult = false;
			throw new CorrCustomException(
					"partBought.SumofTransCCY&AmountCountervalueandToleranceAmountCountervalueisnotequaltoMaximumTransAmountCountervalue",
					null);
		}

		return bResult;
	}

	private boolean ValidatePartBoughtAmountPercent(PartBoughtAmmendmentModel modelObject) {

		boolean bResult;
		bResult = true;
		BigDecimal valueAmount = BigDecimal.ZERO;
		valueAmount = ((modelObject.getPurchasePcntBought().multiply(modelObject.getMaxTrxAmount()))
				.divide(new BigDecimal(100), 2, RoundingMode.HALF_UP));
		if (valueAmount.compareTo(modelObject.getPurchaseAmount().setScale(2, RoundingMode.HALF_UP)) != 0) {
			bResult = false;
			throw new CorrCustomException("partBought.PercentofTransCCY&AmountisnotequaltoParticipationAmount",
					new String[] { modelObject.getPurchasePcntBought() + "" });
		}
		BigDecimal valueAmountCv = BigDecimal.ZERO;
		valueAmountCv = ((modelObject.getPurchasePcntBought().multiply(modelObject.getMaxTrxAmountCv()))
				.divide(new BigDecimal(100), 2, RoundingMode.HALF_UP));
		if (valueAmountCv.compareTo(modelObject.getPurchaseAmountCv().setScale(2, RoundingMode.HALF_UP)) != 0) {
			bResult = false;
			throw new CorrCustomException(
					"partBought.PercentofTransCCY&AmountCountervalueisnotequaltoParticipationAmountCountervalue",
					new String[] { modelObject.getPurchasePcntBought() + "" });
		}
		return bResult;
	}

	@Override
	public boolean OtherValidations(com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentModel modelObject) {
		// TODO Auto-generated method stub
		return false;
	}

}
