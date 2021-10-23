import { StatusModel } from 'app/modules/common/models/status';
import { SiteModel } from './site';

export interface User {
  sysSeq: number;
  name: string; // this is name
  username: string; // this is ID
  lastLoginDate: Date;
  email: string;
  password: string;
  cuSysSeq: number;
  cuCode: string;
  cuName: string;
  confirmPassword: string;
  pin: number;
  isLogin: boolean;
  isFirstLogin: boolean;
  isSysUser: number;
  activeFrom: Date;
  activeTo: Date;
  activeNoDays: number;
  invalidAttempDuration: number;
  invalidAttempCrt: number;
  lastInvalidAttemp: number;
  phoneNo1: string;
  phoneNo2: string;
  mobileNo: string;
  fax: string;
  isGlobalAdmin: boolean;
  canAssignGlobalAdmin: boolean;
  outOfOffice: boolean;
  approveAmountCcy: string;
  dealApproveAmount: number;
  isUnlimitedUser: boolean;
  siteSysSeq: number;
  siteCode: string;
  siteName: string;
  city: string;
  address: string;
  country: string;
  returningOn: Date;
  isLimitAdmin: boolean;
  statusDescr: string;
  status: number;
  versionNo: number;
}

export interface UserPin {
  sysSeq: number;
  oldPin: number;
  pin: number;
  confirmNewPin: number;
  username: string;
}

export interface UserPassword {
  sysSeq: number;
  pin: number;
  oldPassword: number;
  password: number;
  confirmNewPassword: number;
  username: string;
} 

