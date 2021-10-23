/**
 * 
 */
package com.corrtec.corrrisk.common.comment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.corrrisk.violations.common.dealviolation.DealViolationModel;

/**
 * This is the service class for ...
 * @author Abdul Hadi
 *
 */
@Service
public class CommentService {

	private CommentRepository commentRepository;
	@Autowired
	public CommentService(CommentRepository commentRepository) {
		this.commentRepository = commentRepository;
	}
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CommentGridDto> getGrid(Pageable pageable, long id) {
		
		return commentRepository.fetchCommentGridByPrntId(id, pageable);
	}
	
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public Page<CommentGridDto> getGridByChildId(Pageable pageable, long childId) {
		
		return commentRepository.fetchCommentGridByChildId(childId, pageable);
	}
	
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public CommentModel add(CommentModel objModel)
	{
		return commentRepository.save(objModel);
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public CommentModel addCommentFromViolationOverride(CommentModel commentModel)
	{
		return commentRepository.save(commentModel);
	}
	
	

}
