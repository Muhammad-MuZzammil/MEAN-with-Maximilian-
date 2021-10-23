import { Component, OnInit } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';

/**
 * InterbankComponent is a container component of Interbank object and will host two components,
 * Interbank Grid Component and Interbank Detail Container Component.
 * It's html template has a router-outlet where the above two components will be rendered.
 */

@Component({
  selector: 'corr-interbank-rate',
  templateUrl: './interbank-rate.component.html',
  styleUrls: []
})
export class InterbankRateComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.INTER_BANK_RATE)
    );
  }
}
