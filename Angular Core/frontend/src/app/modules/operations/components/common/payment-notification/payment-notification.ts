import { Injectable } from '@angular/core';
import { formatMessage } from 'devextreme/localization';

export interface PaymentNotification {
  paymentSysSeq: number;

  cpSysSeq: number;
  cpCode: string;
  cpName: string;

  branchSysSeq: number;
  branchCode: string;
  branchName: string;

  contrRefNo: string;

  paymentAmount: number;
  // paymentAmountCV: number;

  origStDate: Date;
  paymentDate: Date;

  status: number;
  statusDescr: string;

  ccySysSeq: number;
  ccyCode: string;
  ccyRate: number;

  daysOverDue: number;
  parentDealSysSeq: number;
}
