import { Component, OnInit } from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';

@Component({
  selector: 'corr-trx',
  templateUrl: './trx.component.html',
  styleUrls: ['./trx.component.scss']
})
export class TrxPbComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {}
}
