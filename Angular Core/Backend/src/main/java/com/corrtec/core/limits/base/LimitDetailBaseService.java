package com.corrtec.core.limits.base;




import java.math.BigDecimal;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;


import java.util.Comparator;
import java.util.List;

import java.util.stream.Collectors;

import javax.persistence.Transient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.corrtec.core.base.BaseService;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityModel;
import com.corrtec.core.configuration.businessPolicy.limitEntity.SysLimitEntityRepository;
import com.corrtec.core.configuration.businessPolicy.limittype.SysLimittypeModel;
import com.corrtec.core.configuration.limitparams.LimitParamsModel;
import com.corrtec.core.configuration.limitparams.LimitParamsService;
import com.corrtec.core.exception.CorrCustomException;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailModel;
import com.corrtec.core.limits.cblimitdetail.CBLimitDetailUVModel;

/**
 * @author SGD
 *
 */

@Component
public abstract class LimitDetailBaseService<T> extends BaseService<T> {

	@Autowired
	LimitDetailBaseRepository<T, Long> limitDetailBaseRepository;
	SysLimitEntityRepository sysLimitEntityRepository; 
	LimitParamsService limitParamsService;  
	
	public LimitDetailBaseService(LimitDetailBaseRepository<T, Long> limitDetailBaseRepository,
									SysLimitEntityRepository sysLimitEntityRepository,
									LimitParamsService limitParamsService) {
		super(limitDetailBaseRepository);
			this.limitDetailBaseRepository = limitDetailBaseRepository;
			this.sysLimitEntityRepository = sysLimitEntityRepository;
			this.limitParamsService = limitParamsService;
		//this.baseUVRepository = baseUVRepository;
	}
	
/**
 * 	This method is responsible for creating the limit hierarchy for given limit type and save it to the database.
 * F.E sent limit record in the single row format LT,PD,TN. This method will split the string in hierarchy and
 * save multiple rows.  
 * @param pvoModel Customer detail or Country Detail Model
 * @return The Country or customer last limit record the TN record.
 */
	
	public T saveLimit(T pvoModel)
	{

		Long parntSysSeq = null;
		
		//Split code by "," and iterate for hierarchy
		String[] lstCode = this.getCode(pvoModel).split(",");
		String[] lstCodeValue = this.getCodeValue(pvoModel).split(","); 
		String[] lstCodeValueDesc = this.getCodeValueDesc(pvoModel).split(",");
		String[] lstCodeValueSysSeq = this.getCodeValueSysSeq(pvoModel).split(",");
		String[] lstHierarchyList = this.getHierarchyList(pvoModel).split(",");
		
		
//		System.out.println("+++++++++++"+this.getCode(pvoModel));
//		System.out.println("+++++++++++"+this.getCodeValue(pvoModel));
//		System.out.println("+++++++++++"+this.getCodeValueDesc(pvoModel));
//		System.out.println("+++++++++++"+this.getCodeValueSysSeq(pvoModel));
//		System.out.println("+++++++++++"+this.getHierarchyList(pvoModel));		

		T copyModel = pvoModel;
		String locCodeValue = null;
		String locCodeValueSysSeq = null;
		String locCodeValueDesc = null;
		String sCodeValue = null;
		String sCodeValueDesc = null;
		String sCodeValueSysSeq = null;
		//String sCodeValueDesc = null;
		String sHierarchyList = null;
		T retModel = null;
		//loop by hierarchy. find if limit hierarchy exits then skip else create complete hierarchy LT,PC,TN 
		for(int i =0 ;i<lstCode.length;i++)
		{
			if (locCodeValue == null) {
				locCodeValue =  lstCodeValue[i];
				locCodeValueSysSeq =  lstCodeValueSysSeq[i];
				locCodeValueDesc = lstCodeValueDesc[i];
				sCodeValue = lstCodeValue[i];
				sCodeValueDesc= lstCodeValueDesc[i];
				sCodeValueSysSeq= lstCodeValueSysSeq[i];
				//sHierarchyList = lstHierarchyList[i];
			}
			else
				if(lstCode[i].equals("TN")) {
					locCodeValue = locCodeValue  +"," + lstCodeValue[i];
					locCodeValueSysSeq =  locCodeValueSysSeq +"," +lstCodeValueSysSeq[i];
					locCodeValueDesc = locCodeValueDesc + "," +lstCodeValueDesc[i];
				}
				else {
					locCodeValue = locCodeValue  + ","+ lstCodeValue[i];
					locCodeValueSysSeq =  locCodeValueSysSeq +"," +lstCodeValueSysSeq[i];
					locCodeValueDesc = locCodeValueDesc + "," +lstCodeValueDesc[i];
					sCodeValue = lstCodeValue[i];
					sCodeValueDesc= lstCodeValueDesc[i];
					sCodeValueSysSeq= lstCodeValueSysSeq[i];
					//sHierarchyList = lstHierarchyList[i];
				}
			//System.out.println("masterlimit sysseq "+  this.getMasterLmtSysSeq(copyModel)  +   " locCodevalue " + locCodeValueSysSeq);
			//System.out.println("crash Before if "  );
			//Note: this work has been added due the case of expiray and tenor limit can have same number of days limit
			List<T> ltRowTemp = limitDetailBaseRepository.findByMasterLmtSysSeqAndCodeValueSysSeq(this.getMasterLmtSysSeq(copyModel),locCodeValueSysSeq);
			//System.out.println("size of received deal + " + ltRowTemp.size() + " code " + locCodeValueSysSeq);
			if ( ltRowTemp != null && (!ltRowTemp.isEmpty()) && ltRowTemp.size() > 1)
			{
				for(int m= 0 ; m < ltRowTemp.size() ; m++ ) 
				{
					if ( (this.getLmtName(ltRowTemp.get(m))).contains("/") )
					{
						if ((ltRowTemp.get(m) != null) && ( ( (this.getLmtName(pvoModel)).contains("/")) || ((this.getLmtName(ltRowTemp.get(m))).contains("/"))) )
						{
							//System.out.println("I m in slash case 1 "  );
							if (( (this.getLmtName(pvoModel)).contains("/")) && ((this.getLmtName(ltRowTemp.get(m))).contains("/")) )
							{
								//System.out.println("I m in slash case both "  );
								if(this.getLmtKey(ltRowTemp.get(m)).equals(this.getLmtKey(pvoModel)))
								{
									//System.out.println("I m in slash case same tenor "  );
									throw new CorrCustomException("generic.RecrdAlreadyExists",null);
								}
							}
						}
						if(ltRowTemp.size() > 1 ) 
						{
							ltRowTemp.remove(m);
						}
					}
				}
			}
			
			T ltRow = (ltRowTemp.isEmpty()) ? null : ltRowTemp.get(0);
			//T ltRow = limitDetailBaseRepository.findByMasterLmtSysSeqAndCodeValueDesc(this.getMasterLmtSysSeq(copyModel),locCodeValueDesc);
//			if(ltRow != null && this.getSysSeq(copyModel) == 0 && lstCode.length > 2)
//			{
//				System.out.println("i m in special case of hierarchy");
//				copyModel =  this.Copy(ltRow);
//			}
//			if (ltRow != null)
//			{
//				System.out.println("ltRow Fetched at =" + getSysSeq(ltRow));
//			}
			///shahid ali need to update here

			if ((ltRow != null) && ( ( (this.getLmtName(pvoModel)).contains("/")) || ((this.getLmtName(ltRow)).contains("/"))) )
			{
				//System.out.println("I m in slash case 1 "  );
				if (( (this.getLmtName(pvoModel)).contains("/")) && ((this.getLmtName(ltRow)).contains("/")) )
				{
					//System.out.println("I m in slash case both "  );
					if(this.getLmtKey(ltRow).equals(this.getLmtKey(pvoModel)))
					{
						//System.out.println("I m in slash case same tenor "  );
						throw new CorrCustomException("generic.RecrdAlreadyExists",null);
					}
				}
			}
			
			else if(ltRow != null && this.getSysSeq(pvoModel)== 0 && ( lstCode[i].equals("TN") ) && !this.getLmtState(ltRow).equals(Integer.parseInt("3")) )  {
				//System.out.println("locCodevalue crached at " + sCodeValueSysSeq);
				if(this.getLmtKey(ltRow).equals(this.getLmtKey(pvoModel))) {
					throw new CorrCustomException("generic.RecrdAlreadyExists",null);
				}
			}
			
			//System.out.println("After if");
			
			if( ltRow == null  ||  ( lstCode[i].equals("TN") ) )
			{
				//System.out.println("i m in create row for " + lstCode[i] +" lstCodeValue "+lstCodeValue[i] + " lstCodeValueDesc"  + lstCodeValueDesc[i] + " lstCodeValueSysSeq " + lstCodeValueSysSeq[i] + " lstHierarchyList " +lstHierarchyList[i] );
				T LTRow = createLTRow(copyModel,lstCode[i],lstCodeValue[i]/*sCodeValue*/,lstCodeValueDesc[i]/*sCodeValueDesc*/,lstCodeValueSysSeq[i],lstHierarchyList[i]);
				if(ltRow != null && this.getSysSeq(pvoModel)== 0 && this.getLmtState(ltRow).equals(Integer.parseInt("3")) )
				{
					this.setLmtState(LTRow, Integer.parseInt("1"));
					this.setSysSeq(LTRow, this.getSysSeq(ltRow));
				}
				
				this.setPrntDETSysSeq(LTRow, parntSysSeq);
				//System.out.println("Before Validate tenor = " +  getCodeValueDesc(ltRow));
				ValidateLimit(LTRow);
				retModel  = limitDetailBaseRepository.save(LTRow) ;
				
				parntSysSeq = this.getSysSeq(retModel);
				copyModel = this.Copy(retModel);
			}			
			else
				{
					if(ltRow != null && this.getSysSeq(pvoModel)== 0 && this.getLmtState(ltRow).equals(Integer.parseInt("3")) )
					{
						this.setLmtState(ltRow, Integer.parseInt("1"));
						ValidateLimit(ltRow);
						retModel  = limitDetailBaseRepository.save(ltRow) ;
					}
					else
						if(lstCode[i].equals("LT"))
						{
							//System.out.println("i m in Lt Row create");
							this.setCode(pvoModel, lstCode[i]);
							this.setCodeValue(pvoModel,lstCodeValue[i]);
							this.setCodeValueDesc(pvoModel,lstCodeValueDesc[i]);
							this.setCodeValueSysSeq(pvoModel,lstCodeValueSysSeq[i]);
							this.setHierarchy(pvoModel, Long.parseLong(lstHierarchyList[i]));
						}
						else
							//Other than LT and TN Rows
							//if( !( this.getCodeValueSysSeq(pvoModel).contains(","+pvsCodeValueSysSeq)) && !pvsCode.equals("TN"))
							//if(!( this.getCode(pvoModel).contains(pvsCode)))
							if( !lstHierarchyList[i].equals("TN"))
							{
								//System.out.println("i m in Middle row create");
								this.setCode(pvoModel,this.getCode(pvoModel)  + ","+lstCode[i]);
								this.setCodeValue(pvoModel,this.getCodeValue(pvoModel)+"," +lstCodeValue[i]);
								this.setCodeValueDesc(pvoModel,this.getCodeValueDesc(pvoModel)+","+lstCodeValueDesc[i]);
								this.setCodeValueSysSeq(pvoModel,this.getCodeValueSysSeq(pvoModel)+ ","+lstCodeValueSysSeq[i]);
								this.setHierarchy(pvoModel, Long.parseLong(lstHierarchyList[i]));
							}
				
					parntSysSeq = this.getSysSeq(ltRow);
			}
		}
	
		return retModel;
	}
	
/**
 * This method prepares the limit record as per given parameters. LimitKey, LimitName, Code, Code value, 
 * code value description is populated.
 * @param pvoModel				Country/customer limit record model to be saved.
 * @param pvsCode				Code of the limit e.g LT or LT,PC,TN
 * @param pvsCodeValue			Code value of the limit LimitType,second hierarchy/tenor Days (PRODLIMITGROSSSB,Product,360)
 * @param pvsCodeValueDesc		Code value description of limit LimitName,Second limit object code/Tenor (Product - Gross Limit , LC,1Y)
 * @param pvsCodeValueSysSeq	system sequences of the above limit hierarchy LimitTypeSysSeq,Second limit objectSysSeq /tenor days
 * @return Country /customer limit detail method. 
*/
	
	private T createLTRow(T pvoModel,String pvsCode,String pvsCodeValue,String pvsCodeValueDesc,String pvsCodeValueSysSeq,String pvsHierarchyList)
	{
		//System.out.println("code of row " +this.getCode(pvoModel) + " pvs code to add" + pvsCode);
		
		//System.out.println("codevalue sysseq of model " +this.getCodeValueSysSeq(pvoModel)+ " code value send " + pvsCode);
		
		if(pvsCode.equals("LT"))
		{
			//System.out.println("i m in Lt Row create");
			this.setCode(pvoModel,pvsCode);
			this.setCodeValue(pvoModel,pvsCodeValue);
			this.setCodeValueDesc(pvoModel,pvsCodeValueDesc);
			this.setCodeValueSysSeq(pvoModel,pvsCodeValueSysSeq);
			this.setHierarchy(pvoModel, Long.parseLong(pvsHierarchyList));
		}
		else
			//Other than LT and TN Rows
			//if( !( this.getCodeValueSysSeq(pvoModel).contains(","+pvsCodeValueSysSeq)) && !pvsCode.equals("TN"))
			//if(!( this.getCode(pvoModel).contains(pvsCode)))
			if( !pvsCode.equals("TN"))
			{
				
				//System.out.println("i m in Middle row create");
				this.setCode(pvoModel,this.getCode(pvoModel)  + ","+pvsCode);
				this.setCodeValue(pvoModel,this.getCodeValue(pvoModel)+"," +pvsCodeValue);
				this.setCodeValueDesc(pvoModel,this.getCodeValueDesc(pvoModel)+","+pvsCodeValueDesc);
				this.setCodeValueSysSeq(pvoModel,this.getCodeValueSysSeq(pvoModel)+ ","+pvsCodeValueSysSeq);
				this.setHierarchy(pvoModel, Long.parseLong(pvsHierarchyList));
			}
			SysLimitEntityModel  sysLimitEntityModel = sysLimitEntityRepository.findByLmtEntityCode(pvsCode);
			this.setLmtEntitySysSeq(pvoModel, sysLimitEntityModel.getSysSeq());
		
		if(pvsCode.equals("TN")) {
			
			//System.out.println("i m tenor row create");
			this.setCode(pvoModel,this.getCode(pvoModel)  + ","+pvsCode);
			this.setCodeValue(pvoModel,this.getCodeValue(pvoModel)+"," +pvsCodeValue);
			this.setCodeValueDesc(pvoModel,this.getCodeValueDesc(pvoModel)+","+pvsCodeValueDesc);
			this.setCodeValueSysSeq(pvoModel,this.getCodeValueSysSeq(pvoModel)+ ","+pvsCodeValueSysSeq);
			this.setHierarchy(pvoModel, Long.parseLong(pvsHierarchyList));
			if(this.getTenorDate(pvoModel) == null)
				this.setLmtName(pvoModel,pvsCodeValueDesc);
			else 
				this.setLmtName(pvoModel,this.getTenorDate(pvoModel));
				
			this.setLmtKey(pvoModel,pvsCodeValue);
			this.setHierarchy(pvoModel, Long.parseLong(pvsHierarchyList));
			}
		else
		{
			this.setLmtName(pvoModel,pvsCodeValue);
			this.setLmtKey(pvoModel,pvsCodeValue);
			this.setHierarchy(pvoModel, Long.parseLong(pvsHierarchyList));
		}
		
		
		return pvoModel;
	}
	
/**
 *	Main method to save the limit detail record in the database. it acts as a caller to different routine
 *  tenor calculation, saving limit to database, then update cumulative amount for the all limit tenors under
 *  this limit type. 
 *  for that limit. 
 * 	@param pvoModel	Limit record received from F.E.
 * 	@return Country /customer limit detail model.
*/
	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
	public T prepareLimitDetailModel(T pvoModel){
		BigDecimal amount =  this.getCummAlloc(pvoModel);
		BigDecimal amountCV =  this.getCummAllocCV(pvoModel);
		pvoModel = calculateTenor(pvoModel);
		pvoModel = FillCummulativeAmt(pvoModel,amount,amountCV);
		T retModel = saveLimit(pvoModel);
		this.updateCumulativeAmt(this.getMasterLmtSysSeq(retModel),this.getCodeValueDesc(retModel));
		return pvoModel;
	}
	/**
	 * Validate Limits record. validate tenors and amount violation in limit detail record.
	 * The greater the amount the smaller tenor should be allowed and vice versa.
	 * @param pvoModel	Country / customer limit detail model.
	 */
	
	private void ValidateLimit(T pvoModel){

		if(!this.getLmtEntitySysSeq(pvoModel).equals(Long.parseLong("100")))
		{
			return;
		}
		
		System.out.println("validate limit for sysseq = " + this.getMasterLmtSysSeq(pvoModel) + " and codevalueSysSeq " + this.getCodeValueSysSeq(pvoModel).substring(0, this.getCodeValueSysSeq(pvoModel).lastIndexOf(',')));
		
		List<T> ltRow =limitDetailBaseRepository.findAllByMasterLmtSysSeqAndCodeValueSysSeqStartsWith(this.getMasterLmtSysSeq(pvoModel), this.getCodeValueSysSeq(pvoModel).substring(0, this.getCodeValueSysSeq(pvoModel).lastIndexOf(',') ) + ",");
		if(ltRow.isEmpty())
		{
			//System.out.println("Limit not found for = findAllByMasterLmtSysSeqAndCodeValueSysSeqStartsWith"  );
			return;
		}

		//get smaller tenor rows
		List<T> tnGreaterRows= ltRow.stream()
				.filter( lt -> this.getLmtEntitySysSeq(lt).equals(Long.parseLong("100")) && !this.getLmtState(lt).equals(Integer.parseInt("3")) && Integer.parseInt(this.getLmtKey(lt)) >=  Integer.parseInt(this.getLmtKey(pvoModel))
								&& this.getSysSeq(pvoModel) != this.getSysSeq(lt))
				.collect(Collectors.toList());
		
		//System.out.println("greater tenors =  " + tnGreaterRows  );
		List<T> tnLesserRows= ltRow.stream()
				.filter( lt -> this.getLmtEntitySysSeq(lt).equals(Long.parseLong("100")) && !this.getLmtState(lt).equals(Integer.parseInt("3")) && Integer.parseInt(this.getLmtKey(lt)) <=  Integer.parseInt(this.getLmtKey(pvoModel))
						&& this.getSysSeq(pvoModel) != this.getSysSeq(lt))
				.collect(Collectors.toList());
		
		System.out.println("Smaller tenors =  " + tnLesserRows  );
		if(tnGreaterRows.isEmpty() && tnLesserRows.isEmpty() )
		{
			//System.out.println("No Smaller or greator tenors found  "  );
			return;
		}
		
		tnGreaterRows.forEach(tn-> {
//			System.out.println("greator trnor checking lessor trnor amt= " + this.getCummAlloc(tn) + " current tenor amt = " + (this.getCummAlloc(pvoModel)) + " subtract answer = " + this.getCummAlloc(tn).subtract(this.getCummAlloc(pvoModel)) +
//					" compare answer = " +  this.getCummAlloc(tn).subtract(this.getCummAlloc(pvoModel)).compareTo(BigDecimal.ZERO) + " <= ");
			
			System.out.println("greater rows check " + this.getSysSeq(tn) +" cumm of tn "+ this.getCummAlloc(tn)  + " my cumm "+ this.getCummAlloc(pvoModel)   );
			if( this.getCummAlloc(tn).subtract(this.getCummAlloc(pvoModel)).compareTo(BigDecimal.ZERO) > 0)  {
				//System.out.println("tenor limit name = " +  this.getLmtName(tn) + " current lmt name = " + this.getLmtName(pvoModel));
				//System.out.println("Compare greater result=" + this.getCummAlloc(tn).subtract(this.getCummAlloc(pvoModel)).compareTo(BigDecimal.ZERO));
				if((!this.getLmtName(tn).equals(this.getLmtName(pvoModel))) && !( this.getLmtName(tn).contains("/") || this.getLmtName(pvoModel).contains("/") ) ) {
					throw new CorrCustomException("limit.CumTenorOrAmountException",null);
				}
				
				if( this.getCummAlloc(tn).subtract(this.getCummAlloc(pvoModel)).compareTo(BigDecimal.ZERO)  > 0 )
				{
					throw new CorrCustomException("limit.CumTenorOrAmountException",null);
					
				}
			}
		} );
		
		tnLesserRows.forEach(tn-> {
//			System.out.println("lessor trnor checking lessor trnor amt= " + this.getCummAlloc(tn) + " current tenor amt = " + (this.getCummAlloc(pvoModel)) + " subtract answer = " + this.getCummAlloc(tn).subtract(this.getCummAlloc(pvoModel)) +
//					" compare answer = " +  this.getCummAlloc(tn).subtract(this.getCummAlloc(pvoModel)).compareTo(BigDecimal.ZERO) + " <= ");			
			//System.out.println("lesser rows check " + this.getSysSeq(tn) +" cumm of tn "+ this.getCummAlloc(tn)  + " my cumm "+ this.getCummAlloc(pvoModel)   );
			if( this.getCummAlloc(tn).subtract(this.getCummAlloc(pvoModel)).compareTo(BigDecimal.ZERO) < 0)  {
				//System.out.println("tenor limit name = " +  this.getLmtName(tn) + " current lmt name = " + this.getLmtName(pvoModel));
				//System.out.println("Compare lesser result=" + this.getCummAlloc(tn).subtract(this.getCummAlloc(pvoModel)).compareTo(BigDecimal.ZERO));
				if(!(this.getLmtName(tn).equals(this.getLmtName(pvoModel))) && !( this.getLmtName(tn).contains("/") || this.getLmtName(pvoModel).contains("/") ) ) {
					throw new CorrCustomException("limit.CumTenorOrAmountException",null);
				}

				if( this.getCummAlloc(tn).subtract(this.getCummAlloc(pvoModel)).compareTo(BigDecimal.ZERO) < 0 && !( this.getLmtName(tn).contains("/") || this.getLmtName(pvoModel).contains("/") ))
				{
					throw new CorrCustomException("limit.CumTenorOrAmountException",null);
					
				}
			}
		} );
		//System.out.println("validate limit sucess");
	}
	
	private T FillCummulativeAmt(T pvoModel,BigDecimal pvbAmount, BigDecimal pvbAmountCV)
	{
		System.out.println("In FillCumulative");
		this.setCummAlloc(pvoModel,pvbAmount);
		this.setCummAllocCV(pvoModel,pvbAmountCV);
		this.setSubmitAmtCV(pvoModel,BigDecimal.ZERO);
		this.setBlkAmtCV(pvoModel,BigDecimal.ZERO);
		this.setMtgAmtCv(pvoModel,BigDecimal.ZERO);
		this.setUtlzAmtCV(pvoModel,BigDecimal.ZERO);
		this.setTotalAlloc(pvoModel,pvbAmount);
		this.setTotalAllocCV(pvoModel,pvbAmountCV);
		this.setNonCummAlloc(pvoModel, BigDecimal.ZERO);
		this.setNonCummAllocCV(pvoModel, BigDecimal.ZERO);
		this.setAvailableReserveAmtCV(pvoModel, BigDecimal.ZERO);
		this.setTempAllocCV(pvoModel, BigDecimal.ZERO);
		this.setLmtState(pvoModel, 0);
		if(this.getBorrowAmtCV(pvoModel) ==  null)
			this.setBorrowAmtCV(pvoModel, BigDecimal.ZERO);
		if(this.getLoanAmtCV(pvoModel) ==  null)
			this.setLoanAmtCV(pvoModel, BigDecimal.ZERO);
		System.out.println("Out FillCumulative");
		return pvoModel;
	}

/**
 * This method recalculate and update the cumulative and non-cumulative amount of limit for the given limit type record.
 * This method fetches the limit detail records from the database and after recalculate save the update record on database.
 * This method would always be called on every insert, update delete in limit detail table of customer and country module.
 * @param pvlMasterLmtSysSeq	Parent limit type sysSeq Customer /Country Limit detail sysSeq
 * @param pvsCodeValueDesc		Code value description for the limit type to fetch limited all records of specific limit.
 */
	
	public void updateCumulativeAmt(Long pvlMasterLmtSysSeq, String pvsCodeValueDesc){
		
		//Get All Limit of specific LimitType
		List<T> allLmt= limitDetailBaseRepository.findAllByMasterLmtSysSeqAndCodeValueDescStartsWithOrderByIsTempDescLmtKeyAsc(pvlMasterLmtSysSeq,pvsCodeValueDesc.substring(0,pvsCodeValueDesc.indexOf(',') ));
		
		//get all tenor rows 
		List<T> tenors = ( allLmt.stream()
						.filter( t -> this.getLmtEntitySysSeq(t) == Long.parseLong("100") && !this.getLmtState(t).equals(Integer.parseInt("3")) && this.getCodeValueDesc(t).contains(pvsCodeValueDesc.substring(0,pvsCodeValueDesc.lastIndexOf(','))))
						.sorted((s1, s2) ->  (Integer.parseInt(this.getLmtKey(s1)))  - (Integer.parseInt(this.getLmtKey(s2))) )
						.collect(Collectors.toList()));
		
		BigDecimal prevCumAmt =  this.getCummAlloc(tenors.get(tenors.size()-1) );
		BigDecimal prevCumAmtCV = this.getCummAllocCV(tenors.get(tenors.size()-1));
		BigDecimal prevNonCumAmt =  this.getCummAlloc(tenors.get(tenors.size()-1) );
		BigDecimal prevNonCumAmtCV = this.getCummAllocCV(tenors.get(tenors.size()-1));
		this.setNonCummAlloc(tenors.get(tenors.size()-1), prevCumAmt);
		this.setNonCummAllocCV(tenors.get(tenors.size()-1), prevCumAmtCV);  
		
		for(int i = tenors.size()-2 ; i >= 0 ; i--)
		{
			this.setNonCummAlloc(tenors.get(i),    this.getCummAlloc(tenors.get(i)).subtract(prevCumAmt) );
			this.setNonCummAllocCV(tenors.get(i), this.getCummAllocCV(tenors.get(i)).subtract(prevCumAmtCV) );
			this.setTotalAllocCV(tenors.get(i), this.getCummAllocCV(tenors.get(i)).add( getTempAllocCV(tenors.get(i))));
			prevCumAmt = this.getCummAlloc(tenors.get(i));
			prevCumAmtCV = this.getCummAllocCV(tenors.get(i));
			prevNonCumAmt = this.getNonCummAlloc(tenors.get(i));
			prevNonCumAmtCV = this.getNonCummAllocCV(tenors.get(i));
		}
		
		//Updating Intermediate Row PC,PD etc
		List<T> intermediate = ( allLmt.stream()
				.filter( t -> this.getLmtEntitySysSeq(t) != Long.parseLong("100") && !this.getCode(t).equals("LT") && !this.getLmtState(t).equals(Integer.parseInt("3")))
				.collect(Collectors.toList()));
		if(intermediate != null && intermediate.size() > 0)
		{
			//System.out.println("SysSeq inter= " + this.getSysSeq(intermediate.get(0)) + " tenor  " + this.getSysSeq(tenors.get(0)));
			//System.out.println("Cumulative inter= " + this.getCummAlloc(intermediate.get(0)) + " tenor  " + this.getCummAlloc(tenors.get(0)));
			
			this.setCummAlloc(intermediate.get(0), this.getCummAlloc(tenors.get(0)));
			this.setCummAllocCV(intermediate.get(0), this.getCummAllocCV(tenors.get(0)));
			
			this.setNonCummAlloc(intermediate.get(0), this.getNonCummAlloc(tenors.get(0)));
			this.setNonCummAllocCV(intermediate.get(0), this.getNonCummAllocCV(tenors.get(0)));  
			this.setTotalAllocCV(intermediate.get(0), this.getCummAllocCV(intermediate.get(0)).add( getTempAllocCV(intermediate.get(0))));
		}
		
		
		//Get Global / LT Limit
		List<T> TempglobalLmt= limitDetailBaseRepository.findAllByMasterLmtSysSeqAndCodeValueDescStartsWithOrderByIsTempDescLmtKeyAsc(pvlMasterLmtSysSeq,pvsCodeValueDesc.substring(0,pvsCodeValueDesc.indexOf(',') ));
			List<T> globalLmts =  (TempglobalLmt.stream()
					.filter( t -> this.getCode(t).equals("LT") && !this.getLmtState(t).equals(Integer.parseInt("3")) )
					.collect(Collectors.toList()));

		if( globalLmts != null &&    globalLmts.size() > 1) {
			List<T> tempLmts =  (globalLmts.stream()
					.filter( t -> this.getLmtEntitySysSeq(t) != Long.parseLong("100") && this.getCode(t) != "LT" && this.getSysSeq(t) !=  this.getSysSeq(tenors.get(0)))
					.collect(Collectors.toList()));
		
			if(tempLmts!= null) {
					BigDecimal nonCumMax =  tempLmts.stream()
								.map( t -> this.getNonCummAlloc(t))
								.max(Comparator.naturalOrder())
								.orElse(BigDecimal.ZERO);
			
					BigDecimal nonCumMaxCV =  tempLmts.stream()
								.map( t -> this.getNonCummAllocCV(t))
								.max(Comparator.naturalOrder())
								.orElse(BigDecimal.ZERO);
					
					if(nonCumMax.compareTo(this.getNonCummAlloc(tenors.get(0))) < 0)
						nonCumMax = this.getNonCummAlloc(tenors.get(0));
					
					if(nonCumMaxCV.compareTo(this.getNonCummAllocCV(tenors.get(0))) < 0)
						nonCumMax = this.getNonCummAllocCV(tenors.get(0));
					
						
					
					this.setNonCummAlloc(globalLmts.get(0), nonCumMax);
					this.setNonCummAllocCV(globalLmts.get(0),nonCumMaxCV);
					this.setTotalAllocCV(globalLmts.get(0), this.getCummAllocCV(globalLmts.get(0)).add( getTempAllocCV(globalLmts.get(0))));
			}
			tempLmts = null;
		}
		else
		{
			this.setCummAlloc(globalLmts.get(0), prevCumAmt);
			this.setCummAllocCV(globalLmts.get(0),prevCumAmtCV);
			this.setNonCummAlloc(globalLmts.get(0), prevNonCumAmt);
			this.setNonCummAllocCV(globalLmts.get(0),prevNonCumAmtCV);
			this.setTotalAllocCV(globalLmts.get(0), prevCumAmtCV.add( getTempAllocCV(tenors.get(0))));
		}
		
		globalLmts.addAll(intermediate);
		globalLmts.addAll(tenors);

		limitDetailBaseRepository.saveAll(globalLmts);
		globalLmts = null;
		allLmt = null;
		TempglobalLmt = null;
		intermediate = null;
	}
	
	
	
	public List<T>  updateUtlizationNewTenor(List<T> pvoModel){
		
		pvoModel.forEach(t->
		{
			if(this.getLmtState(t).equals("1") && this.getLmtEntitySysSeq(t).equals("100") )
			{
				T   largerTenor =getGreatorTenor(this.getCodeValueDesc(t),this.getLmtKey(t),pvoModel);
				
				if(largerTenor != null)
				{
					this.setUtlzAmtCV(t, this.getUtlzAmtCV(largerTenor));
					this.setBlkAmtCV(t, this.getBlkAmtCV(largerTenor));
					this.setSubmitAmtCV(t, this.getSubmitAmtCV(largerTenor));
					this.setMtgAmtCv(t, this.getMtgAmtCv(largerTenor));
				}
			}
		});
		return pvoModel;
	}
	
	
	private T getGreatorTenor(String pvsCodeValueDesc,String pvsLmtKey,List<T> pvoModel)
	{
		
	List<T> largerTenors=pvoModel.stream()
			.filter(t-> this.getCodeValueDesc(t).equals( pvsCodeValueDesc.substring(0, pvsCodeValueDesc.lastIndexOf(','))) 
					&& Integer.parseInt(this.getLmtKey(t))  > Integer.parseInt(pvsLmtKey) &&  this.getLmtEntitySysSeq(t).equals("100"))
					.collect(Collectors.toList());
		

	if (largerTenors!= null && largerTenors.size() > 1)
	{
		largerTenors.sort((t1,t2) -> ( Integer.compare(Integer.parseInt(this.getLmtKey(t1)) ,Integer.parseInt(this.getLmtKey(t2)))));
	}
	
		return largerTenors.get(0);
	
	}
	
	
	public List<T>  getDetailGrid(long pvsMasterLmtSysSeq){
		
		

		//Get All Limits
		List<T> allLimit =  limitDetailBaseRepository.findAllByMasterLmtSysSeq(pvsMasterLmtSysSeq);
		
		//get all tenors
		List <T> tenorLimit = this.getTenorLimit(allLimit);
		List<T> parent = new ArrayList<T>();

		for(T  tenorRow : tenorLimit) {
			T parentLimit = this.getParentLimit(this.getPrntDETSysSeq(tenorRow),allLimit);
			if(parentLimit!= null)
			{
			if(( parent.stream()
                 .filter(filterParent -> this.getSysSeq(filterParent) ==  this.getPrntDETSysSeq(tenorRow) && this.getLmtState(filterParent) != 3)
                 .collect(Collectors.toList())).isEmpty()) {
				parent.add(parentLimit);
				}
			}
		}
		
		parent.addAll(tenorLimit);
//		parent.forEach(t->{
//			//System.out.println("Inside limit calculation formula" + this.getAvailabilityCalcFormula(t));
//			//this.setAvailableAmtCV(t, this.calculateAvailableAmtCV(t,this.getAvailabilityCalcFormula(t).intValue()));
//			
//		});
		tenorLimit = null;
		allLimit = null;
		//System.out.println("formula compeletes limit calculation formula");
		return parent;
	}  
	
	
	public Page<T>  getGridForReservation(long pvsMasterLmtSysSeq,Pageable pageable){
		
		Page<T> allLimit =  limitDetailBaseRepository.findAllByMasterLmtSysSeqAndLmtEntitySysSeqNot(pvsMasterLmtSysSeq,Long.parseLong("100"),pageable);
		return allLimit;
	}  
	
	public List<T> getReservationTenors(Long pvsPrntDETSysSeq)
	{
		return  limitDetailBaseRepository.findAllByPrntDETSysSeqAndLmtEntitySysSeq(pvsPrntDETSysSeq,Long.parseLong("100"));
	}

	private T getParentLimit(Long pvlParntSysSeq,List<T> pvoAllLimit)
	{
		 List<T> data = ( pvoAllLimit.stream()
                     .filter(filterParent -> this.getSysSeq(filterParent) ==  pvlParntSysSeq)
                     .collect(Collectors.toList()));
		 if (data != null)
			 return data.get(0);
		 	else
			 return null;
	}

	//return list of only tenors records
	private List<T> getTenorLimit(List<T> pvsAllLimit)
	{
		
		List<T> tenors= new ArrayList<T>();

		tenors  =  pvsAllLimit.stream()
                     .filter(filterTenor -> this.getLmtEntitySysSeq(filterTenor) == Long.parseLong("100") && this.getLmtState(filterTenor) != 3)
                     .collect(Collectors.toList());
		
		return tenors;
	}
	
	
	public void markAsDeleted(T lmtModel) {
		this.setLmtState(lmtModel,3);
		lmtModel = limitDetailBaseRepository.save(lmtModel);
		updateCumulativeAmt(this.getMasterLmtSysSeq(lmtModel),this.getCodeValueDesc(lmtModel));
	}
	
	
	public void markAsDeleted(List<T> lmtModel) {
		
		lmtModel.forEach(t->{
			this.setLmtState(t,3);
		});
	
		limitDetailBaseRepository.saveAll(lmtModel);
		
	}
	
	
	public void autoCreateUnlimited(long pvlMasterLmtSysSeq,List<SysLimittypeModel> pvoSysLimittypeModel)
	{
		pvoSysLimittypeModel.forEach(t->{
		
		if ( t.getLmttCatSysSeq().equals(Long.parseLong("1010")) )
		{
			CBLimitDetailUVModel cbLimitDetailUVModel;
		}
		
		});
		
	}
	
	//check that other than deleted tenor exists or not
	public boolean checkOtherVerifiedTenorsExists(long pvlSysSeq,List<T> pvoAllLimitData)
	{
		if (pvoAllLimitData.stream()
			.filter(filtertenor -> this.getLmtEntitySysSeq(filtertenor) == 100 &&  this.getLmtState(filtertenor) != 3 &&  this.getSysSeq(filtertenor) != pvlSysSeq )
			.collect(Collectors.toList()).size() > 0)
			return true;
		
		return false;
	}
	
	/**
	 * Abstract properties to access the country / customer model in base class.
	 */
	
	public abstract T getDetailObject();
	
	public abstract Long getMasterLmtSysSeq(T objModel);
		
	public abstract Long getPrntDETSysSeq(T objModel);
	
	public abstract Long getLmtEntitySysSeq(T objModel);
	
	public abstract String getLmtKey(T objModel);
	
	public abstract String getLmtName(T objModel);
		
	public abstract BigDecimal getCummAlloc(T objModel);
	
	public abstract BigDecimal getCummAllocCV(T objModel);
	
	public abstract BigDecimal getLoanAmtCV(T objModel);
		
	public abstract BigDecimal getNonCummAlloc(T objModel);
		
	public abstract BigDecimal getNonCummAllocCV(T objModel);
	
	public abstract BigDecimal getMtgAmtCv(T objModel);
	
	public abstract BigDecimal getBorrowAmtCV(T objModel);
	
	public abstract BigDecimal getUtlzAmtCV(T objModel);
	
	public abstract BigDecimal getBlkAmtCV(T objModel);
	
	public abstract Long getHierarchy(T objModel);
	
	public abstract BigDecimal getSubmitAmtCV(T objModel);
	
	public abstract BigDecimal getTotalAlloc(T objModel);
	
	public abstract BigDecimal getTotalAllocCV(T objModel);
	
	public abstract BigDecimal getTempAllocCV(T objModel);
	
	public abstract Integer getIsAutoCreated(T objModel);
	
	public abstract Integer getIsTemp(T objModel);
	
	public abstract String getCode(T objModel);
	
	public abstract String getCodeValue(T objModel);
	
	public abstract String getCodeValueDesc(T objModel);
	
	public abstract String getCodeValueSysSeq(T objModel);
	
	public abstract Integer getLmtState(T objModel);
	
	public abstract BigDecimal getMdlAmtCV(T objModel);
	
	public abstract Long getLmtKeyFrmTenor(T objModel);
	
	public abstract BigDecimal getAvailableReserveAmtCV(T objModel);
	
	public abstract Long getAvailabilityCalcFormula(T objModel);
	
	public abstract String  getTenorDate(T objModel);
	
	public abstract char getTenorCalender(T objModel);
	
	public abstract int getTenorDigit(T objModel);
	
	public abstract String getHierarchyList(T objModel);
	

	public abstract void setSysSeq(T objModel,Long objValue);
	
	public abstract void setMasterLmtSysSeq(T objModel,Long objValue);
	
	public abstract void setPrntDETSysSeq(T objModel,Long objValue);
	
	public abstract void setLmtEntitySysSeq(T objModel,Long objValue);
	
	public abstract void setLmtKey(T objModel,String objValue);
	
	public abstract void setLmtName(T objModel,String objValue);
		
	public abstract void setCummAlloc(T objModel,BigDecimal objValue);
	
	public abstract void setCummAllocCV(T objModel,BigDecimal objValue);
	
	public abstract void setLoanAmtCV(T objModel,BigDecimal objValue);
		
	public abstract void setNonCummAlloc(T objModel,BigDecimal objValue);
		
	public abstract void setNonCummAllocCV(T objModel,BigDecimal objValue);
	
	public abstract void setMtgAmtCv(T objModel,BigDecimal objValue);
	
	public abstract void setBorrowAmtCV(T objModel,BigDecimal objValue);
	
	public abstract void setUtlzAmtCV(T objModel,BigDecimal objValue);
	
	public abstract void setBlkAmtCV(T objModel,BigDecimal objValue);
	
	public abstract void setHierarchy(T objModel,Long objValue);
	
	public abstract void setSubmitAmtCV(T objModel,BigDecimal objValue);
	
	public abstract void setTotalAlloc(T objModel,BigDecimal objValue);
	
	public abstract void setTotalAllocCV(T objModel,BigDecimal objValue);
	
	public abstract void setTempAllocCV(T objModel,BigDecimal objValue);
	
	public abstract void setIsAutoCreated(T objModel,Integer objValue);
	
	public abstract void setIsTemp(T objModel,Integer objValue);
	
	public abstract void setCode(T objModel,String objValue);
	
	public abstract void setCodeValue(T objModel,String objValue);
	
	public abstract void setCodeValueDesc(T objModel,String objValue);
	
	public abstract void setCodeValueSysSeq(T objModel,String objValue);
	
	public abstract void setLmtState(T objModel,Integer objValue);
	
	public abstract void setMdlAmtCV(T objModel,BigDecimal objValue);
	
	public abstract void setLmtKeyFrmTenor(T objModel,Long objValue);
	
	public abstract void setAvailableAmtCV(T objModel,BigDecimal objValue);
	
	public abstract void setAvailableReserveAmtCV(T objModel,BigDecimal objValue);
	
	public abstract void setTenorDate(T objModel,String objValue);
	
	public abstract void setHierarchyList(T objModel,String objValue);
	
	
	
	
	
	public abstract T clone(T objModel);
	
	public abstract T Copy(T objModel);
	
	
	public BigDecimal calculateAvailableAmtCV(T pvoModel,int pviCaseId)
	{
		switch(pviCaseId)
		{
		case 1:
//			System.out.println(" Allo = " + this.getCodeValueDesc(pvoModel) +"---" + this.getTotalAllocCV(pvoModel));
//			System.out.println("Miti = "  + this.getMtgAmtCv(pvoModel));
//			System.out.println("block =  " + (this.getUtlzAmtCV(pvoModel).add(this.getBlkAmtCV(pvoModel).add(this.getAvailableReserveAmtCV(pvoModel)))));
//			System.out.println("utlz =  " + (this.getUtlzAmtCV(pvoModel)));
//			System.out.println("availablereserve =  " + (this.getAvailableReserveAmtCV(pvoModel)));
//
//			System.out.println("available =" + ((this.getTotalAllocCV(pvoModel).add(this.getMtgAmtCv(pvoModel))).subtract(this.getUtlzAmtCV(pvoModel).add(this.getBlkAmtCV(pvoModel).add(this.getAvailableReserveAmtCV(pvoModel))))));
			
			//OLD Formula //return ((this.getTotalAllocCV(pvoModel).add(this.getMtgAmtCv(pvoModel))).subtract(this.getUtlzAmtCV(pvoModel).add(this.getBlkAmtCV(pvoModel).add(this.getAvailableReserveAmtCV(pvoModel)))));
			return ((this.getTotalAllocCV(pvoModel)).subtract(this.getUtlzAmtCV(pvoModel).add(this.getBlkAmtCV(pvoModel).add(this.getAvailableReserveAmtCV(pvoModel)))));
		default:
			//System.out.println("available default=" + ((this.getTotalAllocCV(pvoModel).add(this.getMtgAmtCv(pvoModel).subtract((this.getUtlzAmtCV(pvoModel).add(this.getBlkAmtCV(pvoModel).add(this.getAvailableReserveAmtCV(pvoModel)))))))));
			//OLD Formula //return ((this.getTotalAllocCV(pvoModel).add(this.getMtgAmtCv(pvoModel))).subtract(this.getUtlzAmtCV(pvoModel).add(this.getBlkAmtCV(pvoModel).add(this.getAvailableReserveAmtCV(pvoModel)))));
			return ((this.getTotalAllocCV(pvoModel)).subtract(this.getUtlzAmtCV(pvoModel).add(this.getBlkAmtCV(pvoModel).add(this.getAvailableReserveAmtCV(pvoModel)))));
		}
	}

	public BigDecimal calculateAvailableAmtCVWithThresholdPercent(T pvoModel,int pviCaseId, BigDecimal thresholdPercent)
	{
		BigDecimal allocAmtCV=this.getTotalAllocCV(pvoModel).multiply(thresholdPercent).divide(BigDecimal.valueOf(100.0));
		
		switch(pviCaseId)
		{
		case 1:
			
			//OLD Formula //return ((allocAmtCV.add(this.getMtgAmtCv(pvoModel).subtract((this.getUtlzAmtCV(pvoModel).add(this.getBlkAmtCV(pvoModel)))))).subtract(this.getAvailableReserveAmtCV(pvoModel)));
			return (allocAmtCV.subtract(this.getUtlzAmtCV(pvoModel).add(this.getBlkAmtCV(pvoModel)).add(this.getAvailableReserveAmtCV(pvoModel))));
		default:	
			return (allocAmtCV.subtract(this.getUtlzAmtCV(pvoModel).add(this.getBlkAmtCV(pvoModel)).add(this.getAvailableReserveAmtCV(pvoModel))));
		}
	}

	
/**
 * Calcualte limit detail tenor from F.E given parameters	
 * @param pvoModel 	country / customer limit detail model
 * @return			country / customer limit detail model
 */
	
	public T calculateTenor(T pvoModel)
	{
		System.out.println("In Calculatetenor");
		List<LimitParamsModel> lmtParameters = (List<LimitParamsModel>) limitParamsService.getAll();
		
		if(this.getTenorDate(pvoModel) == null)
		{
			char c = this.getTenorCalender(pvoModel) ;
			int num = this.getTenorDigit(pvoModel) ;
			if( c  == 'M' || c == 'm')
			{
				this.setLmtName(pvoModel, String.valueOf(num) + c );
				this.setLmtKey(pvoModel, String.valueOf(lmtParameters.get(0).getTnr_month_days() *  num) );
			}
			else if( c  == 'Y' || c == 'y')
				{
					this.setLmtName(pvoModel, String.valueOf(  num) + c );
					this.setLmtKey(pvoModel, String.valueOf(lmtParameters.get(0).getTnr_year_days() *  num) );
				}
			else
			{
				this.setLmtName(pvoModel, String.valueOf( num) + c );
				this.setLmtKey(pvoModel, String.valueOf( num) );
			}
		}
		else
		{
			//to do task to calcualte tenor based on given date 
			
		}
		
		this.setCodeValue(pvoModel, this.getCodeValue(pvoModel)+"," + this.getLmtKey(pvoModel));
		this.setCodeValueDesc(pvoModel, this.getCodeValueDesc(pvoModel)+"," + this.getLmtName(pvoModel));
		this.setCodeValueSysSeq(pvoModel, this.getCodeValueSysSeq(pvoModel)+"," + this.getLmtKey(pvoModel));
		System.out.println("Exit Calculatetenor");
		return pvoModel;
	}
	

	
//	public abstract V mapUnverifiedModelToVerifiedModel(U unverifiedModel);
//
//	public abstract U mapVerifiedModelToUnverifiedModel(V verifiedModel);
//	
//	public abstract List<V> mapUnverifiedModelToVerifiedModels(List<U> unverifiedModel);
//
//	public abstract List<U> mapVerifiedModelToUnverifiedModels(List<V> verifiedModel);
//	
//	
//	
//	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	public Long revertChanges(long sysSeq, int versionNo) {
//
//		List<V> verifiedModel =  limitDetailBaseRepository.findAllBySysSeqUV(sysSeq);
//		if (verifiedModel != null) {
//			List<U> unverifiedModel= (mapVerifiedModelToUnverifiedModels(verifiedModel));
//			limitDetailBaseURepository.saveAll(unverifiedModel);
//		} else {
//			throw new CorrCustomException("generic.ResrNotFound", null);
//		}
//		return (long) 1;
//	} 
	
	
	
//	@Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
//	public Long verifyWithRevertChangesConsideration(long sysSeq, int versionNo) {
//
//		List<U> unverifiedModel = limitDetailBaseURepository.findAllBySysSeqUV(sysSeq);
//		if (unverifiedModel != null) {
//
//			List<V> verifiedModel= (mapUnverifiedModelToVerifiedModels(unverifiedModel));
//			limitDetailBaseRepository.saveAll(verifiedModel);		} 
//		else {
//
//			throw new CorrCustomException("generic.ResrNotFound", null);
//		}
//		
//		return (long) 1;
//	}

	
	
	
	
	
	/*Abstract properties Definition */
	
	
//	public abstract long getSysSeq(U objModel);
//	
//	
//	public abstract long getSysSeqUV(U objModel);
//	
//	
//	public Long getSysSeqOfVerifiedModel(V objModel);
//	
//	public abstract void setSysSeqUV(Long sysSeqUV);
//	
//	
//	public abstract long getPrntDETSysSeq(U objModel);
//	
//	public abstract void setPrntDETSysSeq(Long prntDETSysSeq);
//	
//	
	
	
}
