package com.corrtec.corrrisk.payment;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.print.attribute.standard.DateTimeAtCompleted;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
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
import com.corrtec.corrrisk.common.EnumDealType;
import com.corrtec.corrrisk.common.constants.ConstDealType;
import com.corrtec.corrrisk.common.enums.EnumStatusModePolicy;
import com.corrtec.corrrisk.common.pendingnotification.PendingNotification;
import com.corrtec.corrrisk.common.translog.TransLogService;
import com.corrtec.corrrisk.maturityschedule.MaturityScheduleModel;
import com.corrtec.corrrisk.maturityschedule.MaturityScheduleRepository;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partbought.PartBoughtService;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionService;



@Service
public class PaymentService extends BaseService<PaymentModel>{

	
	private PaymentRepository paymentRepository;
	private TransactionService transactionService;
	private PartBoughtService partBoughtService;
	private PaymentMapper paymentMapper;
	private MaturityScheduleRepository msRepository;
	private TransLogService dealLogger;
	
	ILoggerService logger;
	
	@Autowired
	public PaymentService(PaymentRepository paymentRepository,@Qualifier("setupLogService") ILoggerService logger
			,TransactionService transactionService,PaymentMapper paymentMapper,PartBoughtService partBoughtService,
			MaturityScheduleRepository msRepository,TransLogService dealLogger) {
		super(paymentRepository, logger);
		this.tableID = EnmSysTable.PAYMENT;
		this.paymentRepository = paymentRepository;
		this.transactionService = transactionService;
		this.partBoughtService = partBoughtService;
		this.paymentMapper = paymentMapper;
		this.msRepository = msRepository;
		this.dealLogger = dealLogger;
	}

	
	
	
	public List<PaymentModel> getGrid(Long id) {
		
		return paymentRepository.findAllByTrxSysSeqOrPartBoughtSysSeq(id,id);
		
	}
	
	public List<PendingNotification> getPaymentNotifiForPartBought(long[] status)
	{
		return paymentRepository.getPendingNotificationFromPartBought(status);
	}
	
	public List<PendingNotification> getPaymentNotifiForTrans(long[] status)
	{
		return paymentRepository.getPendingNotificationFromTransaction(status);
	}
	
	public PaymentModel add(PaymentModel paymentModel,boolean isAutoCreted,boolean pvbIsCallFromBatch) {
		
		vldPayment(paymentModel,null,isAutoCreted);
		
		paymentModel = updatePaymentRefNo(paymentModel);
		if( pvbIsCallFromBatch)
		{
			paymentModel =  super.add(paymentModel,true/*CallFromBatchProcess*/);
		}
		else 
		{
			paymentModel =  super.add(paymentModel);
		}
 
		if(pvbIsCallFromBatch)
		{
			dealLogger.addSystemLog(paymentModel.getSysSeq(), EnmSysTable.PAYMENT, EnmSysTask.ADD, EnmSysStatus.Entered,
					paymentModel.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() ? paymentModel.getTrxSysSeq() : paymentModel.getPartBoughtSysSeq() ,
							ConstDealType.PP);
			
		}
		else
		{
			dealLogger.add(paymentModel.getSysSeq(), EnmSysTable.PAYMENT, EnmSysTask.ADD, EnmSysStatus.Entered,
				paymentModel.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() ? paymentModel.getTrxSysSeq() : paymentModel.getPartBoughtSysSeq() ,
						ConstDealType.PP);
		}
		
		return paymentModel;
	}
	
	public PaymentModel update(Long id,PaymentModel paymentModel) {
		
		vldPayment(paymentModel,id,false);
		
		paymentModel = updatePaymentRefNo(paymentModel);
	
		paymentModel =	super.update(id,paymentModel);
		
		dealLogger.add(paymentModel.getSysSeq(), EnmSysTable.PAYMENT, EnmSysTask.MODIFY, EnmSysStatus.Modified,
				paymentModel.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() ? paymentModel.getTrxSysSeq() : paymentModel.getPartBoughtSysSeq() ,
						ConstDealType.PP);
		
		return paymentModel;
	}
	
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public int paymentPosted(Long paymentSysSeq,PaymentModel paymentModel)
	{
		return paymentRepository.paymentPosted(paymentSysSeq,paymentModel.getStatus(),paymentModel.getDealBalanceAmt(),paymentModel.getDealBalanceAmtCV());
	}
	
	
	public boolean vldPayment(PaymentModel paymentModel,Long id,boolean isAutoCreated) {
		System.out.println("inside pvld payment");
		if (paymentModel.getPaymentAmtCV().compareTo(BigDecimal.ZERO) <= 0)
		{	System.out.println("inside pvld payment vld zero exception");
			throw new CorrCustomException("payment.PaymentAmtGtrThanZero",null);
			
		}
		
		TransactionModel transModel;
		PartBoughtModel partBoughtModel;
		BigDecimal dealBalanceAmtCV;
		
		List<PaymentModel> lstPmt;
		
		if(paymentModel.getDealTypeSysSeq().equals((EnumDealType.T).getDealTypeSysSeq()))
		{
			transModel = transactionService.getDetail(paymentModel.getTrxSysSeq());
			lstPmt =	paymentRepository.findAllByTrxSysSeqOrderBySysSeqDesc(paymentModel.getTrxSysSeq());
			dealBalanceAmtCV = transModel.getBalAmountCv();
			System.out.println("payment date compasision");
			if (paymentModel.getPaymentDate().compareTo(transModel.getOrigStDate()) < 0)
			{
				throw new CorrCustomException("payment.PaymentDateGtrThanOpeningDate",null);
			}
			
			
		}
		else
		{
			partBoughtModel = partBoughtService.getDetail(paymentModel.getPartBoughtSysSeq());

			lstPmt = paymentRepository.findAllByPartBoughtSysSeqOrderBySysSeqDesc(paymentModel.getPartBoughtSysSeq());

			dealBalanceAmtCV = partBoughtModel.getBalAmountCv();
	
			if (paymentModel.getPaymentDate().compareTo(partBoughtModel.getOrigPurchaseDate()) < 0)
			{
				throw new CorrCustomException("payment.PaymentDateGtrThanOpeningDatePB",null);
			}
		}
			
		if(lstPmt != null && lstPmt.size() > 0) {
			
			List<PaymentModel> lstTemp =  lstPmt.stream()
					.filter(t -> t.getStatus() !=  EnmSysStatus.Posted.getStatusId() && !(t.getSysSeq().equals(id) ))
					.collect(Collectors.toList());

			if( lstTemp != null && lstTemp.size() > 0) 
			{
				BigDecimal sum = lstTemp.stream().map(t -> t.getPaymentAmtCV()).reduce((x, y) -> x.add(y)).get();
			
				if (dealBalanceAmtCV.compareTo(sum.add(paymentModel.getPaymentAmtCV())) == -1 && isAutoCreated)
				{
					throw new CorrCustomException("payment.OutstandingPayments",null);
				}
				if (dealBalanceAmtCV.compareTo(sum.add(paymentModel.getPaymentAmtCV())) == -1)
				{
					throw new CorrCustomException("payment.PaymentAmtGtrThanBal",null);
				}
			}

			if (paymentModel.getPaymentDate().compareTo(new Date()) >= 0)
			{
				throw new CorrCustomException("payment.paymentCannotGreaterCurrentDate",null);
			}
			
		}

		return true;
	}	
	
	
	public PaymentModel updatePaymentRefNo(PaymentModel paymentModel) {
		
		System.out.println("inside updatePaymentRefNo");
	List<PaymentModel> lstPmt;
	if(paymentModel.getDealTypeSysSeq().equals((EnumDealType.T).getDealTypeSysSeq()))
	{
		lstPmt = paymentRepository.findAllByTrxSysSeqOrderBySysSeqDesc(paymentModel.getTrxSysSeq());
	}
	else
	{
		lstPmt = paymentRepository.findAllByPartBoughtSysSeqOrderBySysSeqDesc(paymentModel.getPartBoughtSysSeq());
	}
	System.out.println("before lst updatePaymentRefNo");
	if(lstPmt.size() > 0)
	{
		
		 String  sPaymentrefno = lstPmt.get(0).getPaymentRefNo();

		 Integer count = Integer.valueOf(sPaymentrefno.substring(3,6)) + 1;
		 sPaymentrefno = "P-" + String.format("%04d", count);
		 paymentModel.setPaymentRefNo(sPaymentrefno);
		 
	}
	else {
			System.out.println("create refno updatePaymentRefNo");
			paymentModel.setPaymentRefNo("p-" + String.format("%04d", 1));
		 }
		
		return paymentModel;
	
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public PaymentModel AutoCreatePaymentForPaid(Long dealSysSeq ,EnumDealType dealType,BigDecimal dealBalAmount,
										BigDecimal dealBalAmountCv, Long ccySysSeq,BigDecimal ccyRate,boolean pvbIsCallFromBatch)
	{
		
		PaymentModel pm = new PaymentModel();
		if(dealType.getDealTypeSysSeq() == EnumDealType.T.getDealTypeSysSeq())
		pm.setTrxSysSeq(dealSysSeq);
		else if(dealType.getDealTypeSysSeq() == EnumDealType.PB.getDealTypeSysSeq())
		pm.setPartBoughtSysSeq(dealSysSeq);
		pm.setDealTypeSysSeq(dealType.getDealTypeSysSeq());
		pm.setDealBalanceAmt(dealBalAmount);
		pm.setDealBalanceAmtCV( dealBalAmountCv);
		pm.setPaymentAmt(dealBalAmount);
		pm.setPaymentAmtCV(dealBalAmountCv);
		pm.setPaymentDate(new Date());
		pm.setCcySysSeq(ccySysSeq);
		pm.setCcyRate(ccyRate);
		pm.setStatus(EnmSysStatus.Entered.getStatusIdInt());
		pm.setVersionNo(0);
		
		return  this.add(pm,true,pvbIsCallFromBatch);
		
	}
	
	
	public void cancel(long paymentSysSeq) {
		
		PaymentModel pm =  getDetail(paymentSysSeq);
		if(pm.getMaturitySysSeq() != null)
		{
			msRepository.updateMaturityScheduleStatus(pm.getMaturitySysSeq(), EnmSysStatus.Entered.getStatusId());
			delete(paymentSysSeq);
		}
		else {
				pm.setStatus(EnmSysStatus.Entered.getStatusId());
				super.update(paymentSysSeq,pm);
			 }
	}
	
	public void delete(long pvlsysSeq, int pviversionNo) {
		PaymentModel paymentModel =  getDetail(pvlsysSeq);
		
		super.delete(pvlsysSeq, pviversionNo);
		
		dealLogger.add(paymentModel.getSysSeq(), EnmSysTable.PAYMENT, EnmSysTask.DELETE, EnmSysStatus.Modified,
				paymentModel.getDealTypeSysSeq().longValue() == EnumDealType.T.getDealTypeSysSeq() ? paymentModel.getTrxSysSeq() : paymentModel.getPartBoughtSysSeq() ,
						ConstDealType.PP);
	}
	
	public PaymentModel getPaymentFromMaturity(MaturityScheduleModel model) {
		PaymentDto dto = new PaymentDto();
		if(model.getDealTypeSysSeq() == 1) {
			System.out.println(" getPaymentFromTrxMaturity trx sysseq " + model.getSeqNo());
			 dto = paymentRepository.getPaymentFromTrxMaturity(model.getSysSeq());
		}
		else if(model.getDealTypeSysSeq() == 3)
		{
			 dto = paymentRepository.getPaymentFromPBMaturity(model.getSysSeq());
		}
		dto.setPaymentDate(new Date());
		System.out.println("creashed before mapper");
		return paymentMapper.PaymentDtoToPaymentModel(dto);
	}
	
	
	public PaymentModel getDetailById(Long id) {
		return paymentRepository.getDetailById(id);
	}
	
	
	public  PaymentModel getDetailByMatSysSeq(Long maturitySysSeq) {
		return paymentRepository.getDetailByMatSysSeq(maturitySysSeq);
	}
	
	
	public int updatePaymentAmtByTrxSysSeqCcyRevalProcess(Long trxSysSeq , BigDecimal avgRate) {
		return paymentRepository.updatePaymentAmtByTrxSysSeqCcyRevalProcess(trxSysSeq ,avgRate);
	}
	
	
	public int updatePaymentAmtByPbSysSeqCcyRevalProcess(Long partBoughtSysSeq , BigDecimal avgRate) {
		return paymentRepository.updatePaymentAmtByPbSysSeqCcyRevalProcess(partBoughtSysSeq ,avgRate);
	}

	
	@Override
	public long getSysSeq(PaymentModel objModel) {
		return objModel.getSysSeq();
	}

	@Override
	public void setStatus(PaymentModel objModel, int s) {
		objModel.setStatus(s);
	}

	@Override
	public int getStatus(PaymentModel objModel) {
		return (int)objModel.getStatus();
	}

	@Override
	public int getVersionNo(PaymentModel objModel) {
		return objModel.getVersionNo();
	}

	@Override
	public void setVersionNo(PaymentModel objModel, int v) {
		objModel.setVersionNo(v);
	}

	
	
	

}
