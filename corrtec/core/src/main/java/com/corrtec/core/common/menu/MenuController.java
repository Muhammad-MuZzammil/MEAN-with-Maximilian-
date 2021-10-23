package com.corrtec.core.common.menu;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corrtec.core.base.BaseController;
import com.corrtec.core.common.CorrRiskResponse;

@RestController
@RequestMapping("/main")
public class MenuController extends BaseController<MenuModel>{
	
	
	private MenuService menuService;
	
	@Autowired
	public MenuController(MenuService menuService) {
		super(menuService);
		this.menuService = menuService;
	}
	
	
	
	
	@GetMapping("/menu")
    public ResponseEntity<CorrRiskResponse> getMenu(Locale loc){
    	
		
		System.out.println("getMenu Calling.");
		Iterable<MenuModel> menu = menuService.getMenu(loc);
    	CorrRiskResponse response = new CorrRiskResponse();
		response.put("corrdata", menu);
		System.out.println("getMenu Called.");
		return ResponseEntity.ok(response);
    }
    
    
	public  String getFieldByModelName(String fieldobj) {
		String FieldCheck = fieldobj;
			
			if(FieldCheck.equals("statusDescr"))			
			return "statusModel.statusDescr";
			else 
			return FieldCheck;
		}
    
    

}
