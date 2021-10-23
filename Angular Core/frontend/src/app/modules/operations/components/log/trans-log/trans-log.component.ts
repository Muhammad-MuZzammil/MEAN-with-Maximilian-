import {
  Component,
  OnInit,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { select, NgRedux } from '@angular-redux/store';

import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { CommonActions } from 'app/appstore/common/common.actions';
import CustomStore from 'devextreme/data/custom_store';
import { CoreComponent } from '../../../../common/components/CoreScripts/core.component';
import { formatMessage } from 'devextreme/localization';
import { DxDataGridComponent } from 'devextreme-angular';

@Component({
  selector: 'corr-trans-log',
  templateUrl: './trans-log.component.html',
  styleUrls: []
})
export class TransLogComponent implements OnInit {
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  @select(['menu', 'currentUrl']) currentUrl$;
  currentObjectUrl: any;

  gridDataSource: any = {};
  params: any = {};

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {}

  ngOnInit() {
    this.currentUrl$.subscribe(url => {
      this.currentObjectUrl = url;
    });

    this.gridDataSource.store = new CustomStore({
      // key: 'sysSeq',

      load: (loadOptions: any) => {
        this.params.page = loadOptions.skip / loadOptions.take || 0;
        this.params.size = loadOptions.take || 5;
        this.params.requireTotalCount = loadOptions.requireTotalCount || true;
        this.params.requireGroupCount = loadOptions.requireGroupCount || false;

        if (loadOptions.sort) {
          this.params.sort = loadOptions.sort;
        }
        if (loadOptions.filter) {
          this.params.filter = loadOptions.filter;
        }
        if (loadOptions.totalSummary) {
          this.params.totalSummary = loadOptions.totalSummary;
        }
        if (loadOptions.group) {
          this.params.group = loadOptions.group;
        }
        if (loadOptions.groupSummary) {
          this.params.groupSummary = loadOptions.groupSummary;
        }

        // //commentRemoved(this.params)
        return Promise.all([
          this.store.dispatch<any>(
            this.commonActions.loadLogGrid(this.params, 'translog')
          )
        ])
          .then(() => {
            const gridData = this.store.getState().common.csLogData;
            ////commentRemoved
            ////commentRemoved
            return {
              data: gridData.content || {},
              totalCount: gridData.totalElements || 0,
              groupCount: gridData.groupCount || 0,
              summary: gridData.summary || 0
            };
          })
          .catch(err => {
            ////commentRemoved
            //commentRemoved(err);
            return null;
          });
      }
    });
  }

  corrLocalize = key => {
    // //commentRemoved(key);
    // //commentRemoved(formatMessage(key, ''));

    return formatMessage(key, '');
  };

  showGrid = pBackUrl => {
    ////commentRemoved
    const moduleUrl = this.store.getState().menu.currentModule;
    this.router.navigate(
      [AppLinks.BASE_APP_URL + moduleUrl + this.currentObjectUrl],
      { skipLocationChange: false }
    );
  };

  onToolbarPreparing(e) {
    e.toolbarOptions.items.unshift(
      {
        location: 'after',
        template: ' '
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'arrowleft',
          hint: this.corrLocalize('back'),
          onClick: this.showGrid
        }
      },
      {
        location: 'after',
        widget: 'dxButton',
        options: {
          icon: 'refresh',
          hint: this.corrLocalize('refresh'),
          onClick: this.refreshDataGrid.bind(this)
        }
      }
    );
  }

  refreshDataGrid() {
    this.dataGrid.instance.refresh();
  }
}
