package com.corrtec.corrrisk.distribution.uw.prtcpnt;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.common.AuthorizeUserAspect;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitGridDto;
import com.corrtec.core.limits.agreementlimitsetup.agreementlimit.AgreementLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitMapper;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitModel;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalLimitUVRepository;
import com.corrtec.core.limits.agreementlimitsetup.externallimit.ExternalUWLimitGridDto;
import com.corrtec.core.limits.portfoliolimitsetup.pflimit.PortfolioLimitModel;
import com.corrtec.core.setup.counterparty.CounterPartyModel;
import com.corrtec.corrrisk.common.CPViewMoreDetailDto;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.daa.common.DAADealInfoDto;
import com.corrtec.corrrisk.distribution.DistributionComputations;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.transaction.TransComputations;
//import com.corrtec.corrrisk.transaction.TransactionService;
/**
 * @author Syed Maqsood Hafeez
 *
 */
@Service
public class UWPrtcpntService {

	
	private EnmSysTask taskID = null;
	private EnmSysTable tableID = null;
	private EnmSysTask secondaryTaskID = null;
	
	@Autowired
	private UWPrtcpntRepository uwPrtcpntRepository;
	private ExternalLimitUVRepository externalLimitUVRepository;
	//private TransactionService transactionService;
	private TransComputations transComputations;
	private UWPrtcpntMapper uwPrtcpntMapper;
	private DistributionComputations distComputations ;
	private ExternalLimitMapper externalLimitMapper;

	@Autowired
	private Environment env;

	public UWPrtcpntService(UWPrtcpntRepository uwPrtcpntRepository,
			ExternalLimitUVRepository externalLimitUVRepository, TransComputations transComputations/*TransactionService transactionService*/, 
			UWPrtcpntMapper uwPrtcpntMapper, DistributionComputations distComputations, ExternalLimitMapper externalLimitMapper) {
		super();
		this.uwPrtcpntRepository = uwPrtcpntRepository;
		this.externalLimitUVRepository = externalLimitUVRepository;
		//this.transactionService = transactionService;
		this.transComputations = transComputations;
		this.uwPrtcpntMapper= uwPrtcpntMapper;
		this.distComputations = distComputations;
		this.externalLimitMapper= externalLimitMapper;
		this.tableID = EnmSysTable.DISTRIBUTION;
	}


	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public UWPrtcpntModel getDetail(long trxDistSysSeq) {
		
		taskID = EnmSysTask.VIEW;

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		UWPrtcpntModel uwPrtcpntModel =uwPrtcpntRepository.findByTrxDistSysSeq(trxDistSysSeq);
		if (uwPrtcpntModel == null) {
			throw new CorrCustomException("generic.ResrNotFound", null);
		}

		return uwPrtcpntModel;
	}

	
	/**
	 * This is the main method for ADDING a Distribution record into the repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input Distribution data) to be
	 *                 added in the repository.
	 * @return D The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public UWPrtcpntModel add(UWPrtcpntModel objModel) {

		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.ADD;
		}

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

		// TEMPORARY CODE.
		bResult = true;
		if (bResult == true) {
			UWPrtcpntModel modelObject = uwPrtcpntRepository.save(objModel);
			return modelObject;
		} else {
			return null;
		}

	}

	/**
	 * This is the main method for MODIFYING / UPDATING a Distribution record into
	 * the repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param objModel The model object (containing input Distribution data) to be
	 *                 added in the repository.
	 * @return D The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public UWPrtcpntModel update(UWPrtcpntModel objModel) {

		boolean bResult = false;

		if (secondaryTaskID != null) {
			taskID = secondaryTaskID;
		} else {
			taskID = EnmSysTask.MODIFY;
		}

		System.out.print("Inside Distribution Service - Update");

		if (!uwPrtcpntRepository.existsById(objModel.getSysSeq()))
			throw new CorrCustomException("Dist.DistNotFound", null);

		// TODO: Authorization to be added later (after SysTable and SysTask Entries
		// added into the Meta)
		AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());
		
				// TEMPORARY CODE.
		bResult = true;
		if (bResult) {
			UWPrtcpntModel modelObject = uwPrtcpntRepository.save(objModel);
			return modelObject;
		} else {
			return null;
		}

	}

	//@Transactional(propagation = Propagation.SUPPORTS)
	public List<UWPrtcpntDto> getUnderWriterList(long dealSysSeq, int dealTypeSysSeq,  long agrSysSeq, long brSysSeq ) {
		
		List<UWPrtcpntDto> uwPrtcpntDto = new ArrayList<>();
		
		//Step 1
		
		Iterable<ExternalLimitModel> extUWLimitModel =  distComputations.getApplicableUnderwriterForDistributionLookup(dealSysSeq, dealTypeSysSeq, agrSysSeq);
		List<ExternalUWLimitGridDto>externalUWLimitGridDto = externalLimitMapper.ExternalLimitModelToExternalUWLimitGridDtos(extUWLimitModel);
		
		List<CPViewMoreDetailDto> cpViewMoreDetailDto = new ArrayList<>();
		
		//Step2  taking a parameter brachSysseq
		for (int i = 0; i < externalUWLimitGridDto.size(); i++) {
			
			cpViewMoreDetailDto.add(transComputations.FindBasicInfoForCounterParty(externalUWLimitGridDto.get(i).getUwSysSeq(), brSysSeq));

		}
		
		uwPrtcpntDto = uwPrtcpntMapper.CPViewMoreDetailDtosToUWPrtcpntDtos(cpViewMoreDetailDto);
		
		for (int i = 0; i < uwPrtcpntDto.size(); i++) {
			
			uwPrtcpntDto.get(i).setAgrExtLmtSysSeq(externalUWLimitGridDto.get(i).getSysSeq());
			uwPrtcpntDto.get(i).setUwAmount(BigDecimal.ZERO);
			uwPrtcpntDto.get(i).setUwAmountCv(BigDecimal.ZERO);
			uwPrtcpntDto.get(i).setUwEftvAmount(BigDecimal.ZERO);
			uwPrtcpntDto.get(i).setUwEftvAmountCv(BigDecimal.ZERO);
			uwPrtcpntDto.get(i).setUwPcnt(BigDecimal.ZERO);
		}
			
		return uwPrtcpntDto;
			
	}
	
	@SuppressWarnings("null")
	@Transactional(propagation = Propagation.REQUIRED)
	public List<UWPrtcpntDto> getUnderWriterList2(Long agrSysSeq, Long brSysSeq) {
		
		List<UWPrtcpntDto> uwPrtcpntDto = new ArrayList<>();
		
		//Step 1
		List<ExternalUWLimitGridDto> externalUWLimitGridDto = externalLimitUVRepository.getUnderWriterList(agrSysSeq);
			
		List<CPViewMoreDetailDto> cpViewMoreDetailDto = new ArrayList<>();
		
		
		//Step2  taking a parameter brachSysseq
		for (int i = 0; i < externalUWLimitGridDto.size(); i++) {
			
			cpViewMoreDetailDto.add(transComputations.FindBasicInfoForCounterParty(externalUWLimitGridDto.get(i).getUwSysSeq(), brSysSeq));
			//cpViewMoreDetailDto.add(transactionService.getCPViewMoreDetail(26978l, 12l));
			
			
			//Step3 Mapping values into UWPrtcpntDto  from trxCPViewMoreDetailDto
			 //uwPrtcpntDto.add(uwPrtcpntMapper.CPViewMoreDetailDtoToUWPrtcpntDto(cpViewMoreDetailDto));
		}
			

			uwPrtcpntDto = uwPrtcpntMapper.CPViewMoreDetailDtosToUWPrtcpntDtos(cpViewMoreDetailDto);
			
			for (int i = 0; i < uwPrtcpntDto.size(); i++) {
				
				uwPrtcpntDto.get(i).setAgrExtLmtSysSeq(externalUWLimitGridDto.get(i).getSysSeq());
			}
			
		return uwPrtcpntDto;
			
	}

	
	
	@Transactional(propagation = Propagation.REQUIRED)
	public CPViewMoreDetailDto getUnderWriterList1(Long agrSysSeq) {
		
		
		//Step 1
		List<ExternalUWLimitGridDto> modelObjects = externalLimitUVRepository.getUnderWriterList(agrSysSeq);
		//Step2  taking a parameter brachSysseq
		//for (int i = 0; i < modelObjects.size(); i++) {
			
//		   CPViewMoreDetailDto trxCPViewMoreDetailDto = transactionService.getCPViewMoreDetail(modelObjects.get(1).getUwSysSeq(), 1L);
			CPViewMoreDetailDto cpViewMoreDetailDto = transComputations.FindBasicInfoForCounterParty(26978l, 12l);
			//modelObjects.get(i).setNK(trxCPViewMoreDetailDto.getDcrCustGrpSysSeq());
			
			//Step3 Mapping values into UWPrtcpntDto  from trxCPViewMoreDetailDto
			//uwPrtcpntDto.add(uwPrtcpntMapper.CPViewMoreDetailDtoToUWPrtcpntDto(cpViewMoreDetailDto));
			
		//}
		return   cpViewMoreDetailDto;
		
	}
	
	protected boolean isTestProfile() {

		String[] profiles = env.getActiveProfiles();

		if (Arrays.stream(profiles).anyMatch(n -> n.toString().equalsIgnoreCase("test"))) {
			return true;
		}
		return false;
	}

	
	/**
	 * This is the main method for deleting a Distribution record from the
	 * repository.
	 * 
	 * @author Syed Maqsood Hafeez
	 * @param distID   The Distribution sys sequence to be deleted
	 * @param versioNo The current (client side) version of the transaction
	 * @return D The newly entered model object
	 * @see com.corrtec.corrrisk.common.translog.TransLogService
	 */

	@SuppressWarnings("unused")
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void delete(Long trxDistSysSeq) {

		taskID = EnmSysTask.DELETE;

		// TODO: Add the authorization code later
		// AuthorizeUserAspect.authorizeUser(tableID, taskID, isTestProfile());

//		if (!uwPrtcpntRepository.existsByTrxDistSysSeq(trxDistSysSeq))
			//throw new CorrCustomException("dist.DistNotFound", null);

		
		uwPrtcpntRepository.deleteByTrxDistSysSeq(trxDistSysSeq);

	}
	
	
	public void updatePrtcExposureByCcyReval(Long trxDistSysSeq,BigDecimal avgRate) {
		uwPrtcpntRepository.updatePrtcExposureByCcyReval(trxDistSysSeq,avgRate);
	}
	


//	private long getSysSeq(UWPrtcpntModel modelObject) {
//		return modelObject.getSysSeq();
//	}

}
