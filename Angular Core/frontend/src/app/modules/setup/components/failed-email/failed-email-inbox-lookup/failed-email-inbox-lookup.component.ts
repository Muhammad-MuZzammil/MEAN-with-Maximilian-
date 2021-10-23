import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { FailedEmailInbox } from '../failed-email-inbox';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'corr-failed-email-inbox-lookup',
  templateUrl: './failed-email-inbox-lookup.component.html',
  styleUrls: ['./failed-email-inbox-lookup.component.scss']
})
export class FailedEmailInboxLookupComponent extends LookupComponent<
  FailedEmailInbox
> {
  @select(['common', 'csChildDetailData']) childDetailDS$;
  errorDetail: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute
  ) {
    super(
      store,
      commonActions,
      componentFactoryResolver,
      router,
      route,
      'FailedEmailInbox'
    );
  }

  ngAfterViewInit(): void {
    this.childDetailDS$.subscribe(data => {
      //commentRemoved(data, 'dataaa');
      this.errorDetail = data.smtpErrorMsg;
    });
  }
}
