import { Component, OnInit } from '@angular/core';
import { FormGroup, FormBuilder, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';

import { LoginCredentials } from './login-credentials';
import { LoginActions } from 'app/appstore/login/login.actions';
import { NgRedux, select } from '@angular-redux/store';

import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
import { locale, loadMessages, formatMessage } from 'devextreme/localization';
import 'devextreme-intl';

import zhMessages from 'devextreme/localization/messages/zh.json';
import deMessages from 'devextreme/localization/messages/de.json';
import ruMessages from 'devextreme/localization/messages/ru.json';
import customizeEnMessages from '../../../../../assets/Locale/en.json';
import customizeZhMessages from '../../../../../assets/Locale/zh.json';
import customizeDeMessages from '../../../../../assets/Locale/de.json';
import customizeRuMessages from '../../../../../assets/Locale/ru.json';
import { CommonActions } from 'app/appstore/common/common.actions';

@Component({
  selector: 'corr-login',
  templateUrl: './login.component.html',
  styleUrls: []
})
export class LoginComponent implements OnInit {
  loginForm: FormGroup;
  submitted = false;
  // returnUrl :string;

  credentials: LoginCredentials;
  locale: string;
  formatMessage = formatMessage;

  @select(['common', 'userPreferences', 'locale']) localeObs$;
  @select(['common', 'isNewRecord']) isNewRecord$;
  constructor(
    private formBuilder: FormBuilder,
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public loginActions: LoginActions,
    public corrLocaleService: CorrLocaleService
  ) {
    this.initMessages();
    this.localeObs$.subscribe(data => {
      if (data === undefined) {
        let localeValue = localStorage.getItem('locale');
        localeValue = localeValue != null ? localeValue : 'en';
        this.store.dispatch<any>(
          this.commonActions.setUserPreferences('locale', localeValue)
        );
        return;
      }
      locale(data);
    });
  }

  ngOnInit() {
    // debugger;
    // remove local Storage from browser
    localStorage.clear();
    sessionStorage.clear();
    this.credentials = { username: '', password: '' };
    this.loginForm = this.formBuilder.group({
      // default user is TAB, password is 1 -> hashed
      username: [this.credentials.username || 'TAB', Validators.required],
      password: [this.credentials.password || '1', Validators.required]
    });

    // this.returnUrl = this.route.snapshot.queryParams['returnUrl'] || '/';
    this.isNewRecord$.subscribe(data => {
      ////commentRemoved
    });
  }

  get f() {
    return this.loginForm.controls;
  }

  onSubmit() {
    this.submitted = true;

    if (this.loginForm.invalid) {
      return;
    }
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'loginUsername',
        this.loginForm.controls['username'].value
      )
    );
    this.store.dispatch<any>(
      this.loginActions.authAttempt(this.loginForm.value)
    );
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  }

  initMessages() {
    loadMessages(zhMessages);
    loadMessages(deMessages);
    loadMessages(ruMessages);
    loadMessages(customizeEnMessages);
    loadMessages(customizeDeMessages);
    loadMessages(customizeRuMessages);
    loadMessages(customizeZhMessages);
  }
}
