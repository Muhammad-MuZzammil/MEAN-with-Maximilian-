/**
 * 
 */
package com.corrtec.core.security.site;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.lgd.LGDModel;

/**
 * The service class for the {@link com.corrtec.core.security.site.SiteModel SiteModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Natesh Kumar
 */
@Service
public class SiteService extends BaseService<SiteModel>{
	
	SiteRepository siteRepository;
	ILoggerService logger;
	
	@Autowired
	public SiteService(SiteRepository siteRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(siteRepository, logger);
		this.siteRepository = siteRepository;
		tableID = EnmSysTable.SITE; 
	}

	@Override
	public long getSysSeq(SiteModel objModel) {

		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(SiteModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(SiteModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(SiteModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	
	@Override
	public  int getStatus(SiteModel objModel)	{
		
		return objModel.getStatus() ;
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<SiteModel> getLookup(int status, Pageable pageable) {

		return siteRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<SiteModel> getLookup(List<Integer> status, Pageable pageable) {

		return siteRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<SiteModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return siteRepository.findAllByStatusNotIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<SiteLookupFromLimitShareDto> getLookupFromLimitShare(Long cuSysSeq, Long leSysSeq, List<Long> status, Pageable pageable) {

		return siteRepository.findSitesForLookupFromLimitShare(status, cuSysSeq, leSysSeq, pageable);
	}

	
}
