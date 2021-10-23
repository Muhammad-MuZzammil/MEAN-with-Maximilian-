import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from '../../../../../appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from '../../../../common/services/dialog.service';
import { FormBuilder, Validators } from '@angular/forms';
import { Schedule } from '../schedule';
import { ComponentItem } from 'app/modules/common/components/Host/component-host-item';
import { ScheduleProcessLookupComponent } from '../schedule-process-lookup/schedule-process-lookup.component';
import { DatePipe } from '@angular/common';
import { TaskConstant } from '../../../../common/enums-constants/task-const.const';
import cronstrue from 'cronstrue';
@Component({
  selector: 'corr-schedule-detail',
  templateUrl: './schedule-detail.component.html'
})
export class ScheduleDetailComponent extends DetailComponent<Schedule>
  implements OnInit, OnDestroy {
  cronstrue = cronstrue;
  id: number;
  lookupControlsMAp = {};
  processTargetControls: any;
  processTargetFields: any;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    private datePipe: DatePipe,
    public route: ActivatedRoute,
    public dialogService: DialogService,
    private formBuilder: FormBuilder
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);
    this.gObjName = 'ProcessScheduler';
  }

  ngOnInit() {
    this.processTargetControls = 'processSysSeq,processCode,processName';
    this.processTargetFields = 'sysSeq,processCode,processName';
    this.lookupControlsMAp['processLookup'] = [
      this.processTargetControls,
      this.processTargetFields
    ];

    this.lookupComponents = [
      new ComponentItem('processLookup', ScheduleProcessLookupComponent, {
        lookupUrl: '/processschedule',
        targetControls: this.processTargetControls,
        targetFields: this.processTargetFields
      })
    ];

    this.getDetail();
    this.initializeDataSet();
    console.log(this.gDetailForm, 'this.gDetailForm');
    console.log(this.gDetailDS, 'this.gDetailDS');
    // console.log(cronstrue.toString('',{throwExceptionOnParseError:false}),"cronstrue")
  }
  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of CU object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      scheduleCode: [
        this.gDetailDS.scheduleCode || '',
        [
          Validators.required,
          Validators.pattern(this.regExpressions.alphaPattern),
          Validators.maxLength(16)
        ]
      ],
      scheduleName: [
        this.gDetailDS.scheduleName || '',
        [Validators.required, Validators.maxLength(35)]
      ],
      processSysSeq: [this.gDetailDS.processSysSeq || ''],
      processCode: [this.gDetailDS.processCode || '', Validators.required],
      processName: [this.gDetailDS.processName || '', Validators.required],
      cronExpression: [
        this.gDetailDS.cronExpression || '',
        [
          Validators.required,
          // Validators.pattern(this.regExpressions.cronRegularExpression)
          Validators.pattern(
            /^(((\*|(\d\d?))(\/\d\d?)?)|(\d\d?\-\d\d?))(,(((\*|(\d\d?))(\/\d\d?)?)|(\d\d?\-\d\d?)))*\s(((\*|(\d\d?))(\/\d\d?)?)|(\d\d?\-\d\d?))(,(((\*|(\d\d?))(\/\d\d?)?)|(\d\d?\-\d\d?)))*\s(((\*|(\d\d?))(\/\d\d?)?)|(\d\d?\-\d\d?))(,(((\*|(\d\d?))(\/\d\d?)?)|(\d\d?\-\d\d?)))*\s(\?|(((\*|(\d\d?L?))(\/\d\d?)?)|(\d\d?L?\-\d\d?L?)|L|(\d\d?W))(,(((\*|(\d\d?L?))(\/\d\d?)?)|(\d\d?L?\-\d\d?L?)|L|(\d\d?W)))*)\s(((\*|(\d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC))(\/\d\d?)?)|((\d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC)\-(\d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC)))(,(((\*|(\d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC))(\/\d\d?)?)|((\d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC)\-(\d|10|11|12|JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC))))*\s(((\*|([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?)(\/\d\d?)?)|(([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?\-([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?)|([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?#([1-5]))(,(((\*|([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?)(\/\d\d?)?)|(([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?\-([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?)|([0-7]|MON|TUE|WED|THU|FRI|SAT|SUN)L?#([1-5])))*$/
          )
        ]
      ],
      readableCron: [this.gDetailDS.readableCron || ''],
      nextExecution: [
        (this.gDetailDS.nextExecution =
          this.datePipe.transform(
            this.gDetailDS.nextExecution,
            'yyyy-MM-dd hh:mm:ss'
          ) || '')
      ],
      lastExecution: [
        (this.gDetailDS.lastExecution =
          this.datePipe.transform(
            this.gDetailDS.lastExecution,
            'yyyy-MM-dd hh:mm:ss'
          ) || '')
      ],
      isExecuting: [this.gDetailDS.isExecuting || 0],
      status: [this.gDetailDS.status || 10],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      versionNo: [this.gDetailDS.versionNo || ''],
      isManual: [this.gDetailDS.isManual || 0],
      isActionBased: [this.gDetailDS.isActionBased || 0],
      isQueued: [this.gDetailDS.isQueued || 0]
      // statusDescr: new FormControl({
      //   value: this.gDetailDS.statusDescr || '',
      //   disabled: true
      // })
    });
  };

  setIsExecution = e => {
    this.gDetailForm.controls['isExecuting'].setValue(e.value ? 1 : 0);
  };

  /** LE stands for Legal Entity */
  ShowLookupLegalEntity = (lookupId: string) => {
    /** setting the value to property of lookupArgs */
    this.store.getState().common.csLookupObject.lookupArgs = {
      searchedText: this.gDetailForm.controls['processCode'].value
    };

    /** calling the lookup with the given lookupArgs */
    this.ShowLookup(
      lookupId,
      this.store.getState().common.csLookupObject.lookupArgs
    );
  };
}
