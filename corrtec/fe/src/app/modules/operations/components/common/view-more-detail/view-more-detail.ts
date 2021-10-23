export interface ViewMoreDetail {
  trxSysSeq: number;

  leSysSeq: number;
  leCode: string; // not present in Transaction Model
  leName: string; // not present in Transaction Model

  cuSysSeq: number;
  cuCode: string; // not present in Transaction Model
  cuName: string; // not present in Transaction Model

  cpSysSeq: number;
  cpCode: string;
  cpName: string;
  cpUcrCode: string; // new

  cpCpTypeCode: string; // new
  cpCpTypeName: string; // new
  cpCpTierCode: string; // new
  cpCpTierName: string; // new

  custSysSeq: number;
  custCode: string; // not present in Transaction Model
  custName: string; // not present in Transaction Model
  custUcrCode: string; // new

  pcpSysSeq: number;
  pcpCode: string; // not present in Transaction Model
  pcpName: string; // not present in Transaction Model
  pcpUcrCode: string; // new

  dcrSysSeq: number;
  dcrCode: string; // not present in Transaction Model
  dcrName: string; // not present in Transaction Model
  dcrRegionName: string; // new
  dcrUcrCode: string; // new

  icrSysSeq: number;
  icrCode: string; // not present in Transaction Model
  icrName: string; // not present in Transaction Model
  icrRegionName: string; // new
  icrUcrCode: string; // new

  icr2SysSeq: number;
  icr2Code: string; // not present in Transaction Model
  icr2Name: string; // not present in Transaction Model
  icr2RegionName: string; // new
  icr2UcrCode: string; // new

  cpCbtierSysSeq: number;
  custCbtierSysSeq: number;
  dcrCbtierSysSeq: number;
  icrCbtierSysSeq: number;
  icr2CbtierSysSeq: number;
  pcpCbtierSysSeq: number;

  cpCustGrpSysSeq: number;
  cpCustGrpName: string;
  cpIsLclRisk: number;

  custCustGrpSysSeq: number;
  custCustGrpName: string;
  custIsLclRisk: number;

  dcrCustGrpSysSeq: number;
  dcrCustGrpName: string;
  dcrIsLclRisk: number;

  icrCustGrpSysSeq: number;
  icrCustGrpName: string;
  icrIsLclRisk: number;

  icr2CustGrpSysSeq: number;
  icr2CustGrpName: string;
  icr2IsLclRisk: number;

  pcpCustGrpSysSeq: number;
  pcpCustGrpName: string;
  pcpIsLclRisk: number;
}
