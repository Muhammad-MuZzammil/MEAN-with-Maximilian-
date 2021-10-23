/**
 * 
 */
package com.corrtec.core.setup.producttype;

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


/**
 * The service class for the {@link com.corrtec.core.setup.producttype.ProductTypeModel ProductTypeModel} entity. <br>
 * Most of the functionality of this service class has been handled through the {@link com.corrtec.core.base.BaseService BaseService},
 * <br> whereas some of the specific implementations and abstract methods have been implemented in this class. 
 * @author Natesh Kumar
 */
@Service
public class ProductTypeService extends BaseService<ProductTypeModel>{
	
	ProductTypeRepository productTypeRepository;
	ILoggerService logger;
	
	@Autowired
	public ProductTypeService(ProductTypeRepository productTypeRepository, @Qualifier("setupLogService") ILoggerService logger) {
		
		super(productTypeRepository, logger);
		tableID = EnmSysTable.PRODUCT_TYPE; //Setting base class's TableID / ModuleID for audit logging
		this.productTypeRepository = productTypeRepository;
	}

	@Override
	public long getSysSeq(ProductTypeModel objModel) {
		
		return objModel.getSysSeq(); //This would return the Primary Key (usually named as sysSeq from the model object)
	}
	
	@Override
	public int getVersionNo(ProductTypeModel objModel) {
		
		return objModel.getVersionNo(); //This would return the value of versionNo from the model object)
	}
	
	@Override
	public void setVersionNo(ProductTypeModel objModel, int version) {
		
		 objModel.setVersionNo(version); //This would set the versionNo of the model object)
	}
	
	@Override
	public void setStatus(ProductTypeModel objModel, int status) {
		
		 objModel.setStatus(status); //This would set the Status of the model object)
	}
	@Override
	public  int getStatus(ProductTypeModel objModel)	{
		
		return objModel.getStatus() ;
	}
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ProductTypeModel> getLookup(int status, Pageable pageable) {

		return productTypeRepository.findAllByStatus(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ProductTypeModel> getLookup(List<Integer> status, Pageable pageable) {

		return productTypeRepository.findAllByStatusIn(status, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ProductTypeModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return productTypeRepository.findAllByStatusNotIn(status, pageable);
	}
	
}
