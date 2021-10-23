import { Component, OnInit } from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';

@Component({
  selector: 'corr-distribution-mis',
  templateUrl: './distribution-mis.component.html',
  styleUrls: ['./distribution-mis.component.scss']
})
export class DistributionMisComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {}
}
