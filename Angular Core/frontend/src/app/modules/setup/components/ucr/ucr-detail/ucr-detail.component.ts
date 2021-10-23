import {
  Component,
  OnInit,
  OnDestroy,
  ComponentFactoryResolver,
  ViewChild,
  Input,
  Output,
  EventEmitter,
  Inject
} from '@angular/core';
import { DetailComponent } from 'app/modules/common/components/CoreScripts/detail.component';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { Router, ActivatedRoute } from '@angular/router';
import { DialogService } from 'app/modules/common/services/dialog.service';
import { UCR } from '../ucr';
import { FormBuilder, Validators, FormControl } from '@angular/forms';
import { regExpressions } from 'app/modules/common/enums-constants/regular-expression.const';
import { DxDataGridComponent } from 'devextreme-angular';
import { TaskConstant } from 'app/modules/common/enums-constants/task-const.const';
import ArrayStore from 'devextreme/data/array_store';
import { observable, Observable, empty } from 'rxjs';
import notify from 'devextreme/ui/notify';

@Component({
  selector: 'corr-ucr-detail',
  templateUrl: './ucr-detail-rx.component.html',
  styleUrls: []
})
export class UCRDetailComponent extends DetailComponent<UCR>
  implements OnInit, OnDestroy {
  @ViewChild('dxDGAF') dataGridAF: DxDataGridComponent;
  id: number;
  source: any;
  //source = new Observable();
  // abc: UCR['UCRappForModelList'] = new Array();
  // xyz: UCRappForModel;
  //dummyset: this.gDetailDS.UCRappForModelList ;

  // objName: string;
  // objLookupName: string;
  textModeValue = 'ALPHA';
  /**The constructor is feature of Typescript class, which is called when class is instantiated. 
*Constructor is used to create new instance of a class. It can’t be used to decide 
*when Angular has finished the initialization of component. In Angular, constructor can be 
*used to initialize the fields and angular DI [Dependency Injection] looks for 
*constructor parameters to find providers and resolve dependencies and passes them as 
*constructor arguments.
* @param {store} store store holds the whole state tree of your application. 
* The only way to change the state inside it is to dispatch an action on it.
 * It's what you'll inject into your Angular application as a service

* @param {commonActions} commonActions are payloads of information that send data from your application to your store against any actions. 
* They are the only source to cache data / fetch in store. 

* @param {componentFactoryResolver} componentFactoryResolver simple registry that maps Components to generated
* ComponentFactory classes that can be used to create instances of components.

* @param {router} router is an optional service that presents a particular component view
* for a given URL. It is not part of the Angular core. It is in its own library package, 
* @angular/router

* @param {activatedRoute} activatedRoute carries the information about a route linked to a component 
* loaded into the Angular app template.
*
*@param {DialogService}The DialogService is an Angular service that provides API calls 
*which are used to create Dialog instances dynamically.
*This means that the service helps create Dialog instances from TypeScript based on user 
*interactions and without the need to define the component in a template.
*
*@param {FormBuilder} Creates an AbstractControl from a user-specified configuration.
*The FormBuilder provides syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. 
*It reduces the amount of boilerplate needed to build complex forms.
*
*Super
* @param {store}
*@param {commonActions} 
 * @param {activatedRoute} 
 * @param {router} 
 * @param {route} 
 */
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public dialogService: DialogService,
    private formBuilder: FormBuilder
  ) {
    super(store, commonActions, componentFactoryResolver, router, route);

    this.gObjName = 'Risk Rating (IG)';
    this.gDetailDS = this.gDetailDS === undefined ? {} : this.gDetailDS;
    //this.initializeDataSet();
  }

  /**The ngOnInit function is one of an Angular component's life-cycle methods.
   * Life cycle methods (or hooks) in Angular components allow you to run a piece of code at
   * different stages of the life of a component.
   * The ngOnInit method is called shortly after the component is created.
   * This method cantains some specific code of StandardRestriction-detail-component like initialize default variables,
   * lookup components, initialize reactive form dataset or fill detail etc.
   */

  ngOnInit() {
    // this.applicableForList = this.getApplicableForList();
    this.getDetail();
    //  this.source = this.gridUCRappForDS();

    this.initializeDataSet();
    this.source = this.gridUCRappForDS();
  }

  /**
   * In initializeDataSet() method user can create detail form using FormBuilder and construct a new FormGroup
   * instance. gDetailForm is a gernalized dataForm of StandardRestriction object detail component. The FormBuilder provides
   * syntactic sugar that shortens creating instances of a FormControl, FormGroup, or FormArray. It reduces the
   * amount of boilerplate needed to build complex forms
   */

  initializeDataSet = () => {
    this.gDetailForm = this.formBuilder.group({
      sysSeq: [this.gDetailDS.sysSeq || ''],
      ucrCode: [
        this.gDetailDS.ucrCode || '',
        [
          Validators.required,
          Validators.maxLength(4),
          Validators.pattern(regExpressions.alphaPattern)
        ]
      ],
      ucrDescr: [
        this.gDetailDS.ucrDescr || '',
        [Validators.required, Validators.maxLength(50)]
      ],

      status: [this.gDetailDS.status || ''],
      statusDescr: [this.gDetailDS.statusDescr || ''],
      // statusDescr: new FormControl({
      //   value: this.gDetailDS.statusDescr || '',
      //   disabled: true
      // }),
      versionNo: [this.gDetailDS.versionNo || 0],

      ucrMoodyRating: [
        this.gDetailDS.ucrMoodyRating || '',
        [
          Validators.maxLength(3),
          Validators.pattern(this.regExpressions.onlyDigits)
        ]
      ],
      ucrSpRating: [
        this.gDetailDS.ucrSpRating || '',
        [Validators.maxLength(3)]
      ],

      ucrAppForModelList: [this.gDetailDS.ucrAppForModelList || '']
      //   applicableForList: [this.getApplicableForList()]
    });
    if (this.gDetailDS.ucrAppForModelList != null) {
      for (var j in this.source) {
        // tslint:disable-next-line: forin
        for (var i in this.gDetailDS.ucrAppForModelList) {
          if (
            this.source[j].tblID == this.gDetailDS.ucrAppForModelList[i].tblID
          ) {
            //commentRemoved(this.source[j].tblID);
            this.source[j].isChecked = true;
          }
        }
      }
      this.source;
    } else {
      this.source = this.gridUCRappForDS();
    }
  };

  /**A create function is executed When perform create new action.
   * this function provide us to create the new record and initialized the dataset
   * with its default value based on privilege.
   */
  create = () => {
    this.store.dispatch<any>(this.commonActions.isNewRecord(true));
    // this.gIsNew = true;
    this.gDetailDS = {};
    this.initializeDataSet();
    this.source = this.gridUCRappForDS();
    // this.gDetailDS.rateUnit = 1;
  };

  /**
   * This method use to set default values in ucrAppForModelList
   */

  gridUCRappForDS = () => [
    {
      applicableForTableName: 'Applicant',
      isChecked: false,
      tblID: 470
    },
    {
      applicableForTableName: 'Beneficiary',
      isChecked: false,
      tblID: 290
    },
    {
      applicableForTableName: 'Counter Party',
      isChecked: false,
      tblID: 320
    },
    {
      applicableForTableName: 'Country',
      isChecked: false,
      tblID: 120
    }
  ];

  /** This method is use to checked all the fields in Applicable For grid
   * @param {e}
   */

  checkBoxforALL = e => {
    if (e.value === true) {
      // tslint:disable-next-line: forin
      for (var i in this.source) {
        this.source[i].isChecked = true;
      }
    }
    this.source;
    if (e.value === false) {
      // tslint:disable-next-line: forin
      for (var i in this.source) {
        this.source[i].isChecked = false;
      }
    }
    this.source;
    // tslint:disable-next-line: forin
    for (var i in this.source) {
      ////commentRemoved[i].isChecked);
    }
  };

  /** This method is use to checked the field when user click on row
   * @param {e}
   */

  setcheckbox = e => {
    //commentRemoved(e);

    switch (e.data.isChecked) {
      case true:
        this.source[e.rowIndex].isChecked = false;
        //commentRemoved(this.source[e.rowIndex].isChecked);
        break;
      case false:
        this.source[e.rowIndex].isChecked = true;
        //commentRemoved(this.source[e.rowIndex].isChecked);
        break;
    }
  };

  /**A onSubmit function that is executed After form submit event is occured.
   * check if the data is valid and perfomes desired event
   * @param {e}
   */

  onSubmit(e) {
    if (e !== undefined && e === 'save') {
      this.submitted = true;
      if (this.gDetailForm.invalid) {
        return;
      }
      this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
      this.gDetailDS = this.gDetailForm.value;
      this.dummysave();
      this.save();
      this.submitted = false;
      return;
    }
    switch (this.gActionSelected) {
      case this.corrLocalize(TaskConstant.SAVE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.dummysave();
        this.save();
        this.submitted = false;
        break;

      case this.corrLocalize(TaskConstant.UPDATE):
        this.submitted = true;
        if (this.gDetailForm.invalid) {
          return;
        }
        this.store.dispatch<any>(this.commonActions.setLoadVisible(true));
        this.gDetailDS = this.gDetailForm.value;
        this.dummysave();
        this.update();
        this.submitted = false;
        break;

      default:
        this.store.dispatch<any>(this.commonActions.setLoadVisible(false));
        this.goSelectedAction();
        break;
    }
  }

  /**This action is enable after performing Create New / Modify action.
   * this function provide to Save the record
   *
   */

  save = () => {
    if (this.gDetailDS.ucrAppForModelList.length > 0) {
      this.store.dispatch<any>(this.commonActions.addRecord(this.gDetailDS));
    } else {
      notify(
        'The Applicable for entities options need to be selected first for this record before it can be saved',
        'info',
        3000
      );
    }
  };
  /**This action is enable after performing  Modify / verified action.
   * this function provide  to Update the record
   */
  update = () => {
    if (this.gDetailDS.ucrAppForModelList.length > 0) {
      this.store.dispatch<any>(this.commonActions.updateRecord(this.gDetailDS));
    } else {
      notify(
        'The Applicable for entities options need to be selected first for this record before it can be update',
        'info',
        3000
      );
    }
  };

  /**
   * This method use to save default values in  ucrAppForModelList
   */
  dummysave = () => {
    this.gDetailDS.ucrAppForModelList = new Array();
    //  var n = 0;
    for (var i in this.source) {
      if (this.source[i].isChecked === true) {
        //  n++;

        this.gDetailDS.ucrAppForModelList.push({
          sysSeq: 0,
          tblID: this.source[i].tblID,
          ucrSysSeq: 0,
          isChecked: this.source[i].isChecked ? 1 : 0
        });

        //  this.abc.push({ sysSeq: 0, tblID: this.source[i].tblID, UCRsysSeq: 0, isChecked: this.source[i].isChecked});
      }
    }
    //commentRemoved(this.gDetailDS.ucrAppForModelList.length);

    //   this.gDetailDS.UCRappForModelList = this.abc;
  };
}
