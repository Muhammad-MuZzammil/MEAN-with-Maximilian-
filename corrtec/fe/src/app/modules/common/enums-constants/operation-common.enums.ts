export enum OperationCommonEnums {
  TRANSACTION_DIST_URL = '/transaction/distribution',
  PARTICIPATION_DIST_URL = '/partbought/distribution',
  DISTRIBUTION_URL = '/distribution',
  CPVIEWMORE_URL = '/transaction/cpviewmore',
  TRANSACTION = '/transaction',
  TRANSACTION_AMENDMENT = '/transactionamendment',
  PARTICIPATION = '/partbought',
  PARTICIPATION_AMD = '/partboughtammendment',
  TRANSACTION_AMD = '/transactionamendment',
  DISTRIBUTION_AMD = '/distributionamend'
}

export enum OperationTypeEnums {
  T = 'Transaction',
  PB = 'Participation Bought',
  D = 'Distribution',
  TA = 'Transaction Amendments',
  PBA = 'Partcipation Bought Amendment'
}

export enum OperationTypeSysSeqEnums {
  T = 1,
  PB = 3,
  D = 5,
  TA = 2,
  PBA = 4
}
