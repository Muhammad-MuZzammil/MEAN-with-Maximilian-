import { Component, OnInit } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { CorrLocaleService } from '../../../../common/services/corr-locale.service';
import { TableEnums } from '../../../../common/enums-constants/table-enum.enum';

@Component({
  selector: 'corr-message-workflow',
  templateUrl: './message-workflow.component.html',
  styleUrls: ['./message-workflow.component.scss']
})
export class MessageWorkflowComponent implements OnInit {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public localizeService: CorrLocaleService
  ) {}

  ngOnInit() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('tableId', TableEnums.MESSAGE_WORKFLOW)
    );
  }
}
