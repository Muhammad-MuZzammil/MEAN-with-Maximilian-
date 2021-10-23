import { Component, OnInit } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';

@Component({
  selector: 'corr-limit-parameters',
  templateUrl: './limit-parameters.component.html',
  })
export class LimitParametersComponent implements OnInit {

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.LIMIT_PARAMETERS)
    );
    
  }

}