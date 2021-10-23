import { Component, OnInit } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';

/**
 * ApplicantComponent is a container component of Applicant object and will host two components,
 * Applicant Grid Component and Applicant Detail Container Component.
 * It's html template has a router-outlet where the above two components will be rendered.
 */
@Component({
  selector: 'corr-applicant',
  templateUrl: './applicant.component.html',
  styleUrls: []
})
export class ApplicantComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.APPLICANT)
    );
  }
}
