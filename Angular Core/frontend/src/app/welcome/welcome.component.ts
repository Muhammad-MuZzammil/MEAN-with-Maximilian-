import { Component, OnInit, ViewChild } from '@angular/core';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { MenuActions } from 'app/appstore/menu/menu.actions';
import { AppService } from 'app/app.service';
import { Router } from '@angular/router';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { LoginActions } from 'app/appstore/login/login.actions';
import { DxDrawerComponent } from 'devextreme-angular';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { formatMessage } from 'devextreme/localization';

@Component({
  selector: 'corr-welcome',
  templateUrl: './welcome.component.html',
  styleUrls: []
})
export class WelcomeComponent implements OnInit, WelcomeComponent {
  @ViewChild(DxDrawerComponent) drawer: DxDrawerComponent;

  @select(['common', 'userPreferences', 'menu']) menuObs$;
  @select(['common', 'inputData', 'toggleMenu']) toggleMenu$;
  currentBusinessDate: any;
  menuLayout = 'horizontal';
  toggleMenu = true;

  toolbarContent = [
    {
      widget: 'dxButton',
      location: 'before',
      options: {
        icon: 'menu',
        onClick: () => {
          this.drawer.instance.toggle();
        }
      }
    }
  ];

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public loginActions: LoginActions,
    public router: Router
  ) {}

  ngOnInit() {
    this.toggleMenu$.subscribe(data => {
      // ////commentRemoved
      this.toggleMenu = data;
    });

    this.menuObs$.subscribe(data => {
      if (data === undefined) {
        let menuValue = localStorage.getItem('menu');
        menuValue = menuValue != null ? menuValue : 'horizontal';
        this.store.dispatch<any>(
          this.commonActions.setUserPreferences('menu', menuValue)
        );
        return;
      }

      this.menuLayout = data;
    });

    this.currentBusinessDate = Date().toLocaleString();
  }

  backToHome = () => {
    this.router.navigate([AppLinks.BASE_APP_URL], {
      skipLocationChange: false
    });
  };

  logout = () => {
    this.store.dispatch<any>(this.loginActions.authLogout());
    this.router.navigate(['./'], { skipLocationChange: false });
  };

  corrLocalize = key => {
    return formatMessage(key, '');
  };
}
