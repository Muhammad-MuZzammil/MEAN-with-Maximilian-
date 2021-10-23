import { Component, OnInit } from '@angular/core';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { formatMessage } from 'devextreme/localization';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';

@Component({
  selector: 'corr-cblimit',
  templateUrl: './cblimit.component.html',
  styleUrls: []
})
export class CblimitComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.CB_LIMIT)
    );
  }
}
