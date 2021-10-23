package com.corrtec.corrrisk.transactionamendment;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.product.ProductRepository;
import com.corrtec.corrrisk.common.CollGuarDataValidation;
import com.corrtec.corrrisk.common.CommonDataValidations;
import com.corrtec.corrrisk.transaction.TransCollateralModel;
import com.corrtec.corrrisk.transaction.TransCollateralRepository;
import com.corrtec.corrrisk.transaction.TransGuarantorModel;
import com.corrtec.corrrisk.transaction.TransGuarantorRepository;
import com.corrtec.corrrisk.transaction.TransValidationAndComputationDto;
import com.corrtec.corrrisk.transaction.TransactionMapper;
import com.corrtec.corrrisk.transaction.TransactionRepository;


@Component
public class TransAmendDataValidations extends CommonDataValidations<TransactionAmendmentModel> implements CollGuarDataValidation<TransactionAmendmentGuarantorModel,TransactionAmendmentCollateralModel> {

	private TransactionMapper trxMapper;
	private TransactionAmendmentMapper trxAmendmentMapper;
	TransactionRepository transactionRepository;
	TransGuarantorRepository transGuarantorRepository;
	TransCollateralRepository transCollateralRepository;
	TransactionAmendmentRepository transactionAmendmentRepository;
	TransactionAmendmentGuarantorRepository transactionAmendmentGuarantorRepository;
	TransactionAmendmentCollateralRepository transactionAmendmentCollateralRepository;
	ProductRepository productRepository;

	@Autowired
	public TransAmendDataValidations(
			TransactionAmendmentMapper trxAmendmentMapper,
			TransactionAmendmentRepository transactionAmendmentRepository,
			TransactionAmendmentGuarantorRepository transactionAmendmentGuarantorRepository,
			TransactionAmendmentCollateralRepository transactionAmendmentCollateralRepository,
			ProductRepository productRepository) {
		super();
		this.trxAmendmentMapper = trxAmendmentMapper;
		this.transactionAmendmentRepository = transactionAmendmentRepository;
		this.transactionAmendmentGuarantorRepository = transactionAmendmentGuarantorRepository;
		this.transactionAmendmentCollateralRepository = transactionAmendmentCollateralRepository;
		this.productRepository = productRepository;
	}

	public TransAmendDataValidations() {

	}

	@Override
	public boolean performGuaranteerDataValidations(Long transId, BigDecimal objAmount, TransactionAmendmentGuarantorModel modelobj) {
		boolean bResult;
		bResult = this.ValidateGuarDates(transId, modelobj);
		bResult = this.ValidateTransCollGuar(transId, objAmount, modelobj.getTrxAmdGuarSysSeq());
		// TODO - SGD - uncomment bResult = this.GuarOtherValidations(transId,
		// modelobj);
		return bResult;
	}

	@Override
	public boolean performCollateralDataValidations(Long transId, BigDecimal objAmount, TransactionAmendmentCollateralModel modelobj) {
		boolean bResult;
		bResult = this.ValidateTransCollGuar(transId, objAmount, modelobj.getTrxAmdCollSysSeq());
		return bResult;
	}

	@Override
	public boolean OtherValidations(TransactionAmendmentModel TransactionAmendmentModel) {
		boolean bResult;
		bResult = this.ValidateTransCollGuar(TransactionAmendmentModel);
		bResult = this.ValidateTransCpCodeAndGuarCode(TransactionAmendmentModel);
		return bResult;

	}

	@Override
	public boolean ValidateAmounts(TransactionAmendmentModel modelObject) {

		boolean bResult;
		bResult = this.ValidateTransactionToleranceAmountPercent(modelObject);

		// TODO: Add the following validations

		// 1.3 - Validate Amounts (Abstract Method)
		// 1.3.1 - Tolerance Amounts <= Max. Trans Amount
		// 1.3.2 - Sum of Collateral <= Max. Trans Amount
		// 1.3.3 - Sum of Guarantors <= Max. Trans Amount
		// 1.3.4 - Sum of Collateral and Guarantors <= Max. Trans Amount
		// 1.3.5 - TODO: isCreditDeal based validations, to be done later when Bid
		// Application work would be done

		return bResult;
	}

	@Override
	public boolean ValidateDates(TransactionAmendmentModel modelObject) {

		boolean bResult;
		bResult = true;

//		ExpDate				=	LC Expiry Date
//		GetLastShipDate		=	Latest Shipment Date 
//		MatDate				=	Maturity Date
//		StDate				=	Exposure Date
//		DeffPyDays			=	Tenor Period
//		DocDays				=	Documentation Days
//		BusinessDate		=	Current Date

		java.util.Date date = new java.util.Date();
		Calendar calendarMat = Calendar.getInstance();
		int days = (int) (modelObject.getDeffPyDays() + modelObject.getDocDays());
		calendarMat.setTime(modelObject.getExpDate());
		calendarMat.add(calendarMat.DATE, days);

		if (modelObject.getExpDate().compareTo(modelObject.getStDate()) < 0) {
			bResult = false;
			throw new CorrCustomException("transaction.LCExpiryDateCANNOTbeLessThantheExposureDate", null);
		}


		if (modelObject.getLastShipDate() != null)
		{
			if (modelObject.getLastShipDate().compareTo(modelObject.getOrigStDate()) < 0  ) {
				bResult = false;
				throw new CorrCustomException("transaction.LatestShipmentDateCANNOTbeLessThantheOriginalExposureDate", null);
			}
	
			if (modelObject.getLastShipDate().compareTo(modelObject.getExpDate()) > 0) {
				bResult = false;
				throw new CorrCustomException("transaction.LatestShipmentDateCANNOTbeGreaterThantheLCExpiryDate", null);
			}
		}
		if (modelObject.getMatDate().compareTo(modelObject.getOrigStDate()) <= 0) {
			bResult = false;
			throw new CorrCustomException("transaction.MaturityDateCANNOTbeLessThanOrEqualToOriginalExposureDate", null);
		}

		if (modelObject.getMatDate().compareTo(modelObject.getStDate()) > 0
				&& modelObject.getMatDate().compareTo(calendarMat.getTime()) < 0) {
			bResult = false;
			throw new CorrCustomException(
					"transaction.MaturityDateCANNOTbeLessThansumofLCExpiryDatePlusTenorPeriodPlusDocumentationDays", null);
		}

		if (modelObject.getMatDate().compareTo(date) < 0) {
			bResult = false;
			throw new CorrCustomException("transaction.MaturityDateCANNOTbeLessThanCurrentBusinessDate", null);
		}

//		if(modelObject.get.compareTo(modelObject.get) aaaa 0)
//			throw new CorrCustomException("aaaaaaaaaaaaaa", null);

		return bResult;

//		if (modelObject.getExpDate().compareTo(modelObject.getMatDate()) <= 0) {
//			bResult = true;
//		} else {
//			throw new CorrCustomException("transaction.transExpDateLessThanEqualToMatDate", null);
//		}
//
//		if (modelObject.getMatDate().compareTo(calendar.getTime()) == 0) {
//			bResult = true;
//		} else {
//			throw new CorrCustomException("transaction.transExpDateOrMatDateInvalid", null);
//		}
//
//		if (modelObject.getLastShipDate().compareTo(modelObject.getMatDate()) <= 0) {
//			bResult = true;
//
//		} else {
//			throw new CorrCustomException("transaction.transLastShipDateLessThanEqualToMatDate", null);
//		}
//
//		if (modelObject.getStDate().compareTo(modelObject.getExpDate()) < 0) {
//			bResult = true;
//		} else {
//			throw new CorrCustomException("transaction.transStDateLessThanExpDate", null);
//		}
//
//		if (modelObject.getExpDate().compareTo(modelObject.getStDate()) > 0) {
//			bResult = true;
//		} else {
//			throw new CorrCustomException("transaction.transBusinessDateLessThanStDate", null);
//		}
//
//		if (modelObject.getExpDate().compareTo(date) > 0) {
//			bResult = true;
//		} else {
//			throw new CorrCustomException("transaction.transBusinessDateLessThanExpDate", null);
//		}
//
//		if (modelObject.getLastShipDate().compareTo(modelObject.getStDate()) > 0) {
//			bResult = true;
//		} else {
//			throw new CorrCustomException("transaction.transLastShipDategreaterThanStDate", null);
//		}
//
//		if (modelObject.getStDate().compareTo(modelObject.getMatDate()) < 0) {
//			bResult = true;
//		} else {
//			throw new CorrCustomException("transaction.transStDateLessThanMatDate", null);
//		}
//
//		if (modelObject.getLastShipDate().compareTo(date) > 0) {
//			bResult = true;
//		} else {
//			throw new CorrCustomException("transaction.transLastShipDateNotLessThanCurrentDate", null);
//		}
//
//		if (modelObject.getMatDate().compareTo(date) >= 0) {
//			bResult = true;
//		} else {
//			throw new CorrCustomException("transaction.transMatDateGreaterThanBusinessDate", null);
//		}

//		return bResult;
		// TODO: Add the following validations
		// 1.1 - Validate All dates to be > Exposure Date and <= Maturity Date
		// 1.1.1 - If modelObject.isOpenEnded = True Then set all dates as NULL (except
		// exposureDate and originalExposureDate)
		// Set TenorDays as OEDays from sys parameters

		// 1.2 - Validate Shipment dates against Exposure and Maturity dates (Abstract
		// Method)

	}

	/**
	 * This method validates Guaranteer dates.
	 * 
	 * @param transId
	 * @param modelobj
	 * @return
	 */
	private boolean ValidateGuarDates(Long transId, TransactionAmendmentGuarantorModel modelobj) {
		// Ask from Asad Sheikh
		boolean bResult;
		TransValidationAndComputationDto TransactionAmendmentModelDto = this.transactionAmendmentRepository.findByTransId(transId);
		int productIsSilentGuaranteeExpDate = productRepository.findById(TransactionAmendmentModelDto.getProdSysSeq()).get()
				.getIsSilentGuaranteeExpDate();
		bResult = this.ValidateIsMandatoryGuarExpDate(productIsSilentGuaranteeExpDate, modelobj.getGuarExpDate());
		bResult = this.ValidateGuarExpDateByTransOrigStDateAndTransMatDate(modelobj.getGuarExpDate(),
				TransactionAmendmentModelDto.getStDate(), TransactionAmendmentModelDto.getMatDate());
		return bResult;
	}

	/**
	 * This method validates that if silent guarantee is checked in product,
	 * guaranteer expiry date is mandatory.
	 * 
	 * @param productIsSilentGuaranteeExpDate
	 * @param guarExpDate
	 * @return
	 */
	private boolean ValidateIsMandatoryGuarExpDate(int productIsSilentGuaranteeExpDate, java.util.Date guarExpDate) {
		// Ask from Asad Sheikh
		boolean bResult;
		if (productIsSilentGuaranteeExpDate == 1 && guarExpDate == null) {
			throw new CorrCustomException("transaction.ExpDateMandatory", null);
		}
		if (productIsSilentGuaranteeExpDate == 0 && guarExpDate == null) {
			bResult = true;
		}
		else
		{
			bResult = true;
		}
		return bResult;
	}

	/**
	 * This method validates that guaranteer expiry date should be in the range of
	 * transaction exposure date and maturity date .
	 * 
	 * @param guarExpDate
	 * @param transOrigStDate
	 * @param transMatDate
	 * @return
	 */
	private boolean ValidateGuarExpDateByTransOrigStDateAndTransMatDate(java.util.Date guarExpDate,
			java.util.Date transStDate, java.util.Date transMatDate) {
		// Ask from Asad Sheikh
		boolean bResult;
		if (guarExpDate != null) {
			if (guarExpDate.compareTo(transStDate) >= 0 && guarExpDate.compareTo(transMatDate) <= 0) {
				bResult = true;
			} else {
				throw new CorrCustomException("transaction.guarExpDateWithInTransOrigStDateAndTransMatDate", null);
			}
		}
		else {
			bResult = true;
		}
		return bResult;
	}

	/**
	 * This method validates transaction amount when collateral and guaranteer are
	 * added or updated
	 * 
	 * @param transId
	 * @param objAmount
	 * @return
	 * @see com.corrtec.corrrisk.common.CollGuarDataValidation
	 * @see com.corrtec.corrrisk.transaction.TransCollateralService
	 * @see com.corrtec.corrrisk.transaction.TransGuarantorService
	 */
	private boolean ValidateTransCollGuar(Long transId, BigDecimal objAmount, Long objSysSeq) {
		// Ask from Asad Sheikh
		BigDecimal objCurrentAmount = BigDecimal.ZERO;
		BigDecimal sumtransEffCollAmountCvResult = BigDecimal.ZERO;
		TransValidationAndComputationDto transactionAmendmentModelDto = this.transactionAmendmentRepository.findByTransId(transId);
		List<TransactionAmendmentCollateralModel> transAmendmentCollateralModel = this.transactionAmendmentCollateralRepository
				.findAllByprntTransactionAmdSysSeq(transId);
		TransactionAmendmentGuarantorModel transAmendmentGuarantorModel = this.transactionAmendmentGuarantorRepository.findByPrntTransactionAmdSysSeq(transId);
		BigDecimal transBalAmountCv = transactionAmendmentModelDto.getBalAmountCv();
		BigDecimal[] transEffCollAmountCv = new BigDecimal[transAmendmentCollateralModel.size()];
		if (transAmendmentCollateralModel != null) {
			for (int i = 0; i < transAmendmentCollateralModel.size(); i++) {
				transEffCollAmountCv[i] = transAmendmentCollateralModel.get(i).getEffCltrlAmountCv();
				sumtransEffCollAmountCvResult = sumtransEffCollAmountCvResult.add(transEffCollAmountCv[i]);
			}
			if (objSysSeq != null) {
				Optional<TransactionAmendmentCollateralModel> optional = transactionAmendmentCollateralRepository.findById(objSysSeq);
				if (optional.isPresent()) {
					objCurrentAmount = optional.get().getEffCltrlAmountCv();
				}
			}
		}
		BigDecimal transEffGuarAmountCv = BigDecimal.ZERO;
		if (transAmendmentGuarantorModel == null) {
			transEffGuarAmountCv = BigDecimal.ZERO;
		} else {
			transEffGuarAmountCv = transAmendmentGuarantorModel.getEffGuarAmountCv();
			Optional<TransactionAmendmentGuarantorModel> optional = transactionAmendmentGuarantorRepository.findById(objSysSeq);
			if (optional.isPresent()) {
				objCurrentAmount = optional.get().getEffGuarAmountCv();
			}
		}
		BigDecimal sumAll = (objAmount).add(sumtransEffCollAmountCvResult).add(transEffGuarAmountCv)
				.subtract(objCurrentAmount);
		BigDecimal amountAllowed = transBalAmountCv
				.subtract(sumtransEffCollAmountCvResult.add(transEffGuarAmountCv).subtract(objCurrentAmount));
		if (sumAll.compareTo(transBalAmountCv) <= 0) {
			return true;
		} else {
			throw new CorrCustomException("transaction.exceedingAmount", new String[] { amountAllowed.toString() });
		}
	}

	/**
	 * This method validates collateral and guaranteer amounts when transaction
	 * updates
	 * 
	 * @param modelObject
	 * @return
	 * @see com.corrtec.corrrisk.common.CommonDataValidations
	 * @see com.corrtec.corrrisk.transaction.TransactionService
	 */
	private boolean ValidateTransCollGuar(TransactionAmendmentModel TransactionAmendmentModel) {
		// Ask from Asad Sheikh
		Long transId = TransactionAmendmentModel.getSysSeq();
		BigDecimal sumtransEffCollAmountCvResult = BigDecimal.ZERO;
		List<TransactionAmendmentCollateralModel> transAmendmentCollateralModel = this.transactionAmendmentCollateralRepository
				.findAllByprntTransactionAmdSysSeq(transId);
		TransactionAmendmentGuarantorModel transAmendmentGuarantorModel = this.transactionAmendmentGuarantorRepository.findByPrntTransactionAmdSysSeq(transId);
		BigDecimal transBalAmountCv = TransactionAmendmentModel.getBalAmountCv();
		BigDecimal[] transEffCollAmountCv = new BigDecimal[transAmendmentCollateralModel.size()];
		if (transAmendmentCollateralModel != null) {
			for (int i = 0; i < transAmendmentCollateralModel.size(); i++) {
				transEffCollAmountCv[i] = transAmendmentCollateralModel.get(i).getEffCltrlAmountCv();
				sumtransEffCollAmountCvResult = sumtransEffCollAmountCvResult.add(transEffCollAmountCv[i]);
			}
		}
		BigDecimal transEffGuarAmountCv = BigDecimal.ZERO;
		if (transAmendmentGuarantorModel == null) {
			transEffGuarAmountCv = BigDecimal.ZERO;
		} else {
			transEffGuarAmountCv = transAmendmentGuarantorModel.getEffGuarAmountCv();
		}
		BigDecimal sumAll = sumtransEffCollAmountCvResult.add(transEffGuarAmountCv);
		BigDecimal amountAllowed = sumAll;
		if (sumAll.compareTo(transBalAmountCv) <= 0) {
			return true;
		} else {
			throw new CorrCustomException("transaction.overReachingAmount", new String[] { amountAllowed.toString() });
		}
	}

	/**
	 * This method validates that transaction counterparty and guaranteer
	 * counterparty should not be same.
	 * 
	 * @param TransactionAmendmentModel
	 * @return
	 */
	private boolean ValidateTransCpCodeAndGuarCode(TransactionAmendmentModel transactionAmendmentModel) {
		// Ask from Asad Sheikh
		boolean bResult;

		TransactionAmendmentGuarantorModel transAmendmentGuarantorModel = transactionAmendmentGuarantorRepository
				.findByPrntTransactionAmdSysSeq(transactionAmendmentModel.getSysSeq());
		if (transAmendmentGuarantorModel != null) {
			if (transactionAmendmentModel.getCpSysSeq() != transactionAmendmentGuarantorRepository
					.findByPrntTransactionAmdSysSeq(transactionAmendmentModel.getSysSeq()).getGuarCpSysSeq()) {
				bResult = true;
			} else {
				throw new CorrCustomException("transaction.transCpSysSeqNotEqualGuar", null);
			}

		} else {
			bResult = true;
		}
		return bResult;
	}

	/**
	 * This method checks validations of guaranteer other than dates and amounts.
	 * 
	 * @param transId
	 * @param modelobj
	 * @return
	 */
	private boolean GuarOtherValidations(Long transId, TransGuarantorModel modelobj) {
		boolean bResult;
		bResult = this.ValidateTransCpCodeAndGuarCode(transId, modelobj);
		return bResult;
	}

	/**
	 * This method validates that transaction counterparty and guaranteer
	 * counterparty should not be same.
	 * 
	 * @param transId
	 * @param modelobj
	 * @return
	 */
	private boolean ValidateTransCpCodeAndGuarCode(Long transId, TransGuarantorModel modelobj) {
		// Ask from Asad Sheikh
		boolean bResult;
		TransValidationAndComputationDto TransactionAmendmentModelDto = this.transactionAmendmentRepository.findByTransId(transId);
		if (TransactionAmendmentModelDto.getCpSysSeq() != modelobj.getGuarCpSysSeq()) {
			bResult = true;
		} else {
			throw new CorrCustomException("transaction.transCpSysSeqNotEqualGuar", null);
		}
		return bResult;
	}

	private boolean ValidateTransactionToleranceAmountPercent(TransactionAmendmentModel modelObject) {

		boolean bResult;
		bResult = true;

		BigDecimal valueAmount = BigDecimal.ZERO;
		BigDecimal valueAmountAdded = BigDecimal.ZERO;
		if (modelObject.getPostvTlrnce() != null)
			valueAmount = (modelObject.getPostvTlrnce().multiply(modelObject.getAmount())).divide(new BigDecimal(100));
		valueAmountAdded = modelObject.getAmount().add(valueAmount);
		if (modelObject.getMaxTrxAmount().compareTo(valueAmountAdded) != 0) {
			bResult = false;
			throw new CorrCustomException(
					"transaction.SumofTransCCY&AmountandToleranceAmountisnotequaltoMaximumTransAmount", null);
		}
		if (modelObject.getBalAmount().compareTo(valueAmountAdded) != 0) {
			bResult = false;
			throw new CorrCustomException(
					"transaction.SumofTransCCY&AmountandToleranceAmountisnotequaltoTransactionBalanceAmount", null);
		}
		BigDecimal valueAmountCv = BigDecimal.ZERO;
		BigDecimal valueAmountAddedCv = BigDecimal.ZERO;
		if (modelObject.getPostvTlrnce() != null)
			valueAmountCv = (modelObject.getPostvTlrnce().multiply(modelObject.getAmountCv()))
					.divide(new BigDecimal(100));
		valueAmountAddedCv = modelObject.getAmountCv().add(valueAmountCv);
		if (modelObject.getMaxTrxAmountCv().setScale(2, RoundingMode.HALF_UP).compareTo(valueAmountAddedCv.setScale(2, RoundingMode.HALF_UP)) != 0) {
			bResult = false;
			throw new CorrCustomException(
					"transaction.SumofTransCCY&AmountCountervalueandToleranceAmountCountervalueisnotequaltoMaximumTransAmountCountervalue",
					null);
		}
		// Ask from Asad Sheikh
		if (modelObject.getBalAmountCv().setScale(2, RoundingMode.HALF_UP).compareTo(valueAmountAddedCv.setScale(2, RoundingMode.HALF_UP)) != 0) {
			bResult = false;
			throw new CorrCustomException(
					"transaction.SumofTransCCY&AmountCountervalueandToleranceAmountCountervalueisnotequaltoTransactionBalanceAmountCountervalue",
					null);
		}

		return bResult;
	}

}
