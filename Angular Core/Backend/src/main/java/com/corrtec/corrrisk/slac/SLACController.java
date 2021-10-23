package com.corrtec.corrrisk.slac;
/*hello*/
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;


import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.corrrisk.transaction.DealAllCommentRestrictionDto;
import com.corrtec.corrrisk.transaction.TransLACDto;
@RestController
@RequestMapping("/slac")
public class SLACController {
	
	@Autowired
	private SLACService sLACService;
	
	@Autowired
	public SLACController(SLACService sLACService
			) {
		
		this.sLACService = sLACService;
		
	}
	
	  ////////////////////////////////////////////////////////////////////
		/////////////////////START SLAC WORK////////////////////////////////
		////////////////////////////////////////////////////////////////////

		@PostMapping(value = "") 
		public ResponseEntity<CorrRiskResponse> getSLAC(@RequestHeader("locale") Locale locale,@RequestBody OpSLACParamObject slacParamObject) {
			System.out.println(" i m in slac 1");
			
			List<TransLACDto> lacDtos = sLACService.getSLAC(slacParamObject);
			if (lacDtos == null )
				System.out.println("lacDtos is null");
			else
				//System.out.println(lacDtos);
			System.out.println(lacDtos.size());
			System.out.println("Before response");
			CorrRiskResponse response = new CorrRiskResponse(lacDtos, HttpStatus.OK);

			return ResponseEntity.ok(response);

		}
		

		@PostMapping(value = "/committedRestirction") 
		public ResponseEntity<CorrRiskResponse> getSLACDealLimitCommentRestriction(@RequestHeader("locale") Locale locale,@RequestBody OpSLACParamObject slacParamObject) {
			System.out.println(" i m in slac committed limit");
			
			List<DealAllCommentRestrictionDto> slacDtos = sLACService.getSLACDealLimitCommentRestriction(slacParamObject);
			if (slacDtos == null )
				System.out.println("lacDtos committed limit is null");
			else
				//System.out.println(lacDtos);
			System.out.println(slacDtos.size());
			System.out.println("Before response");
			CorrRiskResponse response = new CorrRiskResponse(slacDtos, HttpStatus.OK);

			return ResponseEntity.ok(response);

		}

		
		//////////////////////END SLAC WORK/////////////////////////////////

}
