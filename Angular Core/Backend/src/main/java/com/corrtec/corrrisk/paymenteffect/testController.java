package com.corrtec.corrrisk.paymenteffect;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.common.CorrRiskResponse;

@RestController
@RequestMapping("/test")
public class testController {

	PaymentEffectService effectService;
	
	@Autowired
	public testController(PaymentEffectService effectService)
	{
		this.effectService = effectService;
	}
	
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<CorrRiskResponse> getGuars(@PathVariable long id)
	{
		//List<PaymentEffectDto> dtoExposure = effectService.getGuars(id);
//		dtoExposure.addAll(effectService.getColls(id));
//		dtoExposure.addAll(effectService.getDists(id));
//		dtoExposure.addAll(effectService.getTransaction(id));
		//dtoExposure.addAll(effectService.getPartBought(id));
		//CorrRiskResponse response = new CorrRiskResponse(dtoExposure, HttpStatus.OK);

		return ResponseEntity.ok(new CorrRiskResponse());
	}
	
	
}
