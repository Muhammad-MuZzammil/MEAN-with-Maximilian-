package com.corrtec.corrrisk.common.constants;

public final class ConstStatusModePolicy {
	
	public static final int	Default = 0; //only for switch case not in use also not  in database
	public static final int UnapprovedDeals = 10;
	public static final int ApproveAndBookedDeals = 20;
	public static final int	ActiveDeals = 30;
	public static final int	DeActivedeal = 40;
	public static final int	UnApprovedPayments = 50;
	public static final int	ApprovedPayments = 60;
	public static final int	OnPullBackRollBackReSubmitParntSearch = 70;
    public static final int	DistributionRequest = 80;
    public static final int	AutoCreateDealAmendOnAllocateTo = 90;
    public static final int	ApplyPaymentEffectsOnDist = 100;
    public static final int	FutureAvailable = 110;
    public static final int	TransactionDualActionApplicableStatuses = 120;
    public static final int	TransactionAmendmentDualActionApplicableStatuses = 130;
    public static final int	DistributionDualActionApplicableStatuses = 140;
    public static final int	DistributionAmendmentDualActionApplicableStatuses = 150;
    public static final int	ParticipationBoughttDualActionApplicableStatuses = 160;
    public static final int	ParticipationBoughtAmendDualActnApplicableStatuses = 170;
    public static final int	SetIsReserveLimitFalseNoStatusChange = 180;
    public static final int	DualRollBackRestrictStatus = 190;
    public static final int	AdjustmentMergingPolicy = 200;
    public static final int	AdjustmentConvertingPolicy = 210;
    public static final int	AdjustmentCreationPolicy = 220;
    public static final int	TransAdjustmentForceFullyMergingPolicy = 230;
    public static final int	DistAdjustmentForceFullyMergingPolicy = 240;
    public static final int	BookedDeals = 250;
    public static final int	PreApproveStatus=260	;
    public static final int	PostApproveStatus = 270	;
    public static final int	PaidDeals = 280;
    public static final int	AllStatus = 290;
    public static final int	ApproveAndUnApproveStatus = 300;
    public static final int	BookAndApprovedDeals = 310;
    public static final int	MaturedDeals = 320;
    public static final int	CancelledDeals = 330;
    public static final int	PreBookedStatus = 340;
    public static final int	InStatusAllowAwaitingPermission = 350;
    public static final int	NewDealMergingPolicy = 360;
    public static final int	NewAdjustmentMergingPolicy = 370;
    public static final int	NotMoveTransAmendInNotification = 380;
    public static final int	MoveTransAmendInNotification = 390;
    public static final int	DeclinedDeals = 400;
    public static final int	UnApprovedDeals4NewDist = 410;
    public static final int	UnapprovedAndDeActiveDeals = 420;
    public static final int	SkippingActions = 430;
    public static final int	ApprovedDeals = 440;
    public static final int	ParentStatusPolicyForDealMerging = 450;
    public static final int	ActiveAmendmentPolicy = 460;
    public static final int	UnMergedAmendments = 470;
    public static final int	UnSubmitedCreditDeals = 480;
    public static final int	SubmitedCreditDeals   = 490;
    public static final int	DistLookUpForPendingNotification   = 500;
    
    
}
