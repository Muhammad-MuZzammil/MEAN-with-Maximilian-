package com.corrtec.corrrisk.globalsearch;

import java.util.List;
import java.util.Locale;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.AppConstant;
import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.EnmSysStatus;
import com.corrtec.core.common.EnmSysTask;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.common.UpdateRequest;
import com.corrtec.core.setup.currency.CurrencyModel;
import com.corrtec.core.setup.product.ProductLookupDto;
import com.corrtec.core.setup.product.ProductModel;
import com.corrtec.corrrisk.transaction.TransactionDetailDto;
import com.corrtec.corrrisk.transaction.TransactionModel;

/**
 * @author SGD
 *
 */

@RestController
@RequestMapping("/globalSearch")
public class GlobalSearchController extends BaseController<GlobalSearchGridDto> {

	@Autowired
	private MessageSource messageSource;
	@Autowired
	private GlobalSearchService globalSearchService;
	

	

//	@GetMapping(value = "")
//	public ResponseEntity<CorrRiskResponse> getAll() {
//		
//		Iterable<GlobalSearchGridDto> globalSearchGridDto = globalSearchService.getAll();
//		CorrRiskResponse response = new CorrRiskResponse(globalSearchGridDto, HttpStatus.OK);
//		return ResponseEntity.ok(response);
//	}

	@PostMapping(value = "/grid")
	public ResponseEntity<CorrRiskResponse> getGrid(@RequestHeader("locale") Locale locale,
			@RequestBody GlobalSearchDto globalSearchDto) {

		List<GlobalSearchGridDto> gs = globalSearchService.searchByDeal(globalSearchDto);

		CorrRiskResponse response = new CorrRiskResponse(gs, HttpStatus.OK);
		return ResponseEntity.ok(response);

	}

	@Override
	public String getFieldByModelName(String fieldobj) {
		// TODO Auto-generated method stub
		return null;
	}
}
