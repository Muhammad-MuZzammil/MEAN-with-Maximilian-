import { Component, OnInit } from '@angular/core';
import { formatMessage } from 'devextreme/localization';
import { select } from '@angular-redux/store';

@Component({
  selector: 'corr-footer',
  templateUrl: './footer.component.html',
  styleUrls: []
})
export class FooterComponent implements OnInit {
  @select(['common', 'errormsg']) errormsg$;

  errormessage: string;

  constructor() {
    this.errormsg$.subscribe(data => {
      this.errormessage = data;
    });
  }

  ngOnInit() {}

  corrLocalize = key => {
    return formatMessage(key, '');
  };
}
