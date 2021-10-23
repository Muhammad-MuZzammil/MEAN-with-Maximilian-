package com.corrtec.corrrisk.maturityschedule;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.corrrisk.common.DetailScreenCountsDto;
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.pendingnotification.PendingNotification;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.messaging.common.message.DealTokenValuesDto;
import com.corrtec.corrrisk.messaging.common.message.MessageService;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.transaction.TransactionMsgTokenDto;
//import com.corrtec.corrrisk.payment.PaymentModel;
//import com.corrtec.corrrisk.payment.PaymentService;
//import com.corrtec.corrrisk.paymenteffect.EnmPrivType;
//import com.corrtec.corrrisk.paymenteffect.PaymentEffectModel;
//import com.corrtec.corrrisk.paymenteffect.PaymentEffectService;
import com.corrtec.corrrisk.transaction.TransactionRepository;

@Service
public class MaturityScheduleService extends BaseService<MaturityScheduleModel> {

	MaturityScheduleRepository maturityScheduleRepository;
	ILoggerService logger;
//	PaymentEffectService paymentEffectService;
//	PaymentService paymentService;
	@Autowired
	private MessageSource messageSource;
	private MessageService messageService;
	private TransLogService dealLogger;
	private TransactionRepository transRepository;
	private PartBoughtRepository pbRepository;

	@Autowired
	public MaturityScheduleService(MaturityScheduleRepository maturityScheduleRepository,TransactionRepository transRepository,
			PartBoughtRepository pbRepository,@Qualifier("setupLogService") ILoggerService logger,TransLogService dealLogger,
			MessageService messageService) {
		super(maturityScheduleRepository, logger);
		this.tableID = EnmSysTable.TRANSACTION;
		this.maturityScheduleRepository = maturityScheduleRepository;
		this.dealLogger = dealLogger;
		this.transRepository = transRepository;
		this.pbRepository = pbRepository;
		this.messageService= messageService;
//		this.paymentEffectService = paymentEffectService;
//		this.paymentService = paymentService;
	}

	public MaturityScheduleModel add(MaturityScheduleModel maturityScheduleModel) {
		if(maturityScheduleModel.getProdSysSeq() == 0)
		{
			maturityScheduleModel.setProductModel(null);
			maturityScheduleModel.setProdSysSeq(null);
		}
		maturityScheduleModel = updateSequenceNo(maturityScheduleModel);
		this.secondaryTaskID = EnmSysTask.ADD_MATURITY_SCHEDULE;
		vldMaturityAdd(maturityScheduleModel);
		
		 maturityScheduleModel = super.add(maturityScheduleModel);
		
		 dealLogger.add(maturityScheduleModel.getSysSeq(), EnmSysTable.MATURITY_SCHEDULE, EnmSysTask.ADD_MATURITY_SCHEDULE, EnmSysStatus.Entered,
				 maturityScheduleModel.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() ? maturityScheduleModel.getTrxSysSeq() : maturityScheduleModel.getPartBoughtSysSeq() 
				 ,maturityScheduleModel.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() ? ConstDealType.T	: ConstDealType.PB);
		
//		 System.out.println("==========Start Message Generaion==========");
//			
//			MaturityScheduleMsgTknDto matSchMsgTokenDto = maturityScheduleRepository
//					.findMSFieldsForGenerateMsg(maturityScheduleModel.getSysSeq());
//			DealTokenValuesDto msdDalTokenValuesDto = new DealTokenValuesDto();
////			
//			fillMsTokenValuesDto(msdDalTokenValuesDto, matSchMsgTokenDto);
//			messageService.generateMessage(pvlTrxSysSeq,
//					(int) pveDealType.getDealTypeSysSeq(), taskID.getTaskID(),
//					enmNextStatus.getStatusId(), msdDalTokenValuesDto);
//			System.out.println("==========End Message Generaion==========");
			
		 return maturityScheduleModel;

	}

	public MaturityScheduleModel update(long sysSeq, MaturityScheduleModel model) {
		if(model.getProdSysSeq() == 0)
		{
			model.setProductModel(null);
			model.setProdSysSeq(null);
		}
		this.secondaryTaskID = EnmSysTask.MODIFY_MATURITY_SCHEDULE;
				
		 model = super.update(sysSeq, model);
		 dealLogger.add(model.getSysSeq(), EnmSysTable.MATURITY_SCHEDULE, EnmSysTask.MODIFY_MATURITY_SCHEDULE, EnmSysStatus.Modified,
				 model.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() ? model.getTrxSysSeq() : model.getPartBoughtSysSeq() 
				 ,model.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() ? ConstDealType.T	: ConstDealType.PB);

		 
		 return  model;
	}

	public void delete(long pvlsysSeq, int pviversionNo) {
		
		Optional<MaturityScheduleModel> maturityScheduleModel = maturityScheduleRepository.findById(pvlsysSeq);
		
		this.secondaryTaskID = EnmSysTask.DELETE_MATURITY_SCHEDULE;
		super.delete(pvlsysSeq, pviversionNo);
		
		if(maturityScheduleModel.get() != null) {
			dealLogger.add(maturityScheduleModel.get().getSysSeq(), EnmSysTable.MATURITY_SCHEDULE, EnmSysTask.ADD_MATURITY_SCHEDULE, EnmSysStatus.Entered,
				 maturityScheduleModel.get().getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() ? maturityScheduleModel.get().getTrxSysSeq() : maturityScheduleModel.get().getPartBoughtSysSeq() 
				 ,maturityScheduleModel.get().getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() ? ConstDealType.T : ConstDealType.PB);
		}
	}

	public List<PendingNotification> getDueOverDueForPartBought(long[] status) {
		return maturityScheduleRepository.getDueOverDueFromPartBought(status);
	}

	public List<PendingNotification> getDueOverDueiForTrans(long[] status) {
		return maturityScheduleRepository.getDueOverDueFromTransaction(status);
	}

	public MaturityScheduleModel updateSequenceNo(MaturityScheduleModel maturityScheduleModel) {

		// List<PaymentModel> lstPmt =
		// paymentRepository.findAllByTrxSysSeqOrPartBoughtSysSeqOrderBySysSeqDsc(paymentModel.getTrxSysSeq(),paymentModel.getPartBoughtSysSeq());
		List<MaturityScheduleModel> lstPmt;
		// System.out.println("MYRESULT: " +
		// paymentModel.getDealTypeSysSeq().equals((EnumDealType.T).getDealTypeSysSeq())
		// + " Transrefno :" + paymentModel.getTrxSysSeq());
		if (maturityScheduleModel.getDealTypeSysSeq().equals((EnumDealType.T).getDealTypeSysSeq())) {
			lstPmt = maturityScheduleRepository
					.findAllByTrxSysSeqOrderBySysSeqDesc(maturityScheduleModel.getTrxSysSeq());
		} else {
			lstPmt = maturityScheduleRepository
					.findAllByPartBoughtSysSeqOrderBySysSeqDesc(maturityScheduleModel.getPartBoughtSysSeq());
		}

		if (lstPmt.size() > 0) {

			Integer seqNo = lstPmt.get(0).getSeqNo();
			// System.out.println("MYPAYMENT" + sPaymentrefno);
			// Integer count = Integer.valueOf(sPaymentrefno.substring(3,6)) + 1;
			// System.out.println("MYCOUNT:" + count);
			seqNo = seqNo + 1;
			maturityScheduleModel.setSeqNo(seqNo);
			// System.out.println("MYPAYMENTUPDATED" + sPaymentrefno);

		} else {

			maturityScheduleModel.setSeqNo(Integer.valueOf(1));

			// System.out.println("ELSE Payment " + paymentModel.getPaymentRefNo());
		}

		return maturityScheduleModel;

	}
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public int deleteMat(Long maturityStatus)
	{
		System.out.println("DELETE MTRTY -> " + maturityStatus);
		return maturityScheduleRepository.deleteMat(maturityStatus);
	}
	
	public void updateStatusForDelete(Long maturitySysSeq) {
		maturityScheduleRepository.updateStatusForDelete(maturitySysSeq,-1L);
		
	}
	
	public void fillMsTokenValuesDto(DealTokenValuesDto dealTokenValuesDto,
			MaturityScheduleMsgTknDto matSchMsgTokenDto) {

		dealTokenValuesDto.setMsSysSeq(matSchMsgTokenDto.getSysSeq());
		dealTokenValuesDto.setMsTrxSysSeq(matSchMsgTokenDto.getTrxSysSeq());;
		dealTokenValuesDto.setMsPartBoughtSysSeq(matSchMsgTokenDto.getPartBoughtSysSeq());
		dealTokenValuesDto.setMaturityRefNo(matSchMsgTokenDto.getMaturityRefNo());
		dealTokenValuesDto.setExpPaymentDate(matSchMsgTokenDto.getExpPaymentDate());
		dealTokenValuesDto.setMsContrRefNo(matSchMsgTokenDto.getMsContrRefNo());
		dealTokenValuesDto.setMsCbname(matSchMsgTokenDto.getMsCbname());
	}
	
	public void vldMaturityAdd(MaturityScheduleModel maturityScheduleModel) {
		
		DetailScreenCountsDto dto = null;
		
		if (maturityScheduleModel.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq())
		{
			dto =  transRepository.getDetailScreenCountsTrx(maturityScheduleModel.getTrxSysSeq());
		}
		else
			if (maturityScheduleModel.getDealTypeSysSeq().longValue() == EnumDealType.PB.getDealTypeSysSeq())
			{
				dto =  pbRepository.getDetailScreenCountsTrxPb(maturityScheduleModel.getPartBoughtSysSeq());
			}
		
		if(dto != null)
		{
			
			if (dto.getBalanceAmountCv().compareTo(dto.getInProcessPaymentAmountCv().add(dto.getBidInProcessMatSchAmountCv()).add(maturityScheduleModel.getRiskAmtCV())) < 0  )
			{
				throw new CorrCustomException("maturity.vldMaturityAmtWithDealBalanceAmt", null);
				
			}
			
		}
		
		
		
		
			
		
	}
	
	

	@Override
	public long getSysSeq(MaturityScheduleModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(MaturityScheduleModel objModel, int s) {
		// TODO Auto-generated method stub
		objModel.setStatus(s);
	}

	@Override
	public int getStatus(MaturityScheduleModel objModel) {
		// TODO Auto-generated method stub
		return (int) objModel.getStatus();
	}

	@Override
	public int getVersionNo(MaturityScheduleModel objModel) {
		// TODO Auto-generated method stub
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(MaturityScheduleModel objModel, int v) {
		// TODO Auto-generated method stub
		objModel.setVersionNo(v);
	}

//	public String recivePayment(Locale locale, MaturityScheduleModel model, PaymentModel retModel,
//			String message) {
//		EnmPrivType prv = paymentEffectService.checkPrivilleges(retModel, null);
//		if (prv.getTaskID() != EnmPrivType.NONE.getTaskID()) {
//
//			List<PaymentEffectModel> paymentEffectDtos = paymentEffectService
//					.getPaymentEffectDtos(retModel.getSysSeq());
//
//			prv = paymentEffectService.approveAndPost(retModel.getSysSeq(), paymentEffectDtos,retModel,model);
//			
//			if (prv.getTaskID() == EnmPrivType.APPROVE_AND_POST.getTaskID()) {
//			updateStatus(retModel.getMaturitySysSeq(), retModel.getVersionNo(), EnmSysTask.RECIEVE_PAYMENT,
//					EnmSysStatus.Posted);
//			message = messageSource.getMessage("maturity.paymentRecieve", null, locale);
//			}
//		}
//		else
//		{
//			updateStatus(model.getSysSeq(), model.getVersionNo(), EnmSysTask.ADD, EnmSysStatus.InProcessAU);
//			message = messageSource.getMessage("maturity.paymentRecieve", null, locale);
//		}
//		return message;
//	}
//
//	public PaymentModel createPayment(MaturityScheduleModel model) {
//		PaymentModel retModel;
//		retModel = paymentService.getPaymentFromMaturity(model);
//
//		retModel = (PaymentModel) paymentService.add(retModel,false);
//		return retModel;
//	}

	public List<MaturityScheduleModel> getGrid(Long id) {
		// TODO Auto-generated method stub
		return maturityScheduleRepository.findAllByTrxSysSeqOrPartBoughtSysSeq(id, id);
	}

	public List<PendingNotification> setStatusandDaysOverDue(List<PendingNotification> dto, long dueDaysUpTo,
			boolean isDueOverDueGrid) {

		System.out.println("INSIDE SET STATUS");
		for (int i = 0; i < dto.size(); i++) {

			PendingNotification temp = dto.get(i);
			
			long status = dto.get(i).getStatus();
			if (status == EnmSysStatus.InProcessAU.getStatusId() || status == EnmSysStatus.InProcessDU.getStatusId()) {
				continue;
			}
			
			long diff = temp.getPaymentDate().getTime() - new Date().getTime();

			System.out.println("Difference is " + (diff / (1000 * 60 * 60 * 24)) + " days.");
			temp.setDaysOverDue((diff / (1000 * 60 * 60 * 24)) * -1);
			String statusDesc = "";
			diff = temp.getDaysOverDue();
//			if (diff > dueDaysUpTo) {
//				dto.remove(i);
//				i--;
//				continue;
//			}
			if (diff > 0) {
				statusDesc = "Overdue";
			} else if (diff+dueDaysUpTo < 0) {
				if (isDueOverDueGrid) {
					dto.remove(i);
					i--;
				} else {
					statusDesc = "Schedule";
					temp.setDaysOverDue(0L);
				}
			} else {
				statusDesc = "Due";
				temp.setDaysOverDue(0L);
			}
			temp.setStatusDescr(statusDesc);
//			Duration diff = Duration.between(temp.getPaymentDate(),new Date());
//			long diffDays = diff.toDays();
		}

		return dto;
	}
	
	public List<MaturityScheduleDto> setStatusandDaysOForMaturityGrid(List<MaturityScheduleDto> dto, long dueDaysUpTo,
			boolean isDueOverDueGrid) {
		
		System.out.println("INSIDE SET STATUS");
		for (int i = 0; i < dto.size(); i++) {

			MaturityScheduleDto temp = dto.get(i);
			
			long status = dto.get(i).getStatus();
			if (status == EnmSysStatus.InProcessAU.getStatusId() || status == EnmSysStatus.InProcessDU.getStatusId()) {
				
				continue;
			}
			else if (status == EnmSysStatus.Posted.getStatusId())
			{
				dto.remove(i);
				i--;
			}
			
			long diff = temp.getExpPaymentDate().getTime() - new Date().getTime();

			System.out.println("Difference is " + (diff / (1000 * 60 * 60 * 24)) + " days.");
			long daysOverDue = ((diff / (1000 * 60 * 60 * 24)) * -1);
			String statusDesc = "";
			diff = daysOverDue;
			
			if (diff > 0) {
				statusDesc = "Overdue";
			} else if (diff + dueDaysUpTo > 0 )
			{
				statusDesc = "Due";
			}
			else if (diff < 0) {
				if (isDueOverDueGrid) {
					dto.remove(i);
					i--;
				} else {
					statusDesc = "Schedule";
					daysOverDue = (0L);
				}
			} else {
				statusDesc = "Due";
			}
			temp.setStatusDescr(statusDesc);
//			Duration diff = Duration.between(temp.getPaymentDate(),new Date());
//			long diffDays = diff.toDays();
		}
		
		return dto;
//		return new PagedResult<MaturityScheduleModel>(dto
//                .stream()
//                .map(MaturityScheduleModel::createDto)
//                .sorted(comparing(MaturityScheduleModel::getDatum))
//                .collect(toList()), pageDto.getTotalElements(), pageDto.getTotalPages();
//
//		return pageDto;
	}
	
	public int updateMaturityScheduleByTrxSysSeqCcyRevalProcess(Long trxSysSeq , BigDecimal avgRate) {
		return maturityScheduleRepository.updateMaturityScheduleByTrxSysSeqCcyRevalProcess(trxSysSeq ,avgRate);
	}
	
	
	public int updateMaturityScheduleByPbSysSeqCcyRevalProcess(Long partBoughtSysSeq , BigDecimal avgRate) {
		return maturityScheduleRepository.updateMaturityScheduleByPbSysSeqCcyRevalProcess(partBoughtSysSeq ,avgRate);
	}

}
