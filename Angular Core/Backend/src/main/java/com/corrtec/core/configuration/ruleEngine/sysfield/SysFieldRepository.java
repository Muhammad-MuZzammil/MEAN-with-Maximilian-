package com.corrtec.core.configuration.ruleEngine.sysfield;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.limits.cblimitreservation.CBLimitReservationGridDto;


@Repository
public interface SysFieldRepository extends BaseRepository<SysFieldModel,Long>,CustomizedBaseRepository<SysFieldModel, Long>{

	@Query("SELECT NEW com.corrtec.core.configuration.ruleEngine.sysfield.SysFieldLookupDto "
			+ "(SF.sysSeq, SF.tableID, SF.tableName, SF.fieldName, SF.fieldCaption, "  
			+ " SF.fieldDataType, SF.isEnabled, SF.isAudit, SF.relColSysSeq, SF.relObjSysSeq, "  
			+ " SF.isRotine, SF.pakgName, SF.isLookup, SF.isPK, SF.isRoleField, " 
			+ " SF.isDealShieldingField, SF.isDescription, SF.displayOrder, SF.schemaName, FP.parent) " 
			+ " FROM SysFieldModel AS SF JOIN SF.fieldPriorityModel FP " 
			+ " WHERE FP.ruleModeAFSysSeq=:ruleModeAFSysSeq  ")
	List<SysFieldModel> getLookup(long ruleModeAFSysSeq);

}
