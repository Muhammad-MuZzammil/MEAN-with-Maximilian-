package com.corrtec.core.common.menu;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.corrtec.core.base.BaseRepository;
import com.corrtec.corrrisk.common.StatusListDto;




@Repository
public interface MenuRepository extends BaseRepository<MenuModel, Long> {

	@Query("select m from MenuModel m where tblId = "
			+ "(Case when :dealType = 'T' Then 2010 "
			+ "when :dealType = 'TA' Then 2050 "
			+ "when :dealType = 'PB' Then 2020 "
			+ "when :dealType = 'PBA' Then 2070 "
			+ "when :dealType = 'D' Then 3020 "
			+ "when :dealType = 'DA' Then 3040 "
			+ "ELSE -1 END) and (CONCAT(',',m.stsList ,',') LIKE CONCAT('%,',:status ,',%')) ")
	public List<MenuModel> fetchByDealTypeAndStatus(@Param("dealType") String dealType, @Param("status") Long status);
//	public MenuModel fetchByDealTypeAndStatus(@Param("dealType") String dealType, @Param("status") Integer status);

	@Query("SELECT NEW com.corrtec.corrrisk.common.StatusListDto (mnu.stsList) "
			+ "FROM MenuModel mnu WHERE mnu.id = :menuSysSeq")
	public StatusListDto getStatusListByMenuSysSeq(Integer menuSysSeq);
}
