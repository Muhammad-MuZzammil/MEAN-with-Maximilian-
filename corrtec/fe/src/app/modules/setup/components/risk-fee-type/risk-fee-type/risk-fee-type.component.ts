import { Component, OnInit } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { formatMessage } from 'devextreme/localization';
import { TableEnums } from '../../../../common/enums-constants/table-enum.enum';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
/**
 * Risk-fee-typeComponent is a container component of risk-fee-type object and will host two components,
 * Risk-fee-type Grid Component and  Risk-fee-type Container Component.
 * It's html template has a router-outlet where the above two components will be rendered.
 */

@Component({
  selector: 'corr-risk-fee-type',
  templateUrl: './risk-fee-type.component.html',
  styleUrls: ['./risk-fee-type.component.scss']
})
export class RiskFeeTypeComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  get RiskFeeType() {
    return formatMessage('RiskFeeType', '');
  }

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.FEE_TYPE)
    );
  }
}
