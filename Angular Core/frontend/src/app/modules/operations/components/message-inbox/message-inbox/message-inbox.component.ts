import { Component, OnInit } from '@angular/core';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
import { CommonActions } from 'app/appstore/common/common.actions';
import { NgRedux } from '@angular-redux/store';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';

@Component({
  selector: 'corr-message-inbox',
  templateUrl: './message-inbox.component.html',
  styleUrls: ['./message-inbox.component.scss']
})
export class MessageInboxComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.MESSAGE)
    );
  }
}
