package com.corrtec.corrrisk.common.dealappstatus;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DealAppStatusRepository extends PagingAndSortingRepository<DealAppStatusModel,Long> {

	public List<DealAppStatusModel> findAllByStatus(long status);

}
