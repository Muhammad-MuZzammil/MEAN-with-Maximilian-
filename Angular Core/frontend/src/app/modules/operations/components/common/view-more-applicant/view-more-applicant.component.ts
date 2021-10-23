import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { Applicant } from 'app/modules/setup/components/applicant/applicant';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';

@Component({
  selector: 'corr-view-more-applicant',
  templateUrl: './view-more-applicant.component.html'
})
export class ViewMoreApplicantComponent extends LookupComponent<Applicant>
  implements OnInit {
  private showNA: string = 'N/A';
  detailData: any;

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
      'Applicant - More Detail'
    );

    this.dynamicLookupVisible = true;
    const sysSeq: number = this.store.getState().common.inputData
      .applicantSysSeq;

    this.dataService.getDetail('/applicant', sysSeq).subscribe(data => {
      this.detailData = data.corrdata;
      this.detailData.appType = data.corrdata.appType == 1 ? 'Global' : 'Local';
    });
  }
}
