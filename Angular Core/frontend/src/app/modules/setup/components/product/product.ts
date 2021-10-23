export interface Product {
  sysSeq: number;
  productCode: string;
  productName: string;
  interfaceCode: string;
  incidentalDealIndicator: number;
  status: number;
  statusDescr: string;
  versionNo: number;
  productCategory: number;
  riskWeightingPercentage: number;
  isSilentGuaranteeExpDate: number;
  isAssetCatogory: number;
  isBalSheet: number;
  financialAccounting: string;
  managementtAccounting: string;
  productTypeSysSeq: number;
  productTypeName: string;
  lgdSysSeq: number;
  lgdName: string;

  setupPrice: string;
  priority: number;
  oldProdSysSeq;
  oldLgdSysSeq;
}
