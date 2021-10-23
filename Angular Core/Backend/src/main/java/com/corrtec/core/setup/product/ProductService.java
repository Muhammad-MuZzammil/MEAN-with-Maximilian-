package com.corrtec.core.setup.product;

import java.util.List;

import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.ProcessSchedulerConfiguration;
import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.auditlog.ILoggerService;
import com.corrtec.core.configuration.scheduling.manualprocess.ManualProcessService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.country.CountryModel;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.springbatch.ConstSysProcess;

/**
 * The service class for the {@link com.corrtec.core.setup.product.ProductModel
 * ProductModel} entity. <br>
 * Most of the functionality of this service class has been handled through the
 * {@link com.corrtec.core.base.BaseService BaseService}, <br>
 * whereas some of the specific implementations and abstract methods have been
 * implemented in this class.
 * 
 * @author Afreen Ekraam
 */
@Service
public class ProductService extends BaseService<ProductModel> {

	ProductRepository productRepository;
	ILoggerService logger;
	private ManualProcessService manualProcessService;

	@Autowired
	public ProductService(ProductRepository productRepository, ManualProcessService manualProcessService,
			@Qualifier("setupLogService") ILoggerService logger) {
		super(productRepository, logger);
		tableID = EnmSysTable.PRODUCT;
		this.productRepository = productRepository;
		this.manualProcessService = manualProcessService;
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	@Override
	public ProductModel update(long id, ProductModel objModel) {

		ProductModel model = getDetail(id);
		if (objModel == null) {
			throw new CorrCustomException("generic.ResrNotFound", null);
		}

		model = super.update(id, objModel);

		return model;
	}

	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public ProductModel verify(long prodSysSeq, int versionNo) {

		ProductModel model = (ProductModel) super.updateStatus(prodSysSeq, versionNo, EnmSysTask.VERIFY,
				EnmSysStatus.Verified);

		if (model.getOldLgdSysSeq()!=model.getLgdSysSeq()) {
			JobParametersBuilder parameters = new JobParametersBuilder();
			parameters.addLong("prodSysSeq", model.getSysSeq());
			parameters.addLong("lgdSysSeq", model.getLgdSysSeq());
			manualProcessService.executeProcessOnAction((long) ConstSysProcess.ConstLgdUpdateJob, parameters);
		}

		return model;
	}

	@Override
	public long getSysSeq(ProductModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(ProductModel objModel) {

		return objModel.getVersionNo(); // This would return the value of versionNo from the model object)
	}

	@Override
	public void setVersionNo(ProductModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(ProductModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(ProductModel objModel) {

		return objModel.getStatus();
	};

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ProductModel> getLookup(int status, Pageable pageable) {

		return productRepository.findAllByStatus(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ProductModel> getLookup(List<Integer> status, Pageable pageable) {

		return productRepository.findAllByStatusIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<ProductModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return productRepository.findAllByStatusNotIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Long getProductTypeSysSeq(Long prodSysSeq) {
		return productRepository.getProductTypeSysSeq(prodSysSeq);
	}
}
