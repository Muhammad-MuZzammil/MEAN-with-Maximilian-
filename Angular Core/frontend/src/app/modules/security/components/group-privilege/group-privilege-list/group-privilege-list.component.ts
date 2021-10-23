import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  OnDestroy,
  ViewChild
} from '@angular/core';
import { ListComponent } from 'app/modules/common/components/CoreScripts/list.component';

import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';

import { GroupPrivilege } from '../group-privilege';
import { GroupPrivilegeActions } from 'app/appstore/security/group-privilege/group-privilege.actions';
import * as _ from 'lodash';
import { DxTreeViewComponent } from 'devextreme-angular';

@Component({
  selector: 'corr-group-privilege-list',
  templateUrl: './group-privilege-list.component.html',
  styleUrls: []
})
export class GroupPrivilegeListComponent extends ListComponent<GroupPrivilege>
  implements OnInit, OnDestroy {
  @ViewChild(DxTreeViewComponent) treeViewGrid: DxTreeViewComponent;
  // products: GroupPrivilege[];
  userGrouptype: any;
  childSysSeq: any;
  checkedItems: GroupPrivilege[] = [];
  groupPrivilegeListDS: any = new Object() as GroupPrivilege;

  @select(['groupPrivilege', 'groupPrivilegeList']) gplistDS$;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public groupPrivilegeActions: GroupPrivilegeActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    // this.gplistDS$.subscribe(data => {

    //   this.groupPrivilegeListDS = data;

    // });
  }

  ngOnInit() {
    this.childSysSeq = this.store.getState().common.inputData.userGroupSysSeq;

    this.gListURL = '/moduleassignment/' + this.childSysSeq;

    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
    this.listDS$.subscribe(data => {
      this.store.dispatch<any>(
        this.groupPrivilegeActions.loadGroupPrivilegeList(data)
      );
    });

    this.gplistDS$.subscribe(data => {
      if (data.length !== undefined) {
        data.forEach(element => {
          element.items = _.sortBy(element.items, 'text');
          element.text = this.toCamelCase(element.text);

          element.items.forEach(level1 => {
            level1.items = _.sortBy(level1.items, 'text');
            level1.text = this.toCamelCase(level1.text);

            ////commentRemoved("elements.items:", level1.items)
            level1.items.forEach(level2 => {
              level2.text = this.toCamelCase(level2.text);
            });
          });
        });
      }
      this.groupPrivilegeListDS = data;
    });
  }
  toCamelCase(str) {
    return str
      .split(' ')
      .map(function(word, index) {
        // If it is the first word make sure to lowercase all the chars.
        // if(index == 0){
        //   return word.toLowerCase();
        // }
        // If it is not the first word only upper case the first char and lowercase the rest.
        return (
          word.charAt(0).toUpperCase() +
          word.substring(1, word.length).toLowerCase()
        );
      })
      .join(' ');
  }
  ngOnDestroy() {}

  selectionChanged(e) {
    //   const value = e.node;
    //   let updatedList = {};

    //   if (value.key.substring(value.key.lastIndexOf('-')) === '-60') {
    //     if (!value.selected) {
    //               const key = value.key.substring(0, value.key.lastIndexOf('-'));
    //               updatedList = this.gListDS.filter(element => {
    //                 element.items.forEach(table => {
    //                     table.items.forEach(task => {
    //                         if (task.id.substring(0, value.key.lastIndexOf('-')) === key) {
    //                             task.selected = false;
    //                         }
    //                     });
    //                 });

    //                 return true;
    //             });
    //             this.store.dispatch<any>(this.commonActions.loadedList(updatedList));
    //    }
    // } else {
    //             const key = value.key.substring(0, value.key.lastIndexOf('-'));
    //               updatedList = this.gListDS.filter(element => {
    //                 element.items.forEach(table => {
    //                     table.items.forEach(task => {
    //                         if (task.id === key + '-60') {
    //                             task.selected = true;
    //                         }
    //                     });
    //                 });

    //                 return true;
    //             });
    //             this.store.dispatch<any>(this.commonActions.loadedList(updatedList));

    // }

    this.store.dispatch<any>(
      this.groupPrivilegeActions.setGroupPrivilegeList(e.node)
    );
  }

  updateGroupPrivilege = () => {
    this.store.dispatch<any>(
      this.groupPrivilegeActions.updateGroupPrivileges()
    );
  };
}
