/**
 * 
 */
package com.corrtec.corrrisk.distribution;

import java.math.BigDecimal;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.product.ProductRepository;
import com.corrtec.corrrisk.common.CommonDataValidations;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partbought.PartBoughtValidationAndComputationDto;
import com.corrtec.corrrisk.transaction.TransValidationAndComputationDto;
import com.corrtec.corrrisk.transaction.TransactionMapper;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.common.CollGuarDataValidation;

/**
 * Class for performing Distribution RELATED data validations. It extends
 * CommonValidations common class. Any extended functionality needs to be added
 * (in a new method) or should be overridden.
 * 
 * @author Syed Maqsood Hafeez
 * @see com.corrtec.corrrisk.common.CommonDataValidations
 */
@Component
public class DistributionDataValidations extends CommonDataValidations<DistributionDetailDto> {

	private DistributionMapper distMapper;
	private DistributionRepository distributionRepository;
	TransactionRepository transactionRepository;
	PartBoughtRepository partBoughtRepository;

	@Autowired
	public DistributionDataValidations(DistributionRepository distributionRepository, DistributionMapper distMapper,
			TransactionRepository transactionRepository, PartBoughtRepository partBoughtRepository) {

		this.distributionRepository = distributionRepository;
		this.distMapper = distMapper;
		this.transactionRepository = transactionRepository;
		this.partBoughtRepository = partBoughtRepository;

	}

	public DistributionDataValidations() {

	}

	@Override
	public boolean ValidateAmounts(DistributionDetailDto modelObject) {
		// TODO Auto-generated method stub
		boolean bResult;
		bResult = true;

		if (modelObject.getTrxMaxAmount().compareTo(modelObject.getAmount()) < 0) {
			bResult = false;
			throw new CorrCustomException("distribution.distAmountLessThantransMaxAmount", null);
		}

		return false;
	}

	@Override
	public boolean ValidateDates(DistributionDetailDto modelObject) {
		// Validation on dates
		// SMH Mandatory field origStDate, stDate, matDate
		// SMH Non-Mandatory field exMatDate, settleDate, settledOnDate
		// TODO Auto-generated method stub
		java.util.Date date = new java.util.Date();
		boolean bResult;
		bResult = true;
		TransValidationAndComputationDto transModel = transactionRepository.findByTransId(modelObject.getTrxSysSeq());
		PartBoughtValidationAndComputationDto partboughtModel = partBoughtRepository
				.findByPartBoughtId(modelObject.getTrxPbSysSeq());
		if (modelObject.getMatDate().compareTo(modelObject.getOrigStDate()) <= 0) {
			throw new CorrCustomException("distribution.MaturityDateCANNOTbelessthanorequaltoOriginalExposureDate",
					null);
		}
		if (modelObject.getMatDate().compareTo(date) < 0) {
			throw new CorrCustomException("distribution.MaturityDateCANNOTbelessthanCurrentBusinessDate", null);
		}
		if (modelObject.getMatDate().compareTo(transModel.getMatDate()) > 0) {
			throw new CorrCustomException("distribution.MaturityDateCANNOTbegreaterthanParentTransaction", null);
		}
		if (modelObject.getMatDate().compareTo(partboughtModel.getMatDate()) > 0) {
			throw new CorrCustomException("distribution.MaturityDateCANNOTbegreaterthanParentParticipationBought",
					null);
		}
		if (modelObject.getPrntDlType().equals("T")) {
			if (modelObject.getStDate().compareTo(transModel.getOrigStDate()) < 0) {
				bResult = false;
				throw new CorrCustomException(
						"distribution.ExposureDateCANNOTbelessthanTransactionOriginalExposureDate", null);
			}
		}
		if (modelObject.getPrntDlType().equals("PB")) {
			if (modelObject.getStDate().compareTo(partboughtModel.getPurchaseDate()) < 0) {
				throw new CorrCustomException("distribution.ExposureDateCANNOTbelessthanPurchaseDate", null);
			}
		}

//		if (modelObject.getOrigStDate().compareTo(modelObject.getStDate()) > 0) {
//			bResult = false;
//			throw new CorrCustomException("distribution.distOrigStDateLessThanEqualToStDate", null);
//		}
//		if (modelObject.getStDate().compareTo(modelObject.getMatDate()) > 0)  {
//			bResult = false;
//			throw new CorrCustomException("distribution.distStDateLessThanEqualToMatDate", null);
//		}
//		if (!modelObject.getExMatDate().equals(""))
//			if (modelObject.getStDate().compareTo(modelObject.getExMatDate()) > 0) {
//				bResult = false; 
//				throw new CorrCustomException("distribution.distStDateLessThanEqualToexMatDate", null);
//			}

		return bResult;
	}

	@Override
	public boolean OtherValidations(DistributionDetailDto modelObject) {
		// TODO Auto-generated method stub
		return false;
	}

}
