export interface DealLock {
  sysSeq: number;
  trxSysSeq: number;
  trxPbSysSeq: number;
  trxDistSysSeq: number;
  trxAmdSysSeq: number;
  trxPbAmdSysSeq: number;
  trxDistAmndSysSeq: number;
  dlTypeSysSeq: number;
  lockBySysSeq: number;
  lockId: number;
  lockOn: Date;
  expireOn: Date;
}
