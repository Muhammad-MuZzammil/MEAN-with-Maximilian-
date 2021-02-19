import { Component, OnInit, AfterViewInit, OnDestroy } from '@angular/core';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DataService } from 'app/appstore/data.service';
import notify from 'devextreme/ui/notify';
import { HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'corr-user-generated-reports',
  templateUrl: './user-generated-reports.component.html',
  styleUrls: ['./user-generated-reports.component.scss']
})
export class UserGeneratedReportsComponent extends CoreComponent
  implements OnInit, OnDestroy {
  @select(['userData', 'userDetailData']) userData$: any;

  usersysseq;

  gridDS;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public misService: DataService
  ) {
    super(store, router, activatedRoute, commonActions);

    this.userData$.subscribe(usrData => {
      this.usersysseq = usrData.sysSeq;
    });
  }

  ngOnInit() {
    let reportGridPram = {
      userSysSeq: this.usersysseq
    };

    this.store.dispatch<any>(
      this.commonActions.setInputData('reportGridPram', reportGridPram)
    );

    this.store.dispatch<any>(
      this.commonActions.setInputData('viewReportGridURL', '/report/grid')
    );

    this.generateReportCall();
  }

  ngOnDestroy() {}

  delete(e) {
    return this.misService.deleteData('/report/deleteFile', e.key).subscribe(
      (data: any) => {
        if (data.msg.includes('successfully')) {
          this.generateReportCall();
          notify(data.msg, 'success', 3000);
        }
      },
      (err: HttpErrorResponse) => {
        if (err.error instanceof Error) {
        } else {
          if (err.status === 401) {
            this.store.dispatch<any>(this.commonActions.unauthorizedAccess());
          }
          this.store.dispatch<any>(
            this.commonActions.errormsg(
              err.error.apierror !== undefined
                ? err.error.apierror.message
                : err.error.message
            )
          );

          notify(
            err.error.apierror !== undefined
              ? err.error.apierror.message
              : err.error.message
          );
        }
      }
    );
  }

  generateReportCall() {
    return this.misService
      .postWithOnlyParams(
        this.store.getState().common.inputData.viewReportGridURL,
        this.store.getState().common.inputData.reportGridPram
      )
      .subscribe(
        (data: any) => {
          this.gridDS = data.corrdata;
        },
        (err: HttpErrorResponse) => {
          if (err.error instanceof Error) {
          } else {
            if (err.status === 401) {
              this.store.dispatch<any>(this.commonActions.unauthorizedAccess());
            }
            this.store.dispatch<any>(
              this.commonActions.errormsg(
                err.error.apierror !== undefined
                  ? err.error.apierror.message
                  : err.error.message
              )
            );

            notify(
              err.error.apierror !== undefined
                ? err.error.apierror.message
                : err.error.message
            );
          }
        }
      );
  }

  downloadReport(e) {
    if (e.key.errDescr) {
      return;
    }
    return this.misService
      .downloadFile('/report/downloadfile', e.key.sysSeq)
      .subscribe(
        (data: any) => {
          if (data) {
            notify('Downloaded', 'success', 3000);

            let blob: any = new Blob([data.blob()], {
              type: 'text/json; charset=utf-8'
            });
            window.location.href = data.url;
          }
        },
        (err: HttpErrorResponse) => {
          if (err.error instanceof Error) {
          } else {
            if (err.status === 401) {
              this.store.dispatch<any>(this.commonActions.unauthorizedAccess());
            }
            this.store.dispatch<any>(
              this.commonActions.errormsg(
                err.error.apierror !== undefined
                  ? err.error.apierror.message
                  : err.error.message
              )
            );

            notify(
              err.error.apierror !== undefined
                ? err.error.apierror.message
                : err.error.message
            );
          }
        }
      );
  }
}
