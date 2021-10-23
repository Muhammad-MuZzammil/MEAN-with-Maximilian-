package com.corrtec.corrrisk.globalsearch;

import java.math.BigDecimal;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import javax.transaction.Transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.menu.MenuModel;
import com.corrtec.core.common.menu.MenuRepository;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.setup.goods.GoodsModel;
import com.corrtec.corrrisk.common.constants.ConstSysStatus;
import com.corrtec.corrrisk.distamend.DistributionAmendRepository;
import com.corrtec.corrrisk.distribution.DistributionModel;
import com.corrtec.corrrisk.distribution.DistributionRepository;
import com.corrtec.corrrisk.partbought.PartBoughtModel;
import com.corrtec.corrrisk.partbought.PartBoughtRepository;
import com.corrtec.corrrisk.partboughtammendment.PartBoghtAmmendmentGridDto;
import com.corrtec.corrrisk.partboughtammendment.PartBoughtAmmendmentRepository;
import com.corrtec.corrrisk.transaction.TransactionModel;
import com.corrtec.corrrisk.transaction.TransactionRepository;
import com.corrtec.corrrisk.transactionamendment.TransactionAmendmentRepository;

@Service
public class GlobalSearchService extends BaseService<GlobalSearchGridDto> {

//	@Query("SELECT c FROM :dealType c WHERE "
//			+ "(:tfsRefNoCT is null or c.tfsRefNo LIKE %:tfsRefNoCT% or :tfsRefNoSW is null or c.tfsRefNo LIKE :tfsRefNoSW%) "
//			+ "and (:gdsName is null or c.gdsName = :gdsName)"
//			+ "")

	@Autowired
	TransactionRepository transactionRepository;
	@Autowired
	PartBoughtRepository partBoughtRepository;
	@Autowired
	DistributionRepository distributionRepository;
	@Autowired
	TransactionAmendmentRepository transactionAmendmentRepository;
	@Autowired
	PartBoughtAmmendmentRepository partBoughtAmmendmentRepository;
	@Autowired
	DistributionAmendRepository distributionAmendRepository;
	@Autowired
	MenuRepository menuRepository;

	List<GlobalSearchGridDto> searchByDeal(GlobalSearchDto globalSearchDto) {
		List<GlobalSearchGridDto> gridModel = null;
		List<MenuModel> menuModel;
		if (globalSearchDto.getDcr() == true)
			globalSearchDto.setDcrV(1);
		else
			globalSearchDto.setDcrV(0);
		if (globalSearchDto.getIcr() == true)
			globalSearchDto.setIcrV(1);
		else
			globalSearchDto.setIcrV(0);
		if (globalSearchDto.getRdoBid() == true)
			globalSearchDto.setBid(1);
		else
			globalSearchDto.setBid(0);
		if (globalSearchDto.getRdoCredit() == true)
			globalSearchDto.setCredit(1);
		else
			globalSearchDto.setCredit(0);				
		java.util.Date date = new java.util.Date();
		Calendar calendarAllLesserDate = Calendar.getInstance();
		Calendar calendarAllGreaterDate = Calendar.getInstance();
		calendarAllLesserDate.setTime(date);
		calendarAllLesserDate.add(calendarAllLesserDate.DATE, -99999);
		calendarAllGreaterDate.setTime(date);
		calendarAllGreaterDate.add(calendarAllGreaterDate.DATE, 99999);
		java.util.Date allLesserDate = calendarAllLesserDate.getTime();
		java.util.Date allGreaterDate = calendarAllGreaterDate.getTime();
		if (globalSearchDto.getDealType().equals("T")) {
			List<GlobalSearchGridDto> model = transactionRepository.getGLobalSearchGridTransaction(
					globalSearchDto.getContrRefNo(), 
					globalSearchDto.getContrRefNoOptions(), 
					globalSearchDto.getTfsRefNo(), 
					globalSearchDto.getTfsRefNoOptions(), 
					globalSearchDto.getOthRefNo(), 
					globalSearchDto.getOthRefNoOptions(),
					globalSearchDto.getDealAmount(), 
					globalSearchDto.getDealAmount2(), 
					globalSearchDto.getDealAmountOptions(), 
					globalSearchDto.getDcr(),
					globalSearchDto.getDcrV(),
					globalSearchDto.getIcr(),
					globalSearchDto.getIcrV(),
					globalSearchDto.getOriginalOpeningDate(), 
					globalSearchDto.getOriginalOpeningDate2(), 
					globalSearchDto.getOriginalOpeningDateOptions(), 
					globalSearchDto.getOpeningDate(), 
					globalSearchDto.getOpeningDate2(), 
					globalSearchDto.getOpeningDateOptions(), 
					globalSearchDto.getMatDate(), 
					globalSearchDto.getMatDate2(), 
					globalSearchDto.getMatDateOptions(), 
					globalSearchDto.getBid(), 
					globalSearchDto.getCredit(),
					","+globalSearchDto.getStatus()+",",
					globalSearchDto.getCcySysSeq(), 
					globalSearchDto.getBranchSysSeq(), 
					globalSearchDto.getCpSysSeq(), 
					globalSearchDto.getCtrySysSeq(), 
					globalSearchDto.getProdSysSeq(), 
					globalSearchDto.getGdsSysSeq(), 
					globalSearchDto.getBeneSysSeq(),
					allLesserDate,
					allGreaterDate,
					globalSearchDto.getUsrSysSeq()
					);
			
			for (int i = 0; i < model.size(); i++) {
				menuModel = menuRepository.fetchByDealTypeAndStatus(model.get(i).getDealType(), model.get(i).getStatus());
				model.get(i).setMenuSysSeq(menuModel.get(0).getId());
				model.get(i).setRouterPath(menuModel.get(0).getRouterPath());
				model.get(i).setActionUrl(menuModel.get(0).getActionUrl());
				model.get(i).setFldrCod(menuModel.get(0).getFldrCod());
				model.get(i).setFldrKey(menuModel.get(0).getFldrKey());
				model.get(i).setStsList(menuModel.get(0).getStsList());
			}
			
			gridModel = model;
		}
		if (globalSearchDto.getDealType().equals("PB")) {
			List<GlobalSearchGridDto> model = partBoughtRepository.getGLobalSearchGridPartBought(
					globalSearchDto.getContrRefNo(), 
					globalSearchDto.getContrRefNoOptions(), 
					globalSearchDto.getSellerRefNo(), 
					globalSearchDto.getSellerRefNoOptions(), 
					globalSearchDto.getTfsRefNo(), 
					globalSearchDto.getTfsRefNoOptions(), 
					globalSearchDto.getOthRefNo(), 
					globalSearchDto.getOthRefNoOptions(),
					globalSearchDto.getDealAmount(), 
					globalSearchDto.getDealAmount2(), 
					globalSearchDto.getDealAmountOptions(), 
					globalSearchDto.getDcr(),
					globalSearchDto.getDcrV(),
					globalSearchDto.getIcr(),
					globalSearchDto.getIcrV(),
					globalSearchDto.getOriginalOpeningDate(), 
					globalSearchDto.getOriginalOpeningDate2(), 
					globalSearchDto.getOriginalOpeningDateOptions(), 
					globalSearchDto.getOpeningDate(), 
					globalSearchDto.getOpeningDate2(), 
					globalSearchDto.getOpeningDateOptions(), 
					globalSearchDto.getMatDate(), 
					globalSearchDto.getMatDate2(), 
					globalSearchDto.getMatDateOptions(), 
					globalSearchDto.getBid(), 
					globalSearchDto.getCredit(),
					","+globalSearchDto.getStatus()+",",
					globalSearchDto.getCcySysSeq(), 
					globalSearchDto.getBranchSysSeq(), 
					globalSearchDto.getCpSysSeq(), 
					globalSearchDto.getCtrySysSeq(), 
					globalSearchDto.getProdSysSeq(), 
					globalSearchDto.getGdsSysSeq(), 
					globalSearchDto.getBeneSysSeq(),
					allLesserDate,
					allGreaterDate,
					globalSearchDto.getUsrSysSeq()
					);
			
			for (int i = 0; i < model.size(); i++) {
				menuModel = menuRepository.fetchByDealTypeAndStatus(model.get(i).getDealType(), model.get(i).getStatus());
				model.get(i).setMenuSysSeq(menuModel.get(0).getId());
				model.get(i).setRouterPath(menuModel.get(0).getRouterPath());
				model.get(i).setActionUrl(menuModel.get(0).getActionUrl());
				model.get(i).setFldrCod(menuModel.get(0).getFldrCod());
				model.get(i).setFldrKey(menuModel.get(0).getFldrKey());
				model.get(i).setStsList(menuModel.get(0).getStsList());
			}
				
			gridModel = model;
		}
		if (globalSearchDto.getDealType().equals("D")) {
			List<GlobalSearchGridDto> model = distributionRepository.getGLobalSearchGridDistribution(
					globalSearchDto.getContrRefNo(), 
					globalSearchDto.getContrRefNoOptions(), 
					globalSearchDto.getTfsRefNo(), 
					globalSearchDto.getTfsRefNoOptions(), 
					globalSearchDto.getOthRefNo(), 
					globalSearchDto.getOthRefNoOptions(),
					globalSearchDto.getDealAmount(), 
					globalSearchDto.getDealAmount2(), 
					globalSearchDto.getDealAmountOptions(), 
					globalSearchDto.getDcr(),
					globalSearchDto.getDcrV(),
					globalSearchDto.getIcr(),
					globalSearchDto.getIcrV(),
					globalSearchDto.getOriginalOpeningDate(), 
					globalSearchDto.getOriginalOpeningDate2(), 
					globalSearchDto.getOriginalOpeningDateOptions(), 
					globalSearchDto.getOpeningDate(), 
					globalSearchDto.getOpeningDate2(), 
					globalSearchDto.getOpeningDateOptions(), 
					globalSearchDto.getMatDate(), 
					globalSearchDto.getMatDate2(), 
					globalSearchDto.getMatDateOptions(), 
					globalSearchDto.getBid(), 
					globalSearchDto.getCredit(),
					","+globalSearchDto.getStatus()+",",
					globalSearchDto.getCcySysSeq(), 
					globalSearchDto.getBranchSysSeq(), 
					globalSearchDto.getCpSysSeq(), 
					globalSearchDto.getCtrySysSeq(),
					globalSearchDto.getProdSysSeq(), 
					globalSearchDto.getGdsSysSeq(), 
					globalSearchDto.getBeneSysSeq(),
					allLesserDate,
					allGreaterDate,
					globalSearchDto.getUsrSysSeq()
					);
			
			for (int i = 0; i < model.size(); i++) {
				menuModel = menuRepository.fetchByDealTypeAndStatus(model.get(i).getDealType(), model.get(i).getStatus());
				model.get(i).setMenuSysSeq(menuModel.get(0).getId());
				model.get(i).setRouterPath(menuModel.get(0).getRouterPath());
				model.get(i).setActionUrl(menuModel.get(0).getActionUrl());
				model.get(i).setFldrCod(menuModel.get(0).getFldrCod());
				model.get(i).setFldrKey(menuModel.get(0).getFldrKey());
				model.get(i).setStsList(menuModel.get(0).getStsList());
			}
			
			gridModel = model;
		}

		if (globalSearchDto.getDealType().equals("TA")) {
			List<GlobalSearchGridDto> model = transactionAmendmentRepository.getGLobalSearchGridTransactionAmendment(
					globalSearchDto.getContrRefNo(), 
					globalSearchDto.getContrRefNoOptions(), 
					globalSearchDto.getTfsRefNo(), 
					globalSearchDto.getTfsRefNoOptions(), 
					globalSearchDto.getOthRefNo(), 
					globalSearchDto.getOthRefNoOptions(),
					globalSearchDto.getDealAmount(), 
					globalSearchDto.getDealAmount2(), 
					globalSearchDto.getDealAmountOptions(), 
					globalSearchDto.getDcr(),
					globalSearchDto.getDcrV(),
					globalSearchDto.getIcr(),
					globalSearchDto.getIcrV(),
					globalSearchDto.getOriginalOpeningDate(), 
					globalSearchDto.getOriginalOpeningDate2(), 
					globalSearchDto.getOriginalOpeningDateOptions(), 
					globalSearchDto.getOpeningDate(), 
					globalSearchDto.getOpeningDate2(), 
					globalSearchDto.getOpeningDateOptions(), 
					globalSearchDto.getMatDate(), 
					globalSearchDto.getMatDate2(), 
					globalSearchDto.getMatDateOptions(), 
					globalSearchDto.getBid(), 
					globalSearchDto.getCredit(),
					","+globalSearchDto.getStatus()+",",
					globalSearchDto.getCcySysSeq(), 
					globalSearchDto.getBranchSysSeq(), 
					globalSearchDto.getCpSysSeq(), 
					globalSearchDto.getCtrySysSeq(), 
					globalSearchDto.getProdSysSeq(), 
					globalSearchDto.getGdsSysSeq(), 
					globalSearchDto.getBeneSysSeq(),
					allLesserDate,
					allGreaterDate,
					globalSearchDto.getUsrSysSeq()
					);
			
			for (int i = 0; i < model.size(); i++) {
				menuModel = menuRepository.fetchByDealTypeAndStatus(model.get(i).getDealType(), model.get(i).getStatus());
				model.get(i).setMenuSysSeq(menuModel.get(0).getId());
				model.get(i).setRouterPath(menuModel.get(0).getRouterPath());
				model.get(i).setActionUrl(menuModel.get(0).getActionUrl());
				model.get(i).setFldrCod(menuModel.get(0).getFldrCod());
				model.get(i).setFldrKey(menuModel.get(0).getFldrKey());
				model.get(i).setStsList(menuModel.get(0).getStsList());
			}
			
			gridModel = model;
		}
		if (globalSearchDto.getDealType().equals("PBA")) {
			List<GlobalSearchGridDto> model = partBoughtAmmendmentRepository.getGLobalSearchGridPartBoughtAmendment(
					globalSearchDto.getContrRefNo(), 
					globalSearchDto.getContrRefNoOptions(), 
					globalSearchDto.getSellerRefNo(), 
					globalSearchDto.getSellerRefNoOptions(), 
					globalSearchDto.getTfsRefNo(), 
					globalSearchDto.getTfsRefNoOptions(), 
					globalSearchDto.getOthRefNo(), 
					globalSearchDto.getOthRefNoOptions(),
					globalSearchDto.getDealAmount(), 
					globalSearchDto.getDealAmount2(), 
					globalSearchDto.getDealAmountOptions(), 
					globalSearchDto.getDcr(),
					globalSearchDto.getDcrV(),
					globalSearchDto.getIcr(),
					globalSearchDto.getIcrV(),
					globalSearchDto.getOriginalOpeningDate(), 
					globalSearchDto.getOriginalOpeningDate2(), 
					globalSearchDto.getOriginalOpeningDateOptions(), 
					globalSearchDto.getOpeningDate(), 
					globalSearchDto.getOpeningDate2(), 
					globalSearchDto.getOpeningDateOptions(), 
					globalSearchDto.getMatDate(), 
					globalSearchDto.getMatDate2(), 
					globalSearchDto.getMatDateOptions(), 
					globalSearchDto.getBid(), 
					globalSearchDto.getCredit(),
					","+globalSearchDto.getStatus()+",",
					globalSearchDto.getCcySysSeq(), 
					globalSearchDto.getBranchSysSeq(), 
					globalSearchDto.getCpSysSeq(), 
					globalSearchDto.getCtrySysSeq(), 
					globalSearchDto.getProdSysSeq(), 
					globalSearchDto.getGdsSysSeq(), 
					globalSearchDto.getBeneSysSeq(),
					allLesserDate,
					allGreaterDate,
					globalSearchDto.getUsrSysSeq()
					);
			
			for (int i = 0; i < model.size(); i++) {
				menuModel = menuRepository.fetchByDealTypeAndStatus(model.get(i).getDealType(), model.get(i).getStatus());
				model.get(i).setMenuSysSeq(menuModel.get(0).getId());
				model.get(i).setRouterPath(menuModel.get(0).getRouterPath());
				model.get(i).setActionUrl(menuModel.get(0).getActionUrl());
				model.get(i).setFldrCod(menuModel.get(0).getFldrCod());
				model.get(i).setFldrKey(menuModel.get(0).getFldrKey());
				model.get(i).setStsList(menuModel.get(0).getStsList());
			}
				
			gridModel = model;
		}
		if (globalSearchDto.getDealType().equals("DA")) {
			List<GlobalSearchGridDto> model = distributionAmendRepository.getGLobalSearchGridDistributionAmendment(
					globalSearchDto.getContrRefNo(), 
					globalSearchDto.getContrRefNoOptions(), 
					globalSearchDto.getTfsRefNo(), 
					globalSearchDto.getTfsRefNoOptions(), 
					globalSearchDto.getOthRefNo(), 
					globalSearchDto.getOthRefNoOptions(),
					globalSearchDto.getDealAmount(), 
					globalSearchDto.getDealAmount2(), 
					globalSearchDto.getDealAmountOptions(), 
					globalSearchDto.getDcr(),
					globalSearchDto.getDcrV(),
					globalSearchDto.getIcr(),
					globalSearchDto.getIcrV(),
					globalSearchDto.getOriginalOpeningDate(), 
					globalSearchDto.getOriginalOpeningDate2(), 
					globalSearchDto.getOriginalOpeningDateOptions(), 
					globalSearchDto.getOpeningDate(), 
					globalSearchDto.getOpeningDate2(), 
					globalSearchDto.getOpeningDateOptions(), 
					globalSearchDto.getMatDate(), 
					globalSearchDto.getMatDate2(), 
					globalSearchDto.getMatDateOptions(), 
					globalSearchDto.getBid(), 
					globalSearchDto.getCredit(),
					","+globalSearchDto.getStatus()+",",
					globalSearchDto.getCcySysSeq(), 
					globalSearchDto.getBranchSysSeq(), 
					globalSearchDto.getCpSysSeq(), 
					globalSearchDto.getCtrySysSeq(),
					globalSearchDto.getProdSysSeq(), 
					globalSearchDto.getGdsSysSeq(), 
					globalSearchDto.getBeneSysSeq(),
					allLesserDate,
					allGreaterDate,
					globalSearchDto.getUsrSysSeq()
					);
			
			for (int i = 0; i < model.size(); i++) {
				menuModel = menuRepository.fetchByDealTypeAndStatus(model.get(i).getDealType(), model.get(i).getStatus());
				model.get(i).setMenuSysSeq(menuModel.get(0).getId());
				model.get(i).setRouterPath(menuModel.get(0).getRouterPath());
				model.get(i).setActionUrl(menuModel.get(0).getActionUrl());
				model.get(i).setFldrCod(menuModel.get(0).getFldrCod());
				model.get(i).setFldrKey(menuModel.get(0).getFldrKey());
				model.get(i).setStsList(menuModel.get(0).getStsList());
			}
			
			gridModel = model;
		}
		if (gridModel == null || gridModel.isEmpty())
		{
			throw new CorrCustomException("generic.RecrdNotFound", null);
		}
		return gridModel;		
	}

	 
	public int[] getStatusArray(String status) {
	
		int[] numbers;
		numbers = Arrays.asList(status.split(",")).stream()
				  .map(String::trim)
				  .mapToInt(Integer::parseInt).toArray();
		return numbers;
	}

	@Override
	public long getSysSeq(GlobalSearchGridDto objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setStatus(GlobalSearchGridDto objModel, int s) {
		// TODO Auto-generated method stub

	}

	@Override
	public int getStatus(GlobalSearchGridDto objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getVersionNo(GlobalSearchGridDto objModel) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setVersionNo(GlobalSearchGridDto objModel, int v) {
		// TODO Auto-generated method stub

	}

}
