import {
  Component,
  OnInit,
  Input,
  Output,
  EventEmitter,
  OnChanges,
  SimpleChanges
} from '@angular/core';
import { CommonActions } from 'app/appstore/common/common.actions';
import { NgRedux } from '@angular-redux/store';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'accordian-item',
  templateUrl: './accordian-item.component.html',
  styleUrls: ['./accordian-item.component.scss']
})
export class AccordianItemComponent implements OnInit, OnChanges {
  @Input() public title: string;
  @Input() public isHidden = true;
  @Input() public isWorkDone = false;
  @Input() public isClicked = true;

  @Input() public isExpand = false;
  @Input() public index;
  @Input() public grid: Object;
  @Input() public hide = false;
  // @Input() public hideAccordian=false;
  hideAccordianHtml = false;
  @Input() public childAccordian: number;

  public arrow: string;

  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions
  ) {}
  ngOnChanges(changes: SimpleChanges): void {
    // console.log("changes",changes)
  }
  getClass() {
    // console.log("Before hideAccordianHtml",this.hideAccordianHtml)
    this.hideAccordianHtml = this.store.getState().common.inputData.hideAccordianHtml; // assuming field fro sysparam
    //  console.log("Before hideAccordianHtml",this.hideAccordianHtml)
    this.hideAccordianHtml = true; // TO hide or show accordians in entire system
    if (!this.hideAccordianHtml) {
      document.getElementById('bubble_bar').setAttribute('display', 'none');
      this.isHidden = false;
      return false;
    } else {
      return true;
    }
  }

  ngOnInit() {}
  accordianClicked(event) {
    // debugger;
    this.arrow = 'clickAccordItem';
    let itemClicked = {
      arrow: 'clickAccordItem',
      index: this.index,
      title: this.title,
      isHidden: this.isHidden,
      grid: this.grid,
      isWorkDone: false,
      isClicked: true,
      isExpand: this.isExpand,
      childAccordian: this.childAccordian,
      hide: this.hide
    };

    this.store.dispatch(
      this.commonActions.emitAccordianItem('accordianItem', itemClicked)
    );
  }
}
