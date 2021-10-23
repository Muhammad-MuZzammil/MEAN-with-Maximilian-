/**
 * 
 */
package com.corrtec.core.base;

import java.util.Locale;

import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.common.CorrRiskResponse;
import com.corrtec.core.common.GridRequestObject;
import com.corrtec.core.exception.CorrCustomException;

/**
 * @author CorrTec
 * 
 */

@RestController
public abstract class BaseController<T> extends BaseObject {

	// ToDo: Need to use the appropriate Method URLs as per the REST API
	// specifications
//	public Locale locale = LocaleContextHolder.getLocale();
	

	@SuppressWarnings("unused")
	private BaseService<T> baseService;

	public BaseController() {

	}

	public BaseController(BaseService<T> baseService) {
		this.baseService = baseService;

	}

	protected Pageable getPageable(GridRequestObject gridRequestObject) {
		Pageable pageable;
		if (gridRequestObject.getSort() != null)
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize(),
					Sort.by((gridRequestObject.getSort().isDesc()) ? Direction.DESC : Direction.ASC,
							getFieldByModelName(gridRequestObject.getSort().getSelector().toString())));
		else
			pageable = PageRequest.of(gridRequestObject.getPage(), gridRequestObject.getSize());
		return pageable;
	}

	protected Long getLookupParameter(GridRequestObject gridRequestObject, String paramName)
			throws CorrCustomException, NumberFormatException {
		Long parameterValue;
		if (gridRequestObject.getLookupArgs() != null)
			if (((gridRequestObject.getLookupArgs().get(paramName)) == null)) {
				throw new CorrCustomException("mod.lookup.parameters.missing", null);
			}

		parameterValue = Long.parseLong(gridRequestObject.getLookupArgs().get(paramName).toString());
		return parameterValue;
	}

	public abstract String getFieldByModelName(String fieldobj);

	public CorrRiskResponse getCorrRiskResponseObject(Long sysSeq, HttpStatus httpStatus) {
		CorrRiskResponse response;

		if (sysSeq == null) {
			response = new CorrRiskResponse("API ERROR OBJECT", HttpStatus.NO_CONTENT, "", true);
		} else {
			response = new CorrRiskResponse(sysSeq, httpStatus);
		}
		return response;
	}

}
