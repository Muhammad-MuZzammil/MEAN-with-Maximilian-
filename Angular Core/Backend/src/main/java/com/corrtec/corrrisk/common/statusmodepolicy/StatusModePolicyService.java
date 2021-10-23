package com.corrtec.corrrisk.common.statusmodepolicy;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import com.corrtec.core.base.BaseService;
import com.corrtec.corrrisk.transaction.TransactionStatusListDto;

@Service
public class StatusModePolicyService extends BaseService<StatusModePolicyModel>{
	
	
	private StatusModePolicyRepository statusModePolicyRepository;
	
	
	
	@Autowired
	public StatusModePolicyService(StatusModePolicyRepository statusModePolicyRepository) {
		this.statusModePolicyRepository = statusModePolicyRepository;
		
	}
	
	
	
	public boolean findDealStatusInStatusModePolicy(long statusModeCode, int dealStatusToFind) {
		
		List<Integer> dealStatusList = getStatusModelPolicyList(statusModeCode);
		System.out.println("inside find dealstatus to find "+ dealStatusToFind + " result "+ dealStatusList.contains(dealStatusToFind));
			return dealStatusList.contains(dealStatusToFind);
		
	}
	
	
	public List<Integer> getStatusModelPolicyList(long statusModeCode)
	{
		StatusModePolicyModel  sMP = statusModePolicyRepository.findByStatusModeCode(statusModeCode);
		System.out.println("inside split");
		return  Stream.of(sMP.getDealStatus().split(","))
					.map(String::trim).map(Integer::parseInt).collect(Collectors.toList());

	}
	
	
	
	
	
	
	
	
	
	




	@Override
	public long getSysSeq(StatusModePolicyModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}



	@Override
	public void setStatus(StatusModePolicyModel objModel, int s) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public int getStatus(StatusModePolicyModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}



	@Override
	public int getVersionNo(StatusModePolicyModel objModel) {
		// TODO Auto-generated method stub
		return 0;
	}



	@Override
	public void setVersionNo(StatusModePolicyModel objModel, int v) {
		// TODO Auto-generated method stub
		
	}
	
	
	

}
