export class CreateCondition {
  // FirstFieldSysSeq: number;
  // FirstFieldName: string;
  // FirstFieldDataType: string;
  // SecondFieldSysSeq: number;
  // SecondFieldNameMeta: string;
  // SecondFieldName: string;
  // SecondfieldDataType: string;
  // FieldRelation: number;
  // QueryRelation: number;
  // EMcondition: number;
  // RuleType: number;
  // DiffBT: number;
  // isNextFieldisLookup: string;

  sysSeq: number;
  condSetSysSeq: number;
  leftFieldSysSeq: number;
  leftFieldDataType: string;
  leftFieldCaption: string;
  rightFieldSysSeq: number;
  rightFieldCaption: string;
  isNextFieldisLookup: string;
  compareOperator: string;
  condType: number;
  compareValue: string;
  compareValueForDiff: number;
  condDescription: string;
  isExclusive: number;
  compareValueDescription: string;

  SecondFieldSysSeqMeta: number;
  SecondFieldNameMeta: string;
}
