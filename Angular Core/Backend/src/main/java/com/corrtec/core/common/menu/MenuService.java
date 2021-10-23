package com.corrtec.core.common.menu;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.common.EnmSysTable;
import com.corrtec.core.setup.applicant.ApplicantModel;
import com.corrtec.corrrisk.common.StatusListDto;

@Service
public class MenuService extends BaseService<MenuModel>{
	
	MenuRepository menuRepository;
	private MessageSource messageSource;
	@Autowired
	public MenuService(MenuRepository menuRepository,MessageSource messageSource) {
		super(menuRepository);
		tableID = EnmSysTable.SYS_MENU;
		this.menuRepository = menuRepository;
		 this.messageSource = messageSource;
	}
	
//	@Cacheable(value="menuCache",key="#loc")
	public List<MenuModel> getMenu(Locale loc)
	{
		List<MenuModel> fMenu = iterableToCollection((getAll()));
		
//		for (int i=0; i <fMenu.size();i++)
//		{
//			fMenu.get(i).setText( messageSource.getMessage("gen.menu."+fMenu.get(i).getText(), null, loc));
//    	}
		
		
		 fMenu = prepareMenu( iterableToCollection((getAll())),0);
		return fMenu;
	}
	
	public List<MenuModel>  prepareMenu(List<MenuModel> menu,Integer min)
	 {
		
		List<MenuModel> Parent= new ArrayList<MenuModel>();

		Parent  =  menu.stream()
                     .filter(filtermenu -> filtermenu.getLevel() == min)
                     .collect(Collectors.toList());
		
		int max = menu.stream().mapToInt(MenuModel::getLevel).max().getAsInt();
		
		if( min == max)
			return null;

		prepareMenu( menu.stream()
                 .filter(filtermenu -> filtermenu.getLevel() != min)
                 .sorted(Comparator.comparing(MenuModel::getPosition))
                 .collect(Collectors.toList()),min+1);
		
		for(MenuModel menuItem : Parent) {
		   
			menuItem.setItems(menu.stream()
                     .filter(filtermenu -> filtermenu.getPrntsysseq() == menuItem.getId())
                     .collect(Collectors.toList()));
		}
		
		
		return Parent;
		
	 }
 
	
	 public <T> List<T> iterableToCollection(Iterable<T> iterable) {
		 List<T> list = new ArrayList<>();
		 iterable.forEach(list::add);
		  return list;
		}

	 @Override
		public long getSysSeq(MenuModel objModel) {

			return objModel.getId(); //This would return the Primary Key (usually named as sysSeq from the model object)
		}

		@Override
		public int getVersionNo(MenuModel objModel) {return -1;}
		@Override
		public void setVersionNo(MenuModel objModel, int version) {}
		@Override
		public void setStatus(MenuModel objModel, int status) {}

		
		@Override
		public  int getStatus(MenuModel objModel)	{
			return -1;
		}

		public StatusListDto getStatusListByMenuSysSeq(Integer menuSysSeq) {
			
			return menuRepository.getStatusListByMenuSysSeq(menuSysSeq);
		};
		
	
	



}
