import { Component, OnInit } from '@angular/core';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';

@Component({
  selector: 'corr-ctrylimit',
  templateUrl: './ctrylimit.component.html',
  styleUrls: ['./ctrylimit.component.scss']
})
export class CtrylimitComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.CTRY_LIMIT)
    );
  }
}
