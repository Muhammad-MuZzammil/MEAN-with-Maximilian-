export enum TaskConstant {
  CREATENEW = 'createNew',
  BACK = 'back',
  BACKTOPREVIOUSSCREEN = 'backtopreviousscreen',
  SAVE = 'save',
  CANCEL = 'cancel',
  MODIFY = 'modify',
  VERIFY = 'verify',
  DELETE = 'delete',
  UPDATE = 'update',
  ACTIVATE = 'activate',
  DEACTIVATE = 'deactivate',
  REVERTCHANGES = 'revertchanges',
  CLEAR = 'clear',
  REFRESH = 'refresh',
  COMMENT = 'Comment',
  SUBMIT = 'Submit',
  RESUBMIT = 'Resubmit',
  DECLINE = 'Decline',
  REBOUND = 'Rebound',
  APPROVE = 'Approve',
  BOOK = 'Book',
  EMPTY = '',
  CANCELRECORD = 'Cancel Record',
  RESERVELIMIT = 'Reserve Limit',
  REBOUNDRESERVELIMIT = 'Rebound Reserve Limit',
  PULLBACK = 'Pull Back',
  MATURED = 'Matured',
  UNBOUND = 'Unbound',
  ROLLBACK = 'Roll Back',
  UNRESERVE = 'Unreserve',
  UNRESERVE_LIMIT = 'UnreserveLimit',
  VIEW_LIMIT_AVAILABILITY = 'ViewLimitAvailability',
  Upload_New = 'uploadNew',
  Change = 'change',
  SUBMIT_DIST_REQUEST = 'Dist. Request',
  PULLBACK_DIST_REQUEST = 'Pullback Dist. Request',
  RELEASE_DIST_REQUEST = 'Release Dist. Request',
  REJECT_DIST_REQUEST = 'Reject Dist. Request',

  SUBMIT_DIST = 'DistRequest',
  PULLBACK_DIST = 'PullbackDistRequest',
  RELEASE_DIST = 'ReleaseDistRequest',
  REJECT_DIST = 'RejectDistRequest',

  DISTRIBUTE = 'Distribute',
  EXCESS_APPROVAL_REQUEST = 'ExcessApprovalRequest',
  APPROVE_EXCESS = 'ApproveExcess',
  DECLINE_EXCESS = 'DeclineExcess',
  COMMENTS = 'Comment',
  INSERT_VIEW_COMMENTS = 'insertViewComments',
  PULLBACK_EXCESS_APPROVAL_REQUEST = 'pullBackExcessApproval',
  PAYMENT_RECIEVED = 'PaymentRecieved',

  //for awaiting permission case
  DEAL_PERMITTED = 'Permit',
  DEAL_DECLINE = 'Decline Deal',
  VALIDITY_OF_APPROVAL = 'validityOfApproval',

  DEAL_PERMITTED_ACTN = 'Permit',
  DEAL_DECLINE_ACTN = 'DeclineDeal',
  VALIDITY_OF_APPROVAL_ACTN = 'ValidityOfApproval',

  MANUAL_LOCK_DEAL = 'Lock',
  UNLOCK_MANUAL_LOCK_DEAL = 'Unlock',
  FORCE_UNLOCK_MANUAL_LOCK_DEAL = 'ForceUnlock',
  AUTO_APPROVAL_AUDIT = 'autoApprovalAudit',

  AUTO_APPROVAL_AUDIT_ACTN = 'AutoApprovalAudit',

  VIEW_APPROVED_EXCEPTIONS = 'viewApprovedExceptions',

  DISPLAY_LIMITS = 'displayLimits',

  GENERATE_REPORT = 'generateReport',

  VIEW_GENERATED_REPORT = 'viewGeneratedReport',

  PRINT = 'print',

  VIEW_AMENTDMENT_EFFECTS = 'View Amendment Effects'
}

export enum enmFolderCode {
  ENTER_NEW = 0,
  ENTERED = 10,
  PENDING_APPROVAL = 30,
  APPROVED = 50,
  DECLINE = 60,
  BOOKED = 70,
  MATURED_AND_PAID = 80,
  REBOUNDED = 100,
  CANCELED = 110,
  PENDING_DISTRIBUTION = 150,
  // TRANS_EXCESS_APP_CUST = 160
  TRANS_EXCESS_APP = 160,
  PENDING_NOTFCTN_TRANS = 200
}
