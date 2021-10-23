package com.corrtec.core.setup.compliance.dsr;

import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

// DSR = Deal Shielding Restrictions
@Repository
public interface DSRRepository extends BaseRepository<DSRModel, Long>, CustomizedBaseRepository<DSRModel, Long>{

   
    
}
