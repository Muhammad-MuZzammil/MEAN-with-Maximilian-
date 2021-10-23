import { Component, OnInit } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';

/**
 * DSRComponent is a container component of DSR object and will host two components,
 * DSR Grid Component and DSR Detail Container Component.
 * It's html template has a router-outlet where the above two components will be rendered.
 */

@Component({
  selector: 'corr-dsr',
  templateUrl: './dsr.component.html',
  styleUrls: ['./dsr.component.scss']
})

/**
 * DSR = Deal Shielding Restrictions
 */
export class DsrComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'tableId',
        TableEnums.SHIELDING_RESTRICTIONS
      )
    );
  }
}
