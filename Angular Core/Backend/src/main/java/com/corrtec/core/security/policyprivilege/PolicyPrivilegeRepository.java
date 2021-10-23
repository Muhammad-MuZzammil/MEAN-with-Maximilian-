package com.corrtec.core.security.policyprivilege;



import org.springframework.stereotype.Repository;

import com.corrtec.core.base.BaseRepository;
import com.corrtec.core.base.CustomizedBaseRepository;

/**
 * @author TAB
 *
 */

@Repository
public interface PolicyPrivilegeRepository extends BaseRepository<PolicyPrivilegeModel, Long>, CustomizedBaseRepository<PolicyPrivilegeModel, Long>  {


}

