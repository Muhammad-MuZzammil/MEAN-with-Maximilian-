import { Injectable } from '@angular/core';
import { formatMessage } from 'devextreme/localization';

@Injectable({
  providedIn: 'root'
})
export class CorrLocaleService {
  constructor() {}

  getLocale() {
    // tslint:disable-next-line:no-shadowed-variable
    const locale = localStorage.getItem('locale');
    alert(locale);
    return locale != null ? locale : 'de';
  }

  corrLocalize = key => {
    return formatMessage(key, '');
  };
}
