package com.corrtec.corrrisk.common.enums;

import com.corrtec.corrrisk.common.constants.ConstStatusModePolicy;

public enum EnumStatusModePolicy {
	
	Default(ConstStatusModePolicy.Default), //only for switch case not in use also not  in database
	UnapprovedDeals(ConstStatusModePolicy.UnapprovedDeals),
	ApproveAndBookedDeals(ConstStatusModePolicy.ApproveAndBookedDeals),
	ActiveDeals(ConstStatusModePolicy.ActiveDeals),
	DeActivedeal(ConstStatusModePolicy.DeActivedeal),
	UnApprovedPayments(ConstStatusModePolicy.UnApprovedPayments),
	ApprovedPayments(ConstStatusModePolicy.ApprovedPayments),
	OnPullBackRollBackReSubmitParntSearch(ConstStatusModePolicy.OnPullBackRollBackReSubmitParntSearch),
	DistributionRequest(ConstStatusModePolicy.DistributionRequest),
	AutoCreateDealAmendOnAllocateTo(ConstStatusModePolicy.AutoCreateDealAmendOnAllocateTo),
	ApplyPaymentEffectsOnDist(ConstStatusModePolicy.ApplyPaymentEffectsOnDist),
	FutureAvailable(ConstStatusModePolicy.FutureAvailable),
	TransactionDualActionApplicableStatuses(ConstStatusModePolicy.TransactionDualActionApplicableStatuses),
	TransactionAmendmentDualActionApplicableStatuses(ConstStatusModePolicy.TransactionAmendmentDualActionApplicableStatuses),
	DistributionDualActionApplicableStatuses(ConstStatusModePolicy.DistributionDualActionApplicableStatuses),
	DistributionAmendmentDualActionApplicableStatuses(ConstStatusModePolicy.DistributionAmendmentDualActionApplicableStatuses),
	ParticipationBoughttDualActionApplicableStatuses(ConstStatusModePolicy.ParticipationBoughttDualActionApplicableStatuses),
	ParticipationBoughtAmendDualActnApplicableStatuses(ConstStatusModePolicy.ParticipationBoughtAmendDualActnApplicableStatuses),
	SetIsReserveLimitFalseNoStatusChange(ConstStatusModePolicy.SetIsReserveLimitFalseNoStatusChange),
	DualRollBackRestrictStatus(ConstStatusModePolicy.DualRollBackRestrictStatus),
	AdjustmentMergingPolicy(ConstStatusModePolicy.AdjustmentMergingPolicy),
	AdjustmentConvertingPolicy(ConstStatusModePolicy.AdjustmentConvertingPolicy),
	AdjustmentCreationPolicy(ConstStatusModePolicy.AdjustmentCreationPolicy),
	TransAdjustmentForceFullyMergingPolicy(ConstStatusModePolicy.TransAdjustmentForceFullyMergingPolicy),
	DistAdjustmentForceFullyMergingPolicy(ConstStatusModePolicy.DistAdjustmentForceFullyMergingPolicy),
	BookedDeals(ConstStatusModePolicy.BookedDeals),
	PreApproveStatus(ConstStatusModePolicy.PreApproveStatus),
	PostApproveStatus(ConstStatusModePolicy.PostApproveStatus),
	PaidDeals(ConstStatusModePolicy.PaidDeals),
	AllStatus(ConstStatusModePolicy.AllStatus),
	ApproveAndUnApproveStatus(ConstStatusModePolicy.ApproveAndUnApproveStatus),
	BookAndApprovedDeals(ConstStatusModePolicy.BookAndApprovedDeals),
	MaturedDeals(ConstStatusModePolicy.MaturedDeals),
	CancelledDeals(ConstStatusModePolicy.CancelledDeals),
	PreBookedStatus(ConstStatusModePolicy.PreBookedStatus),
	InStatusAllowAwaitingPermission(ConstStatusModePolicy.InStatusAllowAwaitingPermission),
	NewDealMergingPolicy(ConstStatusModePolicy.NewDealMergingPolicy),
	NewAdjustmentMergingPolicy(ConstStatusModePolicy.NewAdjustmentMergingPolicy),
	NotMoveTransAmendInNotification(ConstStatusModePolicy.NotMoveTransAmendInNotification),
	MoveTransAmendInNotification(ConstStatusModePolicy.MoveTransAmendInNotification),
	DeclinedDeals(ConstStatusModePolicy.DeclinedDeals),
	UnApprovedDeals4NewDist(ConstStatusModePolicy.UnApprovedDeals4NewDist),
	UnapprovedAndDeActiveDeals(ConstStatusModePolicy.UnapprovedAndDeActiveDeals),
	SkippingActions(ConstStatusModePolicy.SkippingActions),
	ApprovedDeals(ConstStatusModePolicy.ApprovedDeals),
	ParentStatusPolicyForDealMerging(ConstStatusModePolicy.ParentStatusPolicyForDealMerging),
	ActiveAmendmentPolicy(ConstStatusModePolicy.ActiveAmendmentPolicy),
	UnMergedAmendments(ConstStatusModePolicy.UnMergedAmendments),
	UnSubmitedCreditDeals(ConstStatusModePolicy.UnSubmitedCreditDeals),
	SubmitedCreditDeals(ConstStatusModePolicy.SubmitedCreditDeals  ),
	DistLookUpForPendingNotification(ConstStatusModePolicy.DistLookUpForPendingNotification);
	
	
	
	private final long statusModePolicyCode;
	
	private EnumStatusModePolicy(long statusModePolicyCode) {
		this.statusModePolicyCode = statusModePolicyCode;
	}
	
	public long getStatusModePolicyCode()
	{
		return statusModePolicyCode;
	}
	
	public static EnumStatusModePolicy fromValue(long value) {
        for (EnumStatusModePolicy b : EnumStatusModePolicy.values()) {
            if (b.statusModePolicyCode == value) {
                return b;
            }
        }
        return null;
    }
	
}
