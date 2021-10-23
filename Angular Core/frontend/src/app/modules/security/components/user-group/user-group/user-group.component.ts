import { Component, OnInit } from '@angular/core';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { CommonActions } from 'app/appstore/common/common.actions';
import { NgRedux } from '@angular-redux/store';

@Component({
  selector: 'corr-user-group',
  templateUrl: './user-group.component.html',
  styleUrls: []
})
export class UserGroupComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.USER_GROUP)
    );
  }
}
