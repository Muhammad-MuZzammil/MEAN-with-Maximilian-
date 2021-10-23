import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { ListComponent } from 'app/modules/common/components/CoreScripts/list.component';

import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';

import { UserGroup } from '../user-group';
import { UserGroupLookupComponent } from '../user-group-lookup/user-group-lookup.component';
import { UserAssociatedGroupDetailComponent } from '../../user/user-associated-group-detail/user-associated-group-detail.component';
import { LookupHostDirective } from 'app/modules/common/components/Host/lookup-host.directive';

@Component({
  selector: 'corr-user-group-list',
  templateUrl: './user-group-list.component.html',
  styleUrls: []
})
export class UserGroupListComponent extends ListComponent<UserGroup>
  implements OnInit {
  foundDuplicate: boolean;
  @ViewChild(LookupHostDirective) lookupHost: LookupHostDirective;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.foundDuplicate = false;
  }
  associate = (sysSeq: number) => {
    this.listLookupResultSet$.subscribe(data => {
      if (
        this.gListURL === null ||
        this.gListURL === undefined ||
        this.gListURL[0] === undefined
      ) {
        return;
      }

      if (data === null || data === undefined || data.sysSeq === undefined) {
        return;
      }
      //  //commentRemoved("ResultSet Data:",data.groupCode)
      //  //commentRemoved("List  Data Source:",this.gListDS)

      if (this.gListDS != null) {
        for (const i in this.gListDS) {
          if (data.groupCode === this.gListDS[i].groupCode) {
            this.foundDuplicate = true;
          }
        }
      }

      if (this.gListDS.includes(data.sysSeq)) {
        return;
      }
    });
    if (!this.foundDuplicate) {
      this.store.dispatch<any>(
        this.commonActions.associateRecord(this.gListURL, sysSeq)
      );
    } else {
      this.foundDuplicate = false;
    }
  };

  ngAfterViewInit() {
    this.ngAfterChildViewInit();
  }

  ngOnInit() {
    this.gListURL = '/usergroup';
    this.store.dispatch<any>(
      this.commonActions.setInputData('listUrl', this.gListURL)
    );
    this.listNewLookup = [
      new ComponentItem('userGroupLookup', UserGroupLookupComponent, {
        lookupUrl: this.gListURL,
        targetControls: 'sysSeq, groupCode, groupName',
        targetFields: 'sysSeq, groupCode, groupName'
      })
    ];
  }

  displayModuleAssignment = e => {
    // this.loadUserGroupComponent(e.data.sysSeq);
  };

  // loadUserGroupComponent = (sysSeq) => {
  //   const componentObject = UserAssociatedGroupDetailComponent;
  //   const componentFactory = this.componentFactoryResolver.resolveComponentFactory(componentObject);

  //   const viewContainerRef = this.lookupHost.viewContainerRef;
  //   viewContainerRef.clear();

  //   const componentRef = viewContainerRef.createComponent(componentFactory);
  //   this.gDynamicComponents.push(viewContainerRef);

  //   this.store.dispatch<any>(this.commonActions.setInputData('sysSeq', sysSeq));

  // }
}
