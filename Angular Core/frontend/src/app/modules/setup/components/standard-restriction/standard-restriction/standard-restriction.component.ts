import { Component, OnInit } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
/**
 * StandardRestrictionComponent is a container component of StandardRestriction object and will host two components,
 * StandardRestriction Grid Component and  StandardRestriction Container Component.
 * It's html template has a router-outlet where the above two components will be rendered.
 */
@Component({
  selector: 'corr-standard-restriction',
  templateUrl: './standard-restriction.component.html',
  styleUrls: ['./standard-restriction.component.scss']
})
export class StandardRestrictionComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData(
        'tableId',
        TableEnums.STANDARD_RESTRICTIONS
      )
    );
  }
}
