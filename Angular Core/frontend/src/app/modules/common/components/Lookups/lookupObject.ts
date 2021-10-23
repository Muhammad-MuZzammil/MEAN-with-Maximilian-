 import { LookupTypeEnums } from '../../enums-constants/detail-enums.enum';

export interface LookupObject {
     code: string;
     name: string;
     statusSysSeq: number;

}

export interface LookupParamsObject {
     result: LookupObject;
     invalid: false;
     isLogout: false;
     lookupUrl: string;
     targetControls: string;
     targetFields: string;
     args: LookupArgsObject;
}

export interface LookupArgsObject {
     parentSysSeq: number;
     code: string;
     name: string;
     modeId: number; // TODO - Should be ENUM
     lookupType: LookupTypeEnums.SINGLE;
   
}

export interface CcyLookupObject {
     ccyCode: string;
     ccyName: string;
     statusSysSeq: number;

}