package com.corrtec.core.common;
import com.corrtec.corrrisk.common.constants.ConstSysStatus;;
/**
 * Enumeration for the various status / states of a record in the system. 
 * The values in this enumeration have been derived from the meta table <b> CRSETUPADMIN.SYSSTS </b>
 * @author Syed Ghulam Dastagir
 */

public enum EnmSysStatus {
			 None (ConstSysStatus.None),	
	         Entered (ConstSysStatus.Entered),
	         Modified (ConstSysStatus.Modified),
	         Verified (ConstSysStatus.Verified),
	         Rejected (ConstSysStatus.Rejected),
	         Force_Closed (ConstSysStatus.Force_Closed),
	         Closed (ConstSysStatus.Closed),
	         Approval_Required (ConstSysStatus.Approval_Required),
	         Approval_Received (ConstSysStatus.Approval_Received),
	         Deactivated (ConstSysStatus.Deactivated),
	         Activated (ConstSysStatus.Activated),
	         Locked (ConstSysStatus.Locked),
	         UnLocked (ConstSysStatus.UnLocked),
	         Force_Locked (ConstSysStatus.Force_Locked),  
	         Double_Locked (ConstSysStatus.Double_Locked),
	         Declined (ConstSysStatus.Declined),
	         Message_Assigned (ConstSysStatus.Message_Assigned),
	         InProcessAU (ConstSysStatus.InProcessAU),
	         Authorization_Required (ConstSysStatus.Authorization_Required),
	         Incomplete (ConstSysStatus.Incomplete),
	         Ready (ConstSysStatus.Ready),
	         Force_Matched (ConstSysStatus.Force_Matched),
	         Authorized (ConstSysStatus.Authorized),
	         Posted (ConstSysStatus.Posted),
	         Sent (ConstSysStatus.Sent),
	         Authorization_Required_And_Send (ConstSysStatus.Authorization_Required_And_Send),
	         Authorization_Required_cancelled (ConstSysStatus.Authorization_Required_cancelled),
	         Authorization_Required_unbound (ConstSysStatus.Authorization_Required_unbound),
	         Unread (ConstSysStatus.Unread),
	         Read (ConstSysStatus.Read),
	         Matched (ConstSysStatus.Matched),
	         Rolled_Back (ConstSysStatus.Rolled_Back),
	         Imported (ConstSysStatus.Imported),
	         Discarded (ConstSysStatus.Discarded),
	         Replied (ConstSysStatus.Replied),
	         Resent (ConstSysStatus.Resent),
	         Dont_Send (ConstSysStatus.Dont_Send),
	         Rebounded (ConstSysStatus.Rebounded),
	         Pulled_Back (ConstSysStatus.Pulled_Back),
	         Assignment_Verified (ConstSysStatus.Assignment_Verified), 
	         Confirmation_Required (ConstSysStatus.Confirmation_Required),
	         Exception_Raised (ConstSysStatus.Exception_Raised),
	         Exception_Rejected (ConstSysStatus.Exception_Rejected),
	         Exception_Resolved (ConstSysStatus.Exception_Resolved),
	         Confirmation_Received (ConstSysStatus.Confirmation_Received),
	         Partially_Matched (ConstSysStatus.Partially_Matched),
	         Exception_Discarded (ConstSysStatus.Exception_Discarded),
	         Posting_Process (ConstSysStatus.Posting_Process),
	         History (ConstSysStatus.History),
	         Override (ConstSysStatus.Override),
	         Amendment_Process (ConstSysStatus.Amendment_Process),
	         Cancled (ConstSysStatus.Cancled),
	         Active (ConstSysStatus.Active),
	         Approved (ConstSysStatus.Approved),
	         Submitted (ConstSysStatus.Submitted),
	         Unbound (ConstSysStatus.Unbound),
	         Booked (ConstSysStatus.Booked),
	         Cancelled (ConstSysStatus.Cancelled),
	         Paid (ConstSysStatus.Paid),
	         Reserve_Limit (ConstSysStatus.Reserve_Limit),
	         First_Submitted (ConstSysStatus.First_Submitted),
	         First_Approve (ConstSysStatus.First_Approve),
	         First_Decline (ConstSysStatus.First_Decline),
	         //Reserved (ConstSysStatus.Reserved),
	         Distribution_Required (ConstSysStatus.Distribution_Required),
 	         Distribution_Recommended (ConstSysStatus.Distribution_Recommended),
	         Settled (ConstSysStatus.Settled),
	         Resubmitted (ConstSysStatus.Resubmitted),
	         Auto_Approval (ConstSysStatus.Auto_Approval),
	         Amendment_Permitted (ConstSysStatus.Amendment_Permitted),
	         First_Amendment_Permitted (ConstSysStatus.First_Amendment_Permitted),
	         First_Amendment_Decline (ConstSysStatus.First_Amendment_Decline),
	         Amendment_Decline (ConstSysStatus.Amendment_Decline),
	         Excess_Approval_Required (ConstSysStatus.Excess_Approval_Required),
	         Excess_First_Approved (ConstSysStatus.Excess_First_Approved),
	         Excess_Approved (ConstSysStatus.Excess_Approved),
	         Excess_First_Decline (ConstSysStatus.Excess_First_Decline),
	         Excess_Decline (ConstSysStatus.Excess_Decline),
	         Customer_ReClassify (ConstSysStatus.Customer_ReClassify),
	         Awaiting_Permission (ConstSysStatus.Awaiting_Permission),
	         Apply_Payment_Effects (ConstSysStatus.Apply_Payment_Effects),
	         Pending_Mature (ConstSysStatus.Pending_Mature),
	         Rebounded_Reserved (ConstSysStatus.Rebounded_Reserved),
	         Payment_Approval (ConstSysStatus.Payment_Approval),
	         First_Cancel (ConstSysStatus.First_Cancel),
	         Adjustment_Merging (ConstSysStatus.Adjustment_Merging),
	         UnInvoiced (ConstSysStatus.UnInvoiced),
	         Invoiced (ConstSysStatus.Invoiced),
	         UnReserve_Limit (ConstSysStatus.UnReserve_Limit),
	         Active_Deals (ConstSysStatus.Active_Deals),
	         Associate_Cap (ConstSysStatus.Associate_Cap),
	         Merge (ConstSysStatus.Merge),
	         Scheduled (ConstSysStatus.Scheduled),
	         InProcessDU (ConstSysStatus.ProcessDU),
	         Mature_DELETED (ConstSysStatus.Mature_DELETED),
			
			DEAL_PERMITTED (ConstSysStatus.Deal_Permitted),
			DEAL_DECLINED (ConstSysStatus.Deal_Declined),
			
			/*Special statuses for WorkFlow*/
			UnBlockWF(ConstSysStatus.UnBlockWF) ,
			BlockWF(ConstSysStatus.BlockWF);
			
			/*Special statuses for WorkFlow*/

	private final long StatusID;
	
	private EnmSysStatus(long statusid)
	{
		this.StatusID= statusid;
	}
	public long getStatusId() {
		return StatusID;
	}
	
	
	
	public int getStatusIdInt() {
		return (int)StatusID;
	}
	
	
	
	
	
//	public static EnmSysStatus fromValue(long value) {
//        for (EnmSysStatus b : EnmSysStatus.values()) {
//            if (b.StatusID == (value)) {
//                return b;
//            }
//        }
//        return null;
//    }
	
}
