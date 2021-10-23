import { Component, OnInit, OnDestroy, AfterViewInit } from '@angular/core';
import { CommonActions } from 'app/appstore/common/common.actions';
import { NgRedux } from '@angular-redux/store';
import { CoreComponent } from 'app/modules/common/components/CoreScripts/core.component';
import { Router, ActivatedRoute } from '@angular/router';
import { generate } from 'rxjs';
import { DataService } from 'app/appstore/data.service';
import notify from 'devextreme/ui/notify';
import { HttpErrorResponse } from '@angular/common/http';

@Component({
  selector: 'corr-generated-reports-grid',
  templateUrl: './generated-reports-grid.component.html',
  styleUrls: ['./generated-reports-grid.component.scss']
})
export class GeneratedReportsGridComponent extends CoreComponent
  implements OnInit, AfterViewInit, OnDestroy {
  GeneratedReportsGridVisible;
  inputLookupData$;

  lookupTitle;

  gLookupDS;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public router: Router,
    public activatedRoute: ActivatedRoute,
    public misService: DataService
  ) {
    super(store, router, activatedRoute, commonActions);

    this.OnInit();
  }

  ngOnInit() {
    this.lookupTitle = this.corrLocalize('viewGeneratedReports');
    this.store.dispatch<any>(this.commonActions.showLookup());

    this.inputLookupData$ = this.store.subscribe(() => {
      this.GeneratedReportsGridVisible = this.store.getState().common.isShowLookup;
    });

    this.store.dispatch<any>(
      this.commonActions.setInputData('viewReportGridURL', '/report/type/grid')
    );
  }

  ngAfterViewInit() {
    this.generateReportCall();
  }

  OnInit = () => {
    setTimeout(() => {
      this.ngOnInit();
    }, 0);
  };

  ngOnDestroy() {}

  closePopup() {
    this.store.dispatch<any>(this.commonActions.hideLookup());
  }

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
          this.gLookupDS = data.corrdata;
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
    console.log(e.key.sysSeq);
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
            console.log('aaaaa', data.url);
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
