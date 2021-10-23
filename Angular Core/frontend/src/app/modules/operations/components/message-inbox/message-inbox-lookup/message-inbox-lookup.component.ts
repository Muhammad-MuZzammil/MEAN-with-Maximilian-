import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { MessageInbox } from '../message-inbox';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { TransactionActions } from 'app/appstore/transaction/transaction.actions';
import { MenuActions } from 'app/appstore/menu/menu.actions';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';

@Component({
  selector: 'corr-message-inbox-lookup',
  templateUrl: './message-inbox-lookup.component.html',
  styleUrls: ['./message-inbox-lookup.component.scss']
})
export class MessageInboxLookupComponent extends LookupComponent<MessageInbox> {
  @select(['common', 'csChildDetailData']) childDetailDS$;
  messageDetail: any;
  dealSysSeq;
  messageData;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public menuActions: MenuActions,
    public transactionAction: TransactionActions
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'Message'
    );
  }

  showDetail(event) {
    // debugger

    this.store.dispatch<any>(
      this.commonActions.setInputData('actionUrl', this.messageData.actionUrl)
    );
    this.store.dispatch<any>(
      this.menuActions.setCurrentMenuSysSeq(this.messageData.id)
    );

    this.store.dispatch<any>(
      this.menuActions.setCurrentFldrKey(this.messageData.fldrKey)
    );
    this.store.dispatch<any>(
      this.menuActions.setCurrentFldrCode(this.messageData.fldrCod)
    );
    this.store.dispatch<any>(
      this.commonActions.setInputData('CurrentRoute', '')
    );
    this.store.dispatch(
      this.menuActions.setMenuModule(this.messageData.routerPath)
    );
    let msActionUrl = this.messageData.actionUrl.split('?');
    console.log(msActionUrl, 'msActionUrl');

    this.store.dispatch(this.menuActions.setMenuUrl(msActionUrl[0]));

    ////commentRemoved
    this.navigateDetail();
    // console.log(this.navigateDetail(),'DealSysSeq')
    setTimeout(() => {
      this.router.navigate(
        [
          AppLinks.BASE_APP_URL +
            this.messageData.routerPath +
            this.messageData.actionUrl +
            '/' +
            this.dealSysSeq
        ],
        { skipLocationChange: false }
      );
    }, 2000);
  }

  navigateDetail() {
    // debugger;
    // console.log(e.data.dealTypeSysSeq,'Deal Sys')

    switch (this.messageData.dealTypeSysSeq) {
      case 1:
        this.dealSysSeq = this.messageData.trxSysSeq;
        break;
      case 3:
        this.dealSysSeq = this.messageData.trxPbSysSeq;
        break;
      case 5:
        this.dealSysSeq = this.messageData.trxDistSeq;
        break;
      case 2:
        this.dealSysSeq = this.messageData.trxAmendSysSeq;
        break;
      case 4:
        this.dealSysSeq = this.messageData.trxPbAmendSysSeq;
        break;
      case 6:
        this.dealSysSeq = this.messageData.trxDistAmendSysSeq;
        break;
    }
    //  console.log(this.dealSysSeq,'Deal Sys')
    return this.dealSysSeq;
  }

  ngAfterViewInit(): void {
    this.childDetailDS$.subscribe(data => {
      //commentRemoved(data, 'dataaa');
      // console.log(data, 'dataaa')
      this.messageData = data;
      this.messageDetail = data.msgDetail;
    });
  }
}
