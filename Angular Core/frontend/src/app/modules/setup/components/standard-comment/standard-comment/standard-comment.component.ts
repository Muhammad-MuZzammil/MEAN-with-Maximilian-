import { Component, OnInit } from '@angular/core';
import { TableEnums } from 'app/modules/common/enums-constants/table-enum.enum';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';
/**
 * StandardCommentComponent is a container component of standardComment object and will host two components,
 * StandardComment Grid Component and  StandardComment Container Component.
 * It's html template has a router-outlet where the above two components will be rendered.
 */
@Component({
  selector: 'corr-standard-comment',
  templateUrl: './standard-comment.component.html',
  styleUrls: ['./standard-comment.component.scss']
})
export class StandardCommentComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.STANDARD_COMMENTS)
    );
  }
}
