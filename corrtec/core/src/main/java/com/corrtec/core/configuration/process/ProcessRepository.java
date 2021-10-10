package com.corrtec.core.configuration.process;

import java.util.List;


import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;




@Repository
public interface ProcessRepository extends PagingAndSortingRepository<ProcessModel, Long> {

	
}
