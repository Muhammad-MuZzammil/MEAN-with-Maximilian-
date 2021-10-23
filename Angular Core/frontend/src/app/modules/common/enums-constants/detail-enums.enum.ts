export enum NavigateEnums {
  FIRST,
  PREV,
  NEXT,
  LAST
}

export enum ActionEnums {
  GET = 'get',
  GRID = '/grid',
  LOOKUP = '/lookup',
  LOOKUPOPERATION = '/lookupoperations',
  LOOKUPVALIDATIONCHECKS = '/validation/lookup',
  DETAIL = '/detail',
  ADD = '/add',
  DELETE = '/delete',
  UPDATE = '/update',
  VERIFY = '/verify',
  SUBMIT = '/submit',
  RESUBMIT = '/resubmit',
  REBOUND = '/rebound',
  ACTIVATE = '/activate',
  DEACTIVATE = '/deactivate',
  ASSOCIATE = '/associate',
  DISSOCIATE = '/dissociate',
  REVERTCHANGES = '/revert',
  DECLINE = '/decline',
  PAID = '/paid',
  APPROVE = '/approve',
  BOOK = '/book',
  CANCEL = '/cancel',
  PULLBACK = '/pullback',
  MATURED = '/matured',
  RESERVELIMIT = '/reserve',
  UNBOUND = '/unbound',
  UNBOUNDWITHUNRESERVE = '/unboundwithunreserve',
  UNRESERVE = '/unreserve',
  ROLLBACK = '/rollback',
  REBOUNDWITHRESERVE = '/reboundwithreserve',
  PERMIT = '/permit',
  DEALDECLINE = '/dealdecline',
  READ = '/read',
  UNREAD = '/unread'
}

/**
 * ENUMS for calling GRIDS.
 */
export enum GridEnums {
  EXPOSURE = '/exposure',
  EXECUTEPROCESS = '/executeprocess',
  STOPPROCESS = '/stopprocess'
}

export enum DetailEnums {}

export enum LookupTypeEnums {
  SINGLE = 'single',
  MULTI = 'multi'
}

export enum Errors {}
