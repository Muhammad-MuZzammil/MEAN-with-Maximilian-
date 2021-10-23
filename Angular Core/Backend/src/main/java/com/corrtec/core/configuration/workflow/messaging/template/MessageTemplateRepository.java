package com.corrtec.core.configuration.workflow.messaging.template;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

@Repository
public interface MessageTemplateRepository
		extends BaseRepository<MessageTemplateModel, Long>, CustomizedBaseRepository<MessageTemplateModel, Long> {

	@Query("SELECT NEW com.corrtec.core.configuration.workflow.messaging.template.TokenLookupDto( "
			+ "MTM.sysSeq, MTM.tokenCode, MTM.tokenDescr, SM.statusDescr) " + "FROM MessageTokenModel MTM JOIN MTM.statusModel SM "
			+ "WHERE  MTM.dealTypeSysSeq = :dealTypeSysSeq ")
	List<TokenLookupDto> findTokensForLookupFromMessageTemplate(@Param("dealTypeSysSeq") Integer dealTypeSysSeq,
			Pageable pageable);

	@Query("SELECT NEW com.corrtec.core.configuration.workflow.messaging.template.DealActionLookupDto( "
			+ "WDA.sysSeq, WDA.dlType, TM.taskId, TM.taskDesc,  DTM.dealTypeName) "
			+ "FROM wfDealActionModel WDA LEFT JOIN WDA.taskModel TM JOIN WDA.dealTypeModel DTM "
			+ "WHERE  WDA.dlType = :dlType AND WDA.isMsgEnabled = 1 ")
	List<DealActionLookupDto> findActionsForLookupFromDealAction(@Param("dlType") Long dlType, Pageable pageable);

	@Query("SELECT NEW com.corrtec.core.configuration.workflow.messaging.template.GroupLookupDto( "
			+ "UGM.sysSeq, UGM.groupCode, UGM.groupName) " + "FROM UserGroupModel UGM ")
	List<GroupLookupDto> findGroupsForLookupFromMessageTemplate(@Param("status") List<Long> status, Pageable pageable);

	@Query("SELECT NEW com.corrtec.core.configuration.workflow.messaging.template.UserLookupDto( "
			+ "UM.sysSeq, UM.username, UM.email, UM.status, SM.statusDescr) " + "FROM UserModel UM "
					+ "JOIN UM.statusModel SM ")
	List<UserLookupDto> findUserForLookupFromMessageTemplate(@Param("status") List<Long> status, Pageable pageable);

//	@Query("SELECT ERM.sysSeq FROM EmailRecipientModel ERM "
//			+ "JOIN ERM.messageTemplateModel MTM " 
//			+ "WHERE MTM.sysSeq = :msgTemplateSysSeq ")
//	Long getEmailRecipientSysSeq(@Param("msgTemplateSysSeq") Long msgTemplateSysSeq);
//	
//	@Query("SELECT TRM.sysSeq FROM TodoRecipientModel TRM "
//			+ "JOIN TRM.messageTemplateModel MTM " 
//			+ "WHERE MTM.sysSeq = :msgTemplateSysSeq ")
//	Long getTodoRecipientSysSeq(@Param("msgTemplateSysSeq") Long msgTemplateSysSeq);
	

}
