import { Component, OnInit } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';

@Component({
  selector: 'corr-user-generated-reports-container',
  templateUrl: './user-generated-reports-container.component.html',
  styleUrls: ['./user-generated-reports-container.component.scss']
})
export class UserGeneratedReportsContainerComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {}
}
