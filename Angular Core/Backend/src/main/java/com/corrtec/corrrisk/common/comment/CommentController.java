/**
 * 
 */
package com.corrtec.corrrisk.common.comment;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.corrrisk.common.OpGridRequestObject;
import com.corrtec.corrrisk.transaction.TransactionGridDto;

/**
 * This class...
 * @author Abdul Hadi
 *
 */
@RestController
@RequestMapping("/comment")
public class CommentController {
	
	private CommentService commentService;
	private String commentType;
	@Autowired
	public CommentController(CommentService commentService) {
		
		this.commentService = commentService;
	}
	
	@PostMapping(value="/")
	public ResponseEntity<CorrRiskResponse> add(@RequestBody @Valid CommentModel modelobj)
	{
		System.out.println("COMMENT TEXT HERE " + modelobj.getCommentText());
		CommentModel model = commentService.add(modelobj);
		
		CorrRiskResponse response;
		if (model == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			response = new CorrRiskResponse(model.getSysSeq(), HttpStatus.CREATED);
		}

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/{id}/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestBody OpGridRequestObject gridRequestObject,@PathVariable long id) {

		Pageable pageable;
		if (gridRequestObject.getSort() != null)

			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());

		// TODO : do we have to apply paging ? 
		pageable = Pageable.unpaged();
	
		commentType = gridRequestObject.getLookupArgs().get("commentsType").toString();
		Page<CommentGridDto> commentGrid;
		
		// Toggle service if comment Type is 'P' it invoke Transaction service 
		// otherwise invoke Child Service
		
		if (commentType.equals("P")) { 
			System.out.println("Parent");
		 commentGrid = commentService.getGrid(pageable,id);
		}
		else {
		 commentGrid = commentService.getGridByChildId(pageable,id);
		 System.out.println("child");
		}
		
		CorrRiskResponse response = new CorrRiskResponse(commentGrid, HttpStatus.OK);

		return ResponseEntity.ok(response);
	}
	
	

}
