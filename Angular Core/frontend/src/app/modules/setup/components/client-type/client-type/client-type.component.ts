import { Component, OnInit } from '@angular/core';
import { loadMessages, locale, formatMessage } from 'devextreme/localization';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';

/**
 * Client-typeComponent is a container component of Client-type object and will host two components,
 * Client-type Grid Component and Client-type Detail Container Component.
 * It's html template has a router-outlet where the above two components will be rendered.
 */

@Component({
  selector: 'corr-client-type',
  templateUrl: './client-type.component.html',
  styleUrls: []
})
export class ClientTypeComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.CLIENT_TYPE)
    );
  }

  get ClientType() {
    return formatMessage('Client Type', '');
  }
}
