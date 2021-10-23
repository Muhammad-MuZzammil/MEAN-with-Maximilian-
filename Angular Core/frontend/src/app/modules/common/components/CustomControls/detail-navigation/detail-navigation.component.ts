import {
  Component,
  OnInit,
  Output,
  Input,
  Inject,
  ComponentFactoryResolver
} from '@angular/core';
import { NavigateEnums } from '../../../enums-constants/detail-enums.enum';
import notify from 'devextreme/ui/notify';
import { CoreComponent } from '../../CoreScripts/core.component';
import { EventEmitter } from '@angular/core';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-detail-navigation',
  templateUrl: './detail-navigation.component.html',
  styleUrls: []
})
export class DetailNavigationComponent<T> extends CoreComponent
  implements OnInit {
  NavigateEnums: any = NavigateEnums;

  @Input() datasource: string;
  @Output() loadDetail: EventEmitter<any> = new EventEmitter();

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public activatedRoute: ActivatedRoute
  ) {
    super(store, router, activatedRoute, commonActions);
  }

  GetNavIndex = () => {
    //const gridData = this.store.getState().common.csGridData.content;  // this.getClientStorage(this.datasource);
    // provide sorted data for detail navigation
    const gridData = this.store.getState().common.inputData.sortedGridData;
    const currentSysSeq = this.store.getState().common.inputData.sysSeq; // this.appState.getInputData('sysSeq');

    return gridData.findIndex(function(item, i) {
      return item.sysSeq === currentSysSeq;
    });
  };

  GetNavRecordId = nav => {
    //const gridData = this.store.getState().common.csGridData.content; // this.getClientStorage(this.datasource);
    // provide sorted data for detail navigation
    const gridData = this.store.getState().common.inputData.sortedGridData;

    const index = this.GetNavIndex();
    switch (nav) {
      case NavigateEnums.FIRST:
        if (index <= 0) {
          notify('This is first record of the current page.', 'info', 2000);
          return;
        }
        // this.appState.setInputData('sysSeq', gridData[0].sysSeq);
        this.store.dispatch<any>(
          this.commonActions.setInputData('sysSeq', gridData[0].sysSeq)
        );
        break;

      case NavigateEnums.PREV:
        if (index <= 0) {
          notify('This is first record of the current page.', 'info', 2000);
          return;
        }

        // this.appState.setInputData('sysSeq', gridData[index - 1].sysSeq);
        this.store.dispatch<any>(
          this.commonActions.setInputData('sysSeq', gridData[index - 1].sysSeq)
        );
        break;

      case NavigateEnums.NEXT:
        if (index >= gridData.length - 1) {
          notify('This is last record of the current page.', 'info', 2000);
          return;
        }
        // this.appState.setInputData('sysSeq', gridData[index + 1].sysSeq);

        this.store.dispatch<any>(
          this.commonActions.setInputData('sysSeq', gridData[index + 1].sysSeq)
        );
        break;

      case NavigateEnums.LAST:
        if (index >= gridData.length - 1) {
          notify('This is last record of the current page.', 'info', 2000);
          return;
        }

        // this.appState.setInputData('sysSeq', gridData[gridData.length - 1].sysSeq);
        this.store.dispatch<any>(
          this.commonActions.setInputData(
            'sysSeq',
            gridData[gridData.length - 1].sysSeq
          )
        );

        break;
    }

    this.loadDetail.emit(null);
  };
}
