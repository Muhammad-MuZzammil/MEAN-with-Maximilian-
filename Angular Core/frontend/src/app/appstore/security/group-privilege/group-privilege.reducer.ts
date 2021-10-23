import * as GroupPrivilegeActions from './group-privilege.actions';

import { GroupPrivilegeState } from './group-privilege.state';

const initialState: GroupPrivilegeState = {
  groupPrivilegeList: {},
  errormsg: ''
};

export const GroupPrivilegeReducer = function(
  state: GroupPrivilegeState = initialState,
  action: any
): GroupPrivilegeState {
  switch (action.type) {
    case GroupPrivilegeActions.SET_GROUP_PRIVILEGE_LIST:
      return {
        ...state,
        groupPrivilegeList: action.payload
      };

    case GroupPrivilegeActions.RESET_GROUP_PRIVILEGE_STATE:
      return {
        ...state,
        groupPrivilegeList: action.payload
      };
    case GroupPrivilegeActions.ERROR_MSG:
      return { ...state, errormsg: action.payload };

    default:
      return state;
  }
};
