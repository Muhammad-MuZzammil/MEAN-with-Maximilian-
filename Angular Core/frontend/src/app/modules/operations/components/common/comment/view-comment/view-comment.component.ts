import {
  OnInit,
  Component,
  ComponentFactoryResolver,
  ViewChild
} from '@angular/core';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';
import { CommentDTO } from '../comment';
import { DxScrollViewComponent } from 'devextreme-angular';
import { OperationTypeEnums } from 'app/modules/common/enums-constants/operation-common.enums';

@Component({
  selector: 'corr-view-comment',
  templateUrl: './view-comment.component.html',
  styleUrls: ['./view-comment.css']
})
export class ViewCommentComponent extends LookupComponent<CommentDTO>
  implements OnInit {
  @ViewChild(DxScrollViewComponent) scrollView: DxScrollViewComponent;
  private dataForGrid: any;
  @select(['transaction', 'ViewCommentsData']) viewComments$;
  @select(['common', 'csGridData']) commentGrid$;

  private commentGrid: any;
  hideInsertSection = true;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dataService: DataService
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'View Comments'
    );
    this.dynamicLookupVisible = true;
    this.gGridPageSize = 5;
    this.commentGrid = this.commentGrid$.subscribe(data => {
      if (data.corrdata) this.gLookupDS = data.corrdata.content;
    });
    // In the case of Transaction detail as lookup we have to
    // hide save button, user cannot insert comments
    console.log(this.store.getState().menu.currentfFldrCod);
    if (180 == this.store.getState().menu.currentfFldrCod) {
      this.hideInsertSection = false;
    }
    if (this.store.getState().common.inputData.newWindowSysSeq) {
      this.hideInsertSection = false;
    }
  }

  checkOperationType = dealtype => {
    if (dealtype.childDealType === 'D') {
      return OperationTypeEnums.D;
    } else if (dealtype.parentDealType === 'T') {
      return OperationTypeEnums.T;
    } else if (dealtype.parentDealType === 'PB') {
      return OperationTypeEnums.PB;
    } else if (dealtype.parentDealType === 'TA') {
      return OperationTypeEnums.TA;
    } else if (dealtype.parentDealType === 'PBA') {
      return OperationTypeEnums.PBA;
    }
    // switch (type) {
    //   case 'T':
    //     return OperationTypeEnums.T;
    //   case 'PB':
    //     return OperationTypeEnums.PB;
    //   case 'D':
    // }
  };

  ngOnDestroy() {
    super.ngOnDestroy();
    this.commentGrid.unsubscribe();
  }

  selectRecord = event => {
    //commentRemoved(event.data, 'select');
    // this.store.dispatch<any>(
    //   this.commonActions.setInputData('selectComment',event.data)
    // );
    this.store.dispatch<any>(this.commonActions.loadedChildDetail(event.data));
  };

  closePopup() {
    this.store.dispatch<any>(
      this.commonActions.setInputData('insertCommentForObj', '')
    );
    super.closePopup();
    this.ngOnDestroy();
  }
}
