import {
  Component,
  OnInit,
  Input,
  AfterViewInit,
  ViewChild,
  QueryList,
  OnChanges,
  SimpleChanges,
  OnDestroy
} from '@angular/core';
import { select, NgRedux } from '@angular-redux/store';
import { AccordianItemComponent } from '../accordian-item/accordian-item.component';
import { store } from '@angular/core/src/render3';
import { DxDataGridComponent } from 'devextreme-angular';
import { filter } from 'rxjs/operators';
import { forEach } from '@angular/router/src/utils/collection';
import { CommonActions } from '../../../../appstore/common/common.actions';
import { ActivatedRoute } from '@angular/router';
import { ChangePasswordComponent } from 'app/modules/security/components/user/ChangePassword/change-password/change-password.component';

@Component({
  selector: 'app-accordion',
  templateUrl: './accordian.component.html',
  styleUrls: ['./accordian.component.scss']
})
export class AccordianComponent
  implements OnInit, OnDestroy, AfterViewInit, OnChanges {
  cards: any = [];
  filteredCards: any = [];
  accoridanLevel = -1;
  @Input() selectedIndex: string;
  @Input() multiple: boolean;
  @Input() collapsible: boolean;
  @Input() parentAccordian: number;
  @Input() accordianItemObj: any = [];
  @select(['common', 'getAccordianItem']) getAccordianItem$;
  @ViewChild(DxDataGridComponent) accordianItem2: DxDataGridComponent;
  fisrtTime = true;
  subscription: any;
  accordianArr: QueryList<AccordianItemComponent>;
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    public route: ActivatedRoute
  ) {
    this.accoridanLevel = this.store.getState().common.accordianLevel;

    this.initializeAccordian();
    // this.store.dispatch(this.commonActions.incrementLevel());
  }

  initializeAccordian() {
    // ;
    // save selectindex =0 in store  when initialize accordian
    let item: AccordianItemComponent = new Object() as AccordianItemComponent;
    item.arrow = 'createNew';
    item.index = '0';
    item.childAccordian = this.parentAccordian;
    console.log(this.parentAccordian, 'this.parentAccordian');
    // console.log('CORE COMPONENT ITEM CLICKED', item, arrow);

    item.isWorkDone = false;
    item.isClicked = true;

    this.store.dispatch(
      this.commonActions.emitAccordianItem('accordianItem', item)
    );
  }

  ngOnDestroy() {
    // this.store.dispatch(this.commonActions.decrementLevel());

    // let previousAccordionSelectedIndex = this.store.getState().common.inputData
    //   .accordionSelectedIndexStack;
    // if (previousAccordionSelectedIndex) {
    //   let getSelectedIndex = previousAccordionSelectedIndex.pop();

    //   this.store.dispatch(
    //     this.commonActions.setInputData(
    //       'accordionSelectedIndexStack',
    //       previousAccordionSelectedIndex
    //     )
    //   );
    //   this.store.dispatch(
    //     this.commonActions.setInputData('lastSelectedIndex', getSelectedIndex)
    //   );
    // }
    console.log('ngOnDestroy app-accordion');
    this.getAccordianItem$.unsubscribe();
    this.store.dispatch(
      this.commonActions.emitAccordianItem('accordianItem', {})
    );

    this.store.dispatch(
      this.commonActions.setInputData('Accordian#' + this.parentAccordian, [])
    );
    this.cards = [];
    this.filteredCards = [];

    this.accordianItemObj = [];

    // this.subscription.unsubscribe()
  }

  ngOnInit() {}
  ngOnChanges(change: SimpleChanges) {
    //

    console.log('ngOnChanges');
    console.log(change, 'change');

    // ;
    console.log(this.accordianItemObj, 'ngOnChanges accordianItemObj 2');

    // console.log(changes.accordianItemObj, 'changes');

    // setTimeout(function()  {
    let test = this.accordianItemObj;
    if (test == undefined || test.length <= 0) {
      //
      // this.selectedIndex = '0';
      return;
    }

    if (change.selectedIndex) {
      this.selectedIndex = change.selectedIndex.currentValue;
    }

    // Accordians Array
    if (this.accordianItemObj['_results'].length > 0) {
      this.accordianArr = this.accordianItemObj;
      // console.log('accordianArr', this.accordianArr);
      if (this.accordianArr) {
        // console.log(
        //   changes.accordianItemObj.currentValue['_results'],
        //   'changes'
        // );

        // let accordianArr1 = this.accordianArr['_results'].filter(function (x) {
        //   return x.childAccordian === this.parentAccordian.toString();
        // });
        let accordianArr1 = [];
        // this.accordianArr.
        // this.accordianArr['_results'].forEach(element => {
        //   if(element.childAccordian === this.parentAccordian.toString()){
        //     accordianArr1.push(element);
        //   }
        // });
        let accordianArr2 = this.accordianArr.toArray();
        // console.log('accordianArr2', accordianArr2);
        // let hasOpen = false;
        for (let p = 0; p < this.accordianArr['_results'].length; p++) {
          const element = this.accordianArr['_results'][p];
          if (element.childAccordian === this.parentAccordian.toString()) {
            accordianArr1.push(element);
          }
          // if(!element.isHidden){
          //   hasOpen = true;
          // }
        }

        // if(!hasOpen){
        //   this.selectedIndex = '0';
        // }

        // console.log('accordianArr1', accordianArr1);
        if (accordianArr1) {
          this.cards = accordianArr1;
          this.filteredCards = accordianArr1;
          //
          console.log('ngOnChanges this.cards', this.cards);
          this.store.dispatch(
            this.commonActions.setInputData(
              'Accordian#' + this.parentAccordian,
              this.cards
            )
          );
          // console.log('this.parentAccordian', this.parentAccordian);

          // console.log(this.accordianArr['_results']);
          // this.cards = accordianArr['_results'];
          // ;
          this.openInitialAccordian(this.cards, this.selectedIndex);
        }
      }
    }
    // }, 1000);
  }

  ngAfterViewInit() {
    this.subscription = this.getAccordianItem$.subscribe(
      function(data) {
        if (
          this.accoridanLevel !== this.store.getState().common.accordianLevel
        ) {
          return;
        }
        //
        // Single Accordian
        // console.log(data, 'data');

        let accordianItem = data.accordianItem;
        if (accordianItem) {
          if (accordianItem.childAccordian !== this.parentAccordian) {
            return;
          }
          let item = accordianItem;
          let currentIndex = 0;
          currentIndex = parseInt(item.index);

          console.log(item, 'Item');
          console.log(
            'ngAfterViewInit accordianItemObj',
            this.accordianItemObj
          );

          if (!this.accordianItemObj) {
            //

            this.cards = this.store.getState().common.inputData[
              'Accordian#' + this.parentAccordian
            ];
          }
          // ;
          if (
            this.accordianItemObj &&
            (this.cards === undefined ||
              this.cards.length <= 0 ||
              this.cards.length !== this.accordianItemObj.length)
          ) {
            // console.log(this.accordianItemObj,"this.accordianItemObj")

            // console.log(this.accordianItemObj.toArray(),"this.accordianItemObj.toArray()")
            this.cards =
              this.accordianItemObj.length > 0
                ? this.accordianItemObj.toArray()
                : this.accordianItemObj;
            // this.cards = this.accordianItemObj.toArray();
            console.log(this.cards, 'this.cards');
            this.filteredCards = this.cards.filter((thing, index, self) => {
              index === self.findIndex(t => t.index === thing.index);
            });

            console.log(this.cards, ' ngAfterViewInit cards');
            // ;
          }

          for (let card = 0; card < this.cards.length; card++) {
            this.cards[card].index = card.toString();
            // this.cards[card].title = card + " " + this.cards[card].title;
            if (this.cards[card].index === item.index) {
              currentIndex = card;
            }
          }

          let performOn = this.cards.filter(x => x.index == currentIndex);
          for (let m = 0; m < performOn.length; m++) {
            const cardElement = performOn[m];

            switch (item.arrow) {
              case 'createNew':
                this.accordianItemObj = this.store.getState().common.inputData.accordianItemObj;
                console.log(
                  this.accordianItemObj,
                  'accordianItemObj_+_+_+_+_+'
                );
                this.openInitialAccordian(this.cards, '0');
                break;

              case 'BubbleBarClick':
                // if(this.multiple && this.card[currentIndex].isHidden){
                //
                // }

                console.log('BubbleBarClick', this.cards);
                console.log('BubbleBarClick', item);
                for (
                  let bubbleIndex = 0;
                  bubbleIndex < this.cards.length;
                  bubbleIndex++
                ) {
                  this.cards[bubbleIndex].isHidden = true;
                  this.cards[bubbleIndex].isExpand = false;
                }
                this.cards[currentIndex].isHidden = false;
                this.cards[currentIndex].isExpand = true;

                let bubbleBarItemGrid: DxDataGridComponent = this.cards[
                  currentIndex
                ].grid;
                if (bubbleBarItemGrid && bubbleBarItemGrid.instance) {
                  bubbleBarItemGrid.instance.refresh();
                }

                this.selectedIndex = currentIndex.toString();
                break;

              case 'next':
                this.cards[currentIndex].isHidden = true;
                this.cards[currentIndex].isExpand = false;

                for (let z = currentIndex + 1; z < this.cards.length; z++) {
                  const element = this.cards[z];
                  if (element && element.hide === false) {
                    this.cards[z].isHidden = false;
                    this.cards[z].isExpand = true;

                    this.selectedIndex = z.toString();
                    let nextItemGrid: DxDataGridComponent = this.cards[z].grid;
                    if (nextItemGrid && nextItemGrid.instance) {
                      nextItemGrid.instance.refresh();
                    }
                    break;
                  }
                }

                break;
              case 'previous':
                this.cards[currentIndex].isHidden = true;
                this.cards[currentIndex].isExpand = false;
                for (let l = currentIndex - 1; l >= 0; l--) {
                  const element = this.cards[l];
                  if (element && element.hide === false) {
                    this.cards[l].isHidden = false;
                    this.cards[l].isExpand = true;
                    this.selectedIndex = l.toString();

                    let previousItemGrid: DxDataGridComponent = this.cards[l]
                      .grid;
                    if (previousItemGrid && previousItemGrid.instance) {
                      previousItemGrid.instance.refresh();
                    }
                    break;
                  }
                }

                break;
              case 'up':
                console.log(this.cards.length, 'this.cards.length');
                this.cards[this.cards.length - 1].isHidden = true;
                this.cards[this.cards.length - 1].isExpand = false;
                this.cards[0].isHidden = false;
                this.cards[0].isExpand = true;
                this.selectedIndex = (0).toString();

                break;
              case 'down':
                console.log(this.cards.length, 'this.cards.length');
                this.cards[0].isHidden = true;
                this.cards[0].isExpand = false;
                this.cards[this.cards.length - 1].isHidden = false;
                this.cards[this.cards.length - 1].isExpand = true;
                this.selectedIndex = (this.cards.length - 1).toString();

                break;
              case 'clickAccordItem':
                console.log(this.cards, 'this.cards');
                if (
                  (!this.cards[currentIndex].isWorkDone &&
                    this.cards[currentIndex].isClicked) ||
                  this.filteredCards.length === this.cards.length
                ) {
                  // console.log(this.selectedIndex, 'selectedIndex');
                  console.log(cardElement, 'clickAccordItem cards');
                  if (!this.collapsible && !cardElement.isHidden) {
                    let count = 0;
                    this.cards.forEach(element => {
                      if (!element.isHidden) {
                        count = count + 1;
                      }
                    });
                    if (count == 1) break;
                  }

                  if (this.selectedIndex == item.index && !this.multiple) {
                    if (this.collapsible) {
                      cardElement.isHidden = !cardElement.isHidden;
                      cardElement.isExpand = !cardElement.isExpand;
                      return;
                    }
                    return;
                  } else {
                    if (cardElement.isHidden && this.multiple) {
                      // ;
                    }

                    if (!cardElement.isHidden && this.multiple) {
                      // ;
                      cardElement.isHidden = true;
                      cardElement.isWorkDone = true;
                      cardElement.isClicked = false;

                      cardElement.isExpand = false;
                    } else {
                      if (!this.multiple) {
                        let ind = parseInt(this.selectedIndex);
                        this.cards[ind].isHidden = true;
                        this.cards[ind].isExpand = false;
                      }

                      cardElement.isHidden = false;
                      cardElement.isExpand = true;
                    }
                    debugger;
                    let previousItemGrid: DxDataGridComponent =
                      cardElement.grid;
                    if (previousItemGrid && previousItemGrid.instance) {
                      previousItemGrid.instance.refresh();
                    }
                    this.selectedIndex = item.index;
                  }
                  break;
                } else {
                  this.cards[currentIndex].isWorkDone = false;
                  this.cards[currentIndex].isClicked = true;

                  return;
                }
            }
          }
        }
      }.bind(this)
    );
  }
  openInitialAccordian(cardsArr?, selectedIndex?) {
    // ;

    let FromDistForAccordion = this.store.getState().transaction.inputData
      .FromDistForAccordian;
    if (
      selectedIndex > 0 &&
      FromDistForAccordion == false &&
      selectedIndex !== this.store.getState().common.inputData.lastSelectedIndex
    ) {
      return;
    }
    // ;
    for (let initialIndex = 0; initialIndex < cardsArr.length; initialIndex++) {
      cardsArr[initialIndex].isHidden = true;
      cardsArr[initialIndex].isExpand = false;
    }
    // ;
    if (
      cardsArr &&
      cardsArr.length !== 0 &&
      selectedIndex &&
      selectedIndex != -1
    ) {
      let selectedIndexInt = parseInt(selectedIndex);
      cardsArr[selectedIndexInt].isHidden = false;
      cardsArr[selectedIndexInt].isExpand = true;
    } else if (cardsArr.length !== 0 && selectedIndex != -1) {
      cardsArr[0].isHidden = false;
      cardsArr[0].isExpand = true;
    } else if (cardsArr && cardsArr.length !== 0 && selectedIndex == -1) {
      cardsArr[0].isHidden = true;
      cardsArr[0].isExpand = false;
    }

    // this.cards[this.selectedIndex].isHidden = false;
    // this.cards[this.selectedIndex].isExpand = true;
  }
}
