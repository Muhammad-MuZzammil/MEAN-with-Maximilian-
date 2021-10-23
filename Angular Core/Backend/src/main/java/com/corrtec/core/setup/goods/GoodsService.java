/**
 * 
 */
package com.corrtec.core.setup.goods;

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
import com.corrtec.core.security.user.UserModel;
import com.corrtec.core.setup.customergroup.CustomerGroupModel;
import com.corrtec.core.setup.product.ProductModel;

/**
 * The service class for the {@link com.corrtec.core.setup.goods.GoodsModel
 * GoodsModel} entity. <br>
 * Most of the functionality of this service class has been handled through the
 * {@link com.corrtec.core.base.BaseService BaseService}, <br>
 * whereas some of the specific implementations and abstract methods have been
 * implemented in this class.
 * 
 * @author SGD
 */
@Service
public class GoodsService extends BaseService<GoodsModel> {

	GoodsRepository goodsRepository;
	ILoggerService logger;

	@Autowired
	public GoodsService(GoodsRepository goodsRepository, @Qualifier("setupLogService") ILoggerService logger) {

		super(goodsRepository, logger);
		tableID = EnmSysTable.GOODS; // Setting base class's TableID / ModuleID for audit logging
		this.goodsRepository = goodsRepository;
	}

	@Override
	public long getSysSeq(GoodsModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(GoodsModel objModel) {

		return objModel.getVersionNo(); // This would return the value of versionNo from the model object)
	}

	@Override
	public void setVersionNo(GoodsModel objModel, int version) {

		objModel.setVersionNo(version); // This would set the versionNo of the model object)
	}

	@Override
	public void setStatus(GoodsModel objModel, int status) {

		objModel.setStatus(status); // This would set the Status of the model object)
	}

	@Override
	public int getStatus(GoodsModel objModel) {

		return objModel.getStatus();
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<GoodsModel> getLookup(int status, Pageable pageable) {

		return goodsRepository.findAllByStatus(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<GoodsModel> getLookup(List<Integer> status, Pageable pageable) {

		return goodsRepository.findAllByStatusIn(status, pageable);
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<GoodsModel> getLookupExclude(List<Integer> status, Pageable pageable) {

		return goodsRepository.findAllByStatusNotIn(status, pageable);
	}
}
