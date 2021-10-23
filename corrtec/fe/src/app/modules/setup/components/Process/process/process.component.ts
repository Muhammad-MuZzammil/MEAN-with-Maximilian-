import { Component, OnInit } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-process',
  templateUrl: './process.component.html'
})
export class ProcessComponent implements OnInit {
  url: string;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService,
    public route: ActivatedRoute
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.PROCESS_SCHEDULE)
    );

    this.route.url.subscribe(url => {
      this.url = url[0].path;
    });
  }
}
