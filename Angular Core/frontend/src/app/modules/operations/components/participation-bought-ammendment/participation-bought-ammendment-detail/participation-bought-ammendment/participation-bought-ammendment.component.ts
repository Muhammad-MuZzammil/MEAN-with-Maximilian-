import { NgRedux } from '@angular-redux/store';
import { Component, OnInit } from '@angular/core';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';

@Component({
  selector: 'corr-participation-bought-ammendment',
  templateUrl: './participation-bought-ammendment.component.html',
  styleUrls: []
})
export class ParticipationBoughtAmmendmentComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.PARTICIPATION_AMEND)
    );
  }
}
