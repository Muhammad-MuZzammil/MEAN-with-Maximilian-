package com.corrtec.corrrisk.messaging.common.message;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;
import com.corrtec.core.configuration.workflow.messaging.template.MessageTemplateModel;

@Repository
public interface MessageRepository
		extends BaseRepository<MessageModel, Long>, CustomizedBaseRepository<MessageModel, Long> {

	@Query("SELECT WDA.sysSeq FROM wfDealActionModel WDA "
			+ "WHERE  WDA.dlType = :dealType AND WDA.taskId = :taskId AND WDA.isMsgEnabled = 1 ")
	Long findDealActionForMessageTemplate(@Param("dealType") Long dealType, @Param("taskId") Long taskId);

	@Query("SELECT MTM FROM MessageTemplateModel MTM JOIN MTM.statusModel SM "
			+ "WHERE  MTM.dealTypeSysSeq = :dealType AND MTM.dealActionSysSeq = :dealActionSysSeq AND SM.sysSeq NOT IN (10,120) ")
	List<MessageTemplateModel> findMessagetemplate(@Param("dealType") Long dealType,
			@Param("dealActionSysSeq") Long dealActionSysSeq);

	@Query("SELECT TRM.sysSeq FROM TodoRecipientModel TRM " + "WHERE  TRM.msgTemplateSysSeq = :sysSeq ")
	List<Long> getTodoRecipientsFromDB(@Param("sysSeq") Long sysSeq);

	@Query("SELECT ERM.sysSeq  FROM EmailRecipientModel ERM " + "WHERE  ERM.msgTemplateSysSeq = :sysSeq ")
	List<Long> getEmailRecipientsFromDB(@Param("sysSeq") Long sysSeq);

	@Query("SELECT MTK.sysSeq FROM MessageTokenModel MTK " + "WHERE  MTK.tokenCode = :str ")
	Long getTokenSysSeq(@Param("str") String str);

//	@Query("SELECT U.email FROM EmailRecipientModel ERM "
//			 + "JOIN ERM.userGroupModel UGM JOIN UGM.userGroupCascadeModel UGC JOIN UGC.user U "
//			 + "WHERE ERM.toAddress = 1 AND ERM.msgTemplateSysSeq = :msgTempolateSysSeq AND UGC.groupSysSeq = ERM.grpSysSeq AND U.sysSeq = UGC.userSysSeq ")
	@Query("SELECT U.email FROM EmailRecipientModel ERM "
			+ "JOIN ERM.userGroupModel UGM JOIN UGM.userGroupCascadeModel UGC JOIN UGC.user U "
			+ "WHERE ERM.msgTemplateSysSeq = :msgTemplateSysSeq AND ERM.toAddress = :toAddress AND ERM.ccAddress = :ccAddress AND ERM.bccAddress = :bccAddress ")
	List<String> getEmailsOfGroups(@Param("msgTemplateSysSeq") Long msgTemplateSysSeq,
			@Param("toAddress") Byte toAddress, @Param("ccAddress") Byte ccAddress,
			@Param("bccAddress") Byte bccAddress);

//	AND ERM.msgTemplateSysSeq = :msgTemplateSysSeq
	@Query("SELECT UM.email FROM EmailRecipientModel ERM JOIN ERM.userModel UM "
			+ "WHERE ERM.msgTemplateSysSeq = :msgTemplateSysSeq AND ERM.toAddress = :toAddress AND ERM.ccAddress = :ccAddress AND ERM.bccAddress = :bccAddress ")
	List<String> getEmailsOfTUser(@Param("msgTemplateSysSeq") Long msgTemplateSysSeq,
			@Param("toAddress") Byte toAddress, @Param("ccAddress") Byte ccAddress,
			@Param("bccAddress") Byte bccAddress);

	@Query("SELECT ERM.emailAddress FROM EmailRecipientModel ERM "
			+ "WHERE ERM.msgTemplateSysSeq = :msgTemplateSysSeq AND ERM.toAddress = :toAddress AND ERM.ccAddress = :ccAddress AND ERM.bccAddress = :bccAddress ")
	List<String> getEmailsOfFreeText(@Param("msgTemplateSysSeq") Long msgTemplateSysSeq,
			@Param("toAddress") Byte toAddress, @Param("ccAddress") Byte ccAddress,
			@Param("bccAddress") Byte bccAddress);

//	select all messages of current user.


//	@Query("SELECT NEW com.corrtec.corrrisk.messaging.common.message.MessageGridDto( "
//			+ "MM.sysSeq, MM.sentOn, MM.dealStatus, MM.msgSubject, MM.msgDetail, MM.read, MM.readOn, "
//			+ "MM.readBy, MM.todoRecipientModel.messageTemplateModel.dealTypeSysSeq, menu.id, menu.component, menu.routerPath, menu.actionUrl, menu.fldrCod, menu.fldrKey, menu.stsList) "
//			+ "FROM MessageModel MM "
//			+ "JOIN MM.todoRecipientModel JOIN MM.todoRecipientModel.userGroupModel JOIN MM.todoRecipientModel.userGroupModel.userGroupCascadeModel "
//			+ "JOIN UGC.user U JOIN MM.todoRecipientModel.messageTemplateModel JOIN MenuModel menu ON ((Case when MM.todoRecipientModel.messageTemplateModel.dealTypeSysSeq = 1L Then 2010 when MM.todoRecipientModel.messageTemplateModel.dealTypeSysSeq = 2L Then 2050 when MM.todoRecipientModel.messageTemplateModel.dealTypeSysSeq = 3L Then 2020 when MM.todoRecipientModel.messageTemplateModel.dealTypeSysSeq = 4L Then 2070 when MM.todoRecipientModel.messageTemplateModel.dealTypeSysSeq = 5L Then 3020 when MM.todoRecipientModel.messageTemplateModel.dealTypeSysSeq = 6L Then 3040 ELSE -1 END) = menu.tblId " 
//			+ "AND (CONCAT(',',menu.stsList ,',') LIKE CONCAT('%,',MM.dealStatus ,',%'))) "
//			+ "WHERE U.sysSeq = :userId ")
//	List<MessageGridDto> findTodoMessagesForCurrentUser(@Param("userId") Long userId,Pageable pageable);

	@Query("SELECT NEW com.corrtec.corrrisk.messaging.common.message.MessageGridDto( "
			+ "MM.sysSeq, menu.id, MM.sentOn, MM.dealStatus, MM.msgSubject, MM.msgDetail, MM.read, MM.readOn, "
			+ "MM.readBy, MM.trxSysSeq, MM.trxPbSysSeq, MM.trxDistSeq, MM.trxAmendSysSeq, MM.trxPbAmendSysSeq, MM.trxDistAmendSysSeq, "
			+ "MTM.dealTypeSysSeq, menu.component, menu.routerPath, menu.actionUrl, menu.fldrCod, "
			+ "menu.fldrKey, menu.stsList, U.name) "
			+ "FROM MessageModel MM "
			+ "JOIN MM.todoRecipientModel TRM JOIN TRM.messageTemplateModel MTM JOIN TRM.userGroupModel UGM "
			+ "JOIN UGM.userGroupCascadeModel UGC "
			+ "JOIN UGC.user U JOIN MenuModel menu "
			+ "ON ((Case when MTM.dealTypeSysSeq = 1L Then 2010 "
			+ "when MTM.dealTypeSysSeq = 2L Then 2050 "
			+ "when MTM.dealTypeSysSeq = 3L Then 2020 "
			+ "when MTM.dealTypeSysSeq = 4L Then 2070 "
			+ "when MTM.dealTypeSysSeq = 5L Then 3020 "
			+ "when MTM.dealTypeSysSeq = 6L Then 3040 "
			+ "when MTM.dealTypeSysSeq = 13L Then 2010 "
			+ "ELSE -1 END) = menu.tblId "
			+ "AND (CONCAT(',',menu.stsList ,',') LIKE CONCAT('%,',MM.dealStatus ,',%'))) "
			+ "WHERE U.sysSeq = :userId ")
	List<MessageGridDto> findTodoMessagesForCurrentUser(@Param("userId") Long userId,Pageable pageable);
	

	@Modifying
	@Query(value="DELETE FROM CORRRISKADMIN.DL_ACTION_MSG M "
			+ "WHERE (SYSDATE - M.SENT_ON) >= (SELECT P.PRCSS_DELTODOAFTRXDAYS FROM CRSETUPADMIN.SYSPARAMS P) "
			, nativeQuery=true)
	public void deleteOldTodoMessages();




	
	
	@Query("SELECT MM FROM MessageModel MM WHERE MM.sysSeq IN (:sysSeqList) ")
	List<MessageModel> getDetailBySesSeq(@Param("sysSeqList") List<Long> sysSeqList);
	
	
	boolean existsByMsgTemplateTodoSysSeq(Long todoRecipientId);
	boolean existsByMsgTemplateEmailSysSeq(Long emailRecipientId);
	
	Long deleteByTrxSysSeq(Long dealSysSeq);
	Long deleteByTrxPbSysSeq(Long dealSysSeq);
	Long deleteByTrxDistSeq(Long dealSysSeq);
}


