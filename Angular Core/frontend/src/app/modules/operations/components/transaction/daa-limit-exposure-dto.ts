export class DaaLimitExposureDto {
  /**
   * This Dto would provide the data for the exposure section of detail screens of
   * all deal types (Transaction, Distribution, Part. Bought etc)
   **/
  dealSysSeq: number;
  dealDAASysSeq: number;

  dealDAActorTypeCode: string;
  dealDAActorTypeName: string; // Grouping

  dealDAActorCode: string;
  dealDAActorName: string; // Grouping
  isGrossLmt: number; // only for back-end use.

  limitTypeCode: string;
  limitTypeName: string; // Data

  gridHeader: string;

  exposureAmount: number; // Data
  exposureAmountCv: number; // Data

  exposureAmount2: number; // only for back-end use.
  exposureAmountCv2: number; // only for back-end use.
}
