import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  AfterViewInit,
  ViewChildren,
  QueryList
} from '@angular/core';
import { DetailComponent } from '../../CoreScripts/detail.component';
import { FileUpload } from './FileUpload';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import {
  FormBuilder,
  Validators,
  FormControl,
  FormGroup
} from '@angular/forms';
import { LookupComponent } from '../../CoreScripts/lookup.component';
import notify from 'devextreme/ui/notify';
import { DataService } from 'app/appstore/data.service';
import {
  HttpErrorResponse,
  HttpResponse,
  HttpParams
} from '@angular/common/http';
import { DocumentActions } from 'app/appstore/document/document.actions';
import { FormAndListComponent } from '../../CoreScripts/listAndForm';
import { SubtabActions } from 'app/appstore/subtab/subtab.actions';
import { CblimitinfoPriv } from 'app/modules/limits/component/cblimit/cblimitinfo';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import { AccordianItemComponent } from '../../accordian-item/accordian-item.component';

@Component({
  selector: 'corr-file-upload',
  templateUrl: './file-upload.component.html',
  styleUrls: ['./file-upload.component.scss']
})
export class FileUploadComponent extends FormAndListComponent<FileUpload>
  implements OnInit, AfterViewInit {
  @ViewChildren(AccordianItemComponent) accordians: QueryList<
    AccordianItemComponent
  >; //accordian variable
  selectindex = '0'; //accordian variable
  isHidden = true;
  isExpand = false;
  isMultiple = true;
  isCollapsible = true;

  @select(['document', 'documentGridData']) docGridData$;
  @select(['document', 'documentDownloadData']) docData$;
  @select(['common', 'csDetailData']) parentdetailDS$;
  @select(['common', 'submitStatus']) submitStatus$;
  gDetailDS = new Object() as FileUpload;
  // selectedFiles: FileList;
  downloadSubscriber;
  currentFile: File;
  gListDetailForm: FormGroup;
  selectForm: FormGroup;
  submitted = false;
  getfiles: any;
  newfile = true;
  // isShowDetailsFile = false;
  actionList: any;
  gActionList: any;
  isDealLock = false;
  submitStatusSubscriber: any;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public subtabActions: SubtabActions,
    public documentActions: DocumentActions,
    public componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public cblimitinfoPriv: CblimitinfoPriv,
    public activatedRoute: ActivatedRoute,
    private dataService: DataService,
    private formBuilder: FormBuilder
  ) {
    super(
      store,
      commonActions,
      subtabActions,
      componentFactoryResolver,
      router,
      activatedRoute,
      1023,
      cblimitinfoPriv
    );
    let transData = this.store.getState().transaction.inputData.TransactionData;
    if (transData && transData.isLockByOtherUser === 1) {
      this.isDealLock = true;
      this.gActionList = [
        { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) }
      ];
    }

    ////commentRemoved
    // this.parentdetailDS$.subscribe(data => {
    //   if (data !== null) {
    //     this.gDetailDS.linkedDealSysSeq = data.sysSeq;

    //     this.gDetailDS.linkedDealType = this.store.getState().common.inputData.dealType;
    //     this.gDetailDS.versionNo = this.store.getState().common.inputData.versionNo;
    //   }
    // });
    this.docGridData$.subscribe(data => {
      if (data !== null) {
        this.getfiles = data;
      }
    });
  }
  getActionList = (): any => {
    return [
      // { id: 0, val: 'Back' },
      // { id: 1, val: 'Upload New' },
      // { id: 2, val: 'Update' }
      { prvValue: -9999, action: this.corrLocalize(TaskConstant.BACK) },
      { prvValue: 10, action: this.corrLocalize(TaskConstant.Upload_New) },
      { prvValue: 20, action: this.corrLocalize(TaskConstant.UPDATE) }
    ];
  };
  // selectAction = e => {
  //   this.gDetailDS.actionSelect = e.itemData.id;
  //   if (e.itemData.id === 0) {
  //     this.store.dispatch<any>(this.commonActions.isNewRecord(true));
  //     this.showGrid();
  //     this.store.dispatch<any>(this.commonActions.isNewRecord(false));
  //     return;
  //   }
  //   if (e.itemData.id === 1) {
  //     this.newfile = true;
  //     this.gDetailDS.sysSeq = '';
  //     this.gDetailDS.fileDescription = '';
  //     this.gListDetailForm.controls['fileDescription'].setValue('');
  //   }
  //   if (e.itemData.id === 2) {
  //     this.updateFile();
  //   }
  //   this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  // };

  selectAction = e => {
    // this.gDetailDS.actionSelect = e.itemData.prvValue;
    if (
      e.itemData.prvValue === -9999 ||
      e.itemData.action === this.corrLocalize(TaskConstant.BACK)
    ) {
      this.store.dispatch<any>(this.commonActions.isNewRecord(true));
      this.showGrid();
      this.store.dispatch<any>(this.commonActions.isNewRecord(false));
      return;
    }
    if (
      e.itemData.prvValue === 10 ||
      e.itemData.action === this.corrLocalize(TaskConstant.Upload_New)
    ) {
      this.newfile = true;
      this.gDetailDS.sysSeq = '';
      this.gDetailDS.fileDescription = '';
      this.gListDetailForm.controls['fileDescription'].setValue('');
    }
    if (
      e.itemData.prvValue === 20 ||
      e.itemData.action === this.corrLocalize(TaskConstant.UPDATE)
    ) {
      this.updateFile();
    }
    this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
  };

  initializeForListDataSet = () => {
    // this.selectForm = this.formBuilder.group({
    //   actionSelect: [this.gDetailDS.actionSelect || 0]
    // });
    this.gListDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      linkedDealSysSeq: [this.gDetailDS.linkedDealSysSeq || ''],
      linkedDealType: [this.gDetailDS.linkedDealType || ''],
      fileName: [this.gDetailDS.fileName || ''],
      fileDescription: [
        this.gDetailDS.fileDescription || '',
        Validators.maxLength(1000)
      ],
      fileType: [this.gDetailDS.fileType || ''],
      fileSize: [this.gDetailDS.fileSize || ''],
      fileRaw: [this.gDetailDS.fileRaw || '', Validators.required],
      versionNo: [this.gDetailDS.versionNo || 0],
      fileNameDisplay: [this.gDetailDS.fileNameDisplay || '']
    });
  };
  ngOnInit() {
    let fromDist = this.store.getState().transaction.inputData.FromDist;
    let TransactionData;

    if (fromDist) {
      TransactionData = this.store.getState().transaction.inputData
        .TransactionDataDist;
      this.gDetailDS.linkedDealType = 'D';
    } else {
      TransactionData = this.store.getState().transaction.inputData
        .TransactionData;
      this.gDetailDS.linkedDealType = TransactionData.trxType;
    }

    this.gDetailDS.linkedDealSysSeq = TransactionData.sysSeq;
    this.gDetailDS.versionNo = TransactionData.versionNo;
    ////commentRemoved
    let dt = {
      show: false
    };
    this.store.dispatch<any>(
      this.commonActions.setInputData('PAYMENTDATA', dt)
    );

    this.actionList = this.getActionList();
    this.initializeForListDataSet();
    this.newfile = true;
    // this.parentdetailDS$.subscribe(data => {
    //   if (data !== null) {
    //     this.gDetailDS.linkedDealSysSeq = data.sysSeq;
    //   }
    // });
    this.store.dispatch<any>(
      this.documentActions.getAllFiles(this.gDetailDS.linkedDealSysSeq)
    );
  }
  ngOnDestroy() {
    if (this.downloadSubscriber) this.downloadSubscriber.unsubscribe();
    super.ngOnDestroy();
  }
  selectFile(event) {
    this.gListDetailForm.controls['fileNameDisplay'].setValue(
      event.target.files[0].name
    );
    // //commentRemoved(event);
    // //commentRemoved(event.target.files[0].name);
    this.currentFile = event.target.files[0];
  }

  updateFile() {
    if (this.gListDetailForm.controls['fileDescription'].invalid) {
      return;
    }
    this.gDetailDS.fileDescription = this.gListDetailForm.controls[
      'fileDescription'
    ].value;
    // this.gDetailDS.versionNo = this.store.getState().common.inputData.versionNo;
    this.store.dispatch<any>(
      this.documentActions.updateFile(
        this.gDetailDS,
        this.gDetailDS.linkedDealSysSeq,
        this.gDetailDS.linkedDealType,
        this.gDetailDS.versionNo
      )
    );
  }

  addFile() {
    if (this.gListDetailForm.invalid) {
      return;
    }
    this.gDetailDS = this.gListDetailForm.value;
    this.parentdetailDS$.subscribe(dataoriginal => {
      const data = dataoriginal[dataoriginal.length - 1];
      if (data) {
        this.gDetailDS.linkedDealSysSeq = data.sysSeq;
      }
    });
    this.gDetailDS.fileRaw = this.currentFile;
    this.gDetailDS.versionNo = this.store.getState().common.inputData.versionNo;
    this.store.dispatch<any>(
      this.documentActions.addFile(
        this.gDetailDS.linkedDealSysSeq,
        this.gDetailDS.linkedDealType,
        this.gDetailDS.fileDescription,
        this.gDetailDS.fileRaw,
        this.gDetailDS.versionNo
      )
    );
    this.gListDetailForm.controls['fileRaw'].setValue('');
    // this.gListDetailForm.controls['fileDescription'].setValue('');
  }

  getDetailsFile(e) {
    this.newfile = false;
    this.gListDetailForm.controls['fileName'].setValue(e.data.fileName);
    this.gListDetailForm.controls['fileDescription'].setValue(
      e.data.fileDescription
    );
    this.gDetailDS.sysSeq = e.data.sysSeq;
  }
  createNew() {
    this.newfile = true;
    this.gListDetailForm.controls['fileName'].setValue('');
    this.gListDetailForm.controls['fileNameDisplay'].setValue('');
    this.gListDetailForm.controls['fileDescription'].setValue('');
  }

  onRowRemoved(e) {
    this.gListDetailForm.controls['fileNameDisplay'].setValue('');
    this.gListDetailForm.controls['fileName'].setValue('');
    this.gListDetailForm.controls['fileDescription'].setValue('');
    this.gDetailDS.versionNo = this.store.getState().common.inputData.versionNo;
    this.store.dispatch<any>(
      this.documentActions.deleteFile(
        e.data.sysSeq,
        this.gDetailDS.linkedDealSysSeq,
        this.gDetailDS.linkedDealType,
        this.gDetailDS.versionNo
      )
    );
    this.newfile = true;
  }

  downloadFile() {
    this.store.dispatch<any>(
      this.documentActions.downloadFile(this.gDetailDS.sysSeq)
    );
    if (this.downloadSubscriber) {
    } else {
      this.downloadSubscriber = this.docData$.subscribe(data => {
        if (data) {
          let blob: any = new Blob([data.blob()], {
            type: 'text/json; charset=utf-8'
          });
          window.location.href = data.url;
        }
      });
      this.dataService.cleanDir('/cleanDir').subscribe(data => {});
    }
  }
}
