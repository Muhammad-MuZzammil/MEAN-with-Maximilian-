import { Component, OnInit } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router } from '@angular/router';
import { MenuActions } from 'app/appstore/menu/menu.actions';

@Component({
  selector: 'corr-corrrisk-home',
  templateUrl: './corrrisk-home.component.html',
  styleUrls: []
})
export class CorrriskHomeComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public menuActions: MenuActions,
    public router: Router
  ) {}

  ngOnInit() {}

  navigateToFavourite(routerPath, actionUrl) {
    //commentRemoved(routerPath + actionUrl);
    this.router.navigate(['/corrrisk' + routerPath + actionUrl], {
      skipLocationChange: false
    });
    // this.appState.setBreadCrumb(data.itemData.path, true);
    this.store.dispatch(this.commonActions.resetGridParams());
    this.store.dispatch(this.menuActions.setMenuModule(routerPath));
    this.store.dispatch(this.menuActions.setMenuUrl(actionUrl));
  }
}
