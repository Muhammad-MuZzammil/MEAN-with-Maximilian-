import { DataService } from '../../data.service';
import { Injectable } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import * as _ from 'lodash';
import notify from 'devextreme/ui/notify';
export const ERROR_MSG = 'ERROR_MSG';
import * as ActionTypeConst from '../../common/common.const';

export const SET_GROUP_PRIVILEGE_LIST = 'SET_GROUP_PRIVILEGE_LIST';
export const UPDATE_GROUP_PRIVILEGE = 'UPDATE_GROUP_PRIVILEGE';
export const RESET_GROUP_PRIVILEGE_STATE = 'RESET_GROUP_PRIVILEGE_STATE';

@Injectable({
  providedIn: 'root'
})
export class GroupPrivilegeActions {
  constructor(private dataservice: DataService) {}

  setGroupPrivilegeList(treeNodeValue: any) {
    return (dispatch, getState) => {
      const { groupPrivilegeList } = getState().groupPrivilege;

      const value = treeNodeValue;
      let updatedList = {};

      if (value.key.substring(value.key.lastIndexOf('-')) === '-60') {
        if (!value.selected) {
          const key = value.key.substring(0, value.key.lastIndexOf('-'));
          updatedList = groupPrivilegeList.filter(element => {
            element.items.forEach(table => {
              table.items.forEach(task => {
                if (task.id.substring(0, value.key.lastIndexOf('-')) === key) {
                  task.selected = false;
                }
              });
            });

            return true;
          });
          dispatch(this.loadGroupPrivilegeList(updatedList));
        }
      } else {
        const key = value.key.substring(0, value.key.lastIndexOf('-'));
        updatedList = groupPrivilegeList.filter(element => {
          element.items.forEach(table => {
            table.items.forEach(task => {
              if (task.id === key + '-60') {
                task.selected = true;
              }
            });
          });

          return true;
        });
        dispatch(this.loadGroupPrivilegeList(updatedList));
      }
    };
  }

  updateGroupPrivileges() {
    return (dispatch, getState) => {
      const { currentUrl } = getState().menu;
      const { sysSeq, listUrl } = getState().common.inputData;
      const { groupPrivilegeList } = getState().groupPrivilege;
      let arrList = [];

      groupPrivilegeList.forEach(topLevel => {
        topLevel.items.forEach(table => {
          arrList = _.union(
            arrList,
            table.items.filter(privilege => {
              privilege.groupSysSeq = sysSeq;
              return privilege.selected;
            })
          );
        });
      });

      return this.dataservice
        .addData(currentUrl + '/' + sysSeq + listUrl, arrList)
        .subscribe(
          (data: any) => {
            notify(data.msg, 'success', 3000);
            dispatch(this.errormsg(data.msg));
            // dispatch(this.loadGroupPrivilegeList(data.corrdata));
          },
          (err: HttpErrorResponse) => {
            if (err.error instanceof Error) {
              ////commentRemoved
            } else {
              //commentRemoved(err.error);
            }
          }
        );
    };
  }

  loadGroupPrivilegeList(data) {
    return { type: SET_GROUP_PRIVILEGE_LIST, payload: data };
  }

  resetGroupPrivilegeList() {
    return { type: RESET_GROUP_PRIVILEGE_STATE, payload: {} };
  }
  errormsg(data) {
    return { type: ERROR_MSG, payload: data };
  }
}
