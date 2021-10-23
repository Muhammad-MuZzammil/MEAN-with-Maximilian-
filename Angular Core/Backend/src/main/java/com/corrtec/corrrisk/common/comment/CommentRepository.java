/**
 * 
 */
package com.corrtec.corrrisk.common.comment;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.corrtec.core.security.user.UserModel;



/**
 * This is the interface for Deal comments..
 * @author Abdul Hadi
 *
 */
@Repository
public interface CommentRepository extends PagingAndSortingRepository<CommentModel, Long> {
	/*
	 *  Unable to locate appropriate constructor on class [com.corrtec.corrrisk.common.comment.CommentGridDto]. 
	 *  Expected arguments are: long, java.lang.String, int,
	 *   java.util.Date, long, java.lang.String, java.lang.String,
	 *   long, java.lang.String, java.lang.String, long, java.lang.String,
	 *   long, java.lang.String, long, java.lang.String, long
	 */
	@Query("SELECT NEW com.corrtec.corrrisk.common.comment.CommentGridDto "
			+ "(cmnt.sysSeq, cmnt.commentText, cmnt.commentType, cmnt.commentTimeStamp, cmnt.standardCommSysSeq, "
			+ "scmnt.standardCommentHeading, scmnt.standardCommentDescription, "
			+ "cmnt.commentUserSysSeq, cmntUser.name, cmnt.parentDealType, cmnt.parentDealStatus, "
			+ "cmntPrntStatus.statusDescr, cmnt.parentDealSysSeq, cmntCommentStatusModel.statusDescr, cmnt.childDealType, cmnt.childDealStatus, "
			+ "cmntChildStatus.statusDescr, cmnt.childDealSysSeq ,cmntUser.siteModel.siteCode) "
			+ "FROM CommentModel cmnt LEFT JOIN cmnt.standardCommentModel scmnt JOIN cmnt.commentUserModel cmntUser "
			+ "JOIN cmnt.parentDealStatusModel cmntPrntStatus LEFT JOIN cmnt.childDealStatusModel cmntChildStatus LEFT JOIN cmnt.commentStatusModel cmntCommentStatusModel "
			+ "WHERE cmnt.parentDealSysSeq = :prntId "
			+ "ORDER BY cmnt.commentTimeStamp")
	public Page<CommentGridDto> fetchCommentGridByPrntId(@Param("prntId") Long prntId,Pageable pageable);
	
	@Query("SELECT NEW com.corrtec.corrrisk.common.comment.CommentGridDto "
			+ "(cmnt.sysSeq, cmnt.commentText, cmnt.commentType, cmnt.commentTimeStamp, cmnt.standardCommSysSeq, "
			+ "scmnt.standardCommentHeading, scmnt.standardCommentDescription, "
			+ "cmnt.commentUserSysSeq, cmntUser.name, cmnt.parentDealType, cmnt.parentDealStatus, "
			+ "cmntPrntStatus.statusDescr, cmnt.parentDealSysSeq, cmntCommentStatusModel.statusDescr, cmnt.childDealType, cmnt.childDealStatus, "
			+ "cmntChildStatus.statusDescr, cmnt.childDealSysSeq ,cmntUser.siteModel.siteCode) "
			+ "FROM CommentModel cmnt LEFT JOIN cmnt.standardCommentModel scmnt JOIN cmnt.commentUserModel cmntUser "
			+ "JOIN cmnt.parentDealStatusModel cmntPrntStatus LEFT JOIN cmnt.childDealStatusModel cmntChildStatus LEFT JOIN cmnt.commentStatusModel cmntCommentStatusModel "
			+ "WHERE cmnt.parentDealSysSeq = :prntId "
			+ "ORDER BY cmnt.commentTimeStamp")
	public List<CommentGridDto> fetchCommentGridByPrntId(@Param("prntId") Long prntId);

	/**
	 * This method fetches the comments for child deals (Amendment, Distribution Maturity Schedules)
	 * @param childId System sequene of child deal (A, D or MS)
	 * @param pageable Pagable object containing the params and other information
	 * @return A Dto containing comments data along with parent tables' info as well
	 * @see com.corrtec.corrrisk.common.comment.CommentGridDto
	 */
	@Query("SELECT NEW com.corrtec.corrrisk.common.comment.CommentGridDto "
			+ "(cmnt.sysSeq, cmnt.commentText, cmnt.commentType, cmnt.commentTimeStamp, cmnt.standardCommSysSeq, "
			+ "scmnt.standardCommentHeading, scmnt.standardCommentDescription, "
			+ "cmnt.commentUserSysSeq, cmntUser.name, cmnt.parentDealType, cmnt.parentDealStatus, "
			+ "cmntPrntStatus.statusDescr, cmnt.parentDealSysSeq, cmntCommentStatusModel.statusDescr, cmnt.childDealType, cmnt.childDealStatus, "
			+ "cmntChildStatus.statusDescr, cmnt.childDealSysSeq ,cmntUser.siteModel.siteCode) "
			+ "FROM CommentModel cmnt LEFT JOIN cmnt.standardCommentModel scmnt JOIN cmnt.commentUserModel cmntUser "
			+ "JOIN cmnt.parentDealStatusModel cmntPrntStatus LEFT JOIN cmnt.childDealStatusModel cmntChildStatus JOIN cmnt.commentStatusModel cmntCommentStatusModel "
			+ "WHERE cmnt.childDealSysSeq = :childId "
			+ "ORDER BY cmnt.commentTimeStamp")
	public Page<CommentGridDto> fetchCommentGridByChildId(@Param("childId") Long childId,Pageable pageable);


	@Modifying
	@Query("DELETE FROM CommentModel cm WHERE cm.parentDealSysSeq = :transId")
	public void deleteAllCommentsBySysSeq(@Param("transId") Long transId);
	
}
