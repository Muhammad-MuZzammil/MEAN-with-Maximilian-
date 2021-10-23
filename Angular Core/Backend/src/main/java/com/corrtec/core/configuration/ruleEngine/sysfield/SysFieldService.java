package com.corrtec.core.configuration.ruleEngine.sysfield;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.common.auditlog.ILoggerService;

/**
 * @author m. ali
 *
 */

@Service
public class SysFieldService extends BaseService<SysFieldModel> {

	SysFieldRepository sysFieldRepository;
	ILoggerService logger;

	@Autowired
	public SysFieldService(SysFieldRepository sysFieldRepository, @Qualifier("setupLogService") ILoggerService logger) {

		super(sysFieldRepository, logger);
		tableID = EnmSysTable.NONE;
		this.sysFieldRepository = sysFieldRepository;
	}

	@Override
	public long getSysSeq(SysFieldModel objModel) {

		return objModel.getSysSeq(); // This would return the Primary Key (usually named as sysSeq from the model
										// object)
	}

	@Override
	public int getVersionNo(SysFieldModel objModel) {

		return 0;
	}

	@Override
	public void setVersionNo(SysFieldModel objModel, int version) {
	}

	@Override
	public void setStatus(SysFieldModel objModel, int status) {
	}

	@Override
	public int getStatus(SysFieldModel objModel) {

		return 0;
	}

	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public List<SysFieldModel> getLookup(long ruleModeAFSysSeq) {

		return sysFieldRepository.getLookup(ruleModeAFSysSeq);
	}

}
