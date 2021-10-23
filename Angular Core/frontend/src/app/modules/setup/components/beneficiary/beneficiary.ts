export interface Beneficiary {
  sysSeq: number;
  beneCode: string;
  beneName: string;
  beneType: number;
  addr1: string;
  addr2: string;
  addr3: string;
  comments: string;
  interfaceCode: string;

  cuSysSeq: number;
  cuCode: string;
  cuName: string;

  hoCtrySysSeq: number;
  hoCtryName: string;
  ctryName2: string;

  cpSysSeq: number;
  cpCode: string;
  cpName: string;
  cpProvince: string;

  ctrySysSeq: number;
  ctryCode: string;
  ctryName: string;

  siteSysSeq: number;
  siteCode: string;
  siteName: string;

  ucrSysSeq: number;
  ucrCode: string;
  ucrName: string;

  email: string;
  fax: string;
  phone1: string;
  phone2: string;
  swiftCode: string;
  telex: string;
  zipCode: string;
  status: number;
  versionNo: number;
}
