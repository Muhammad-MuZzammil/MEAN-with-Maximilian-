import {
  Component,
  OnInit,
  ViewChild,
  ComponentFactoryResolver,
  AfterViewInit
} from '@angular/core';
import { select, NgRedux } from '@angular-redux/store';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { Router, ActivatedRoute } from '@angular/router';
import { DxDataGridComponent } from 'devextreme-angular';
import { CommonActions } from 'app/appstore/common/common.actions';
import CustomStore from 'devextreme/data/custom_store';
import { MenuActions } from 'app/appstore/menu/menu.actions';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { GlobalSearchActions } from 'app/appstore/globalSearch/globalsearch.actions';
import { empty } from 'rxjs';
import { GlobalSearch } from '../GlobalSearch';
import { GridComponent } from 'app/modules/common/components/CoreScripts/grid.component';
import { CurrencyDirectiveFunctions } from 'app/modules/common/directives/currency-directive-functions';
import { DecimalPipe } from '@angular/common';
import { CustomDateFormatService } from '../../common/directives/custom-date-format.service';
import { CorrLocaleService } from 'app/modules/common/services/corr-locale.service';

@Component({
  selector: 'corr-global-search-grid',
  templateUrl: './global-search-grid.component.html',
  styleUrls: ['./global-search-grid.component.scss']
})
export class GlobalSearchGridComponent extends GridComponent<GlobalSearch>
  implements AfterViewInit {
  ngAfterViewInit() {
    // throw new Error("Method not implemented.");
  }
  @ViewChild(DxDataGridComponent) dataGrid: DxDataGridComponent;
  directiveValues: {};
  @select(['globalSearch', 'globalSearchResultData']) globalSearchResultData$;
  gridDataResult: any;
  params: any = {};
  isShowGrid = false;

  isPaging = true;
  infoText;

  constructor(
    private localizeService: CorrLocaleService,
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    public decimalPipe: DecimalPipe,
    public menuActions: MenuActions,
    public globablSearchActions: GlobalSearchActions,
    public customDateFormatService: CustomDateFormatService
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      activatedRoute
    );
    this.AmountValues = { amount: 2 };
    this.store.dispatch<any>(this.commonActions.errormsg('NULL'));
    this.globalSearchResultData$.subscribe(data => {
      this.gridDataResult = data;
      // if (data[0]) {
      //   this.gridDataResult = data;
      //   this.isShowGrid = true;
      //   ////commentRemoved
      // } else {
      //   ////commentRemoved
      //   this.isShowGrid = false;
      // }
    });
  }
  ngOnInit() {
    // //commentRemoved(
    //   'init grid',
    //   this.store.getState().globalSearch.globalSearchFilter
    // );
    this.store.dispatch<any>(
      this.globablSearchActions.getResult(
        this.store.getState().globalSearch.globalSearchFilter
      )
    );
    ////commentRemoved
    this.directiveValues = ['amount'];
  }

  onRowPrepared(e) {
    // debugger;
    super.onRowPrepared(e);
    if (e.rowType !== 'data') {
      return;
    }
    if (
      (e.rowType == 'data' && e.data.islockByOtherUser == 1) ||
      (e.data.isLock != undefined && e.data.isLock == 1)
    ) {
      e.rowElement.style.backgroundColor = 'yellow';
      e.rowElement.className = e.rowElement.className.replace('dx-row-alt', '');
    }
    if (!this.isPaging) {
      // this.infoText = "Record count: {2}";
      this.infoText = this.localizeService.corrLocalize('recordCountNotPaging');
      setTimeout(() => {
        var pageClas = document.querySelector('.dx-pages');
        let a;
        console.log('innerHTML', pageClas.innerHTML);
        a = pageClas.innerHTML;
        console.log('a', a);
        // console.log("class", pageClas.innerHTML['class']);
        // console.log("pager1", pager1);
        // a = pager1._host.element.nativeElement.innerHTML;
        // console.log("pageClas", pageClas,pager1._host.element.nativeElement['class']);
        a = a.replace(
          'class="dx-page dx-selection" role="button"',
          'class="dx-page dx-selection" style="display:none;" role="button"'
        );
        pageClas.innerHTML = a;

        // pager1._host.element.nativeElement.innerHTML = a
      }, 1);
    } else {
      this.infoText = 'Page {0} of {1} ({2} items)';
      // this.infoText = this.localizeService.corrLocalize('recordCountPaging');
    }
  }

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

  loadDetail = e => {
    console.log('global search', e);
    this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
    if (e.columnIndex === 0) {
      ////commentRemoved
      this.store.dispatch<any>(
        this.commonActions.setInputData('actionUrl', e.data.actionUrl)
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData('backsearch', true)
      );
      this.store.dispatch<any>(
        this.menuActions.setCurrentMenuSysSeq(e.data.menuSysSeq)
      );

      this.store.dispatch<any>(
        this.menuActions.setCurrentFldrKey(e.data.fldrKey)
      );
      this.store.dispatch<any>(
        this.menuActions.setCurrentFldrCode(e.data.fldrCod)
      );
      this.store.dispatch<any>(
        this.commonActions.setInputData('CurrentRoute', '')
      );
      this.store.dispatch(this.menuActions.setMenuModule(e.data.routerPath));
      let msActionUrl = e.data.actionUrl.split('?');

      this.store.dispatch(this.menuActions.setMenuUrl(msActionUrl[0]));

      ////commentRemoved
      this.router.navigate(
        [
          AppLinks.BASE_APP_URL +
            e.data.routerPath +
            e.data.actionUrl +
            '/' +
            e.data.sysSeq
        ],
        { skipLocationChange: false }
      );
      // this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
    } else {
      this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
      return;
    }
  };
}
