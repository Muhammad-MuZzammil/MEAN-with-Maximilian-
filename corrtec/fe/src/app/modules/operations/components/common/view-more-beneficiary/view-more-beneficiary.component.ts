import { Component, OnInit, ComponentFactoryResolver } from '@angular/core';
import { Beneficiary } from 'app/modules/setup/components/beneficiary/beneficiary';
import { LookupComponent } from 'app/modules/common/components/CoreScripts/lookup.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';

@Component({
  selector: 'corr-view-more-beneficiary',
  templateUrl: './view-more-beneficiary.component.html',
  styleUrls: ['./view-more-beneficiary.component.scss']
})
export class ViewMoreBeneficiaryComponent extends LookupComponent<Beneficiary>
  implements OnInit {
  private showNA: string = 'N/A';
  detailData: any = { comments: '' };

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
      'Beneficiary - More Detail'
    );

    this.dynamicLookupVisible = true;
    const sysSeq: number = this.store.getState().common.inputData
      .beneficiarySysSeq;

    this.dataService.getDetail('/beneficiary', sysSeq).subscribe(data => {
      this.detailData = data.corrdata;
      this.detailData.beneType =
        data.corrdata.beneType == 1 ? 'Global' : 'Local';
    });
  }
}
