import {
  Directive,
  ElementRef,
  SimpleChanges,
  Input,
  HostListener,
  OnChanges,
  ChangeDetectorRef,
  OnInit,
  SimpleChange
} from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { CurrencyDirectiveFunctions } from './currency-directive-functions';

@Directive({
  selector: '[corrCurrencyAmountDirective]',
  providers: [DecimalPipe]
})
export class CurrencyDirectivePipe implements OnChanges, OnInit {
  ngOnInit(): void {
    //////commentRemoved>', this.precision);
    // this.isAllowNegNos = false;
    // ////commentRemoved>', this.inputValue);
    if (this.isReadOnlyValue) {
    } //commentRemoved(true);
    else this.isReadOnlyValue = false;
  }

  element: ElementRef;
  prevValue = 0;
  cd: ChangeDetectorRef;
  decimalPipe: DecimalPipe;
  currencyDirectiveFunctions: CurrencyDirectiveFunctions;
  constructor(
    Element: ElementRef,
    decimalPipe: DecimalPipe,
    currencyDirectiveFunctions: CurrencyDirectiveFunctions,
    cd: ChangeDetectorRef
  ) {
    this.element = Element;
    Element.nativeElement.maxLength = '22';
    this.decimalPipe = decimalPipe;
    this.cd = cd;
    this.currencyDirectiveFunctions = currencyDirectiveFunctions;
    //  this.cd.detach();
  }

  //    onInputChange(event){
  //     ////commentRemoved
  // }

  @HostListener('focusout', ['$event'])
  onFocusOut(event) {
    console.log('FOCUS');
    if (event.target.value) {
      this.isPristine = true;
      let value = event.target.value;
      value = this.currencyDirectiveFunctions.localizeAmount(
        value,
        this.precision
      );
      this.element.nativeElement.value = value;
    }
  }

  @HostListener('focus', ['$event'])
  onFocus(event) {
    console.log('FOCUS');
    if (event.target.value) {
      this.isPristine = true;
      let value = event.target.value;
      value = this.currencyDirectiveFunctions.convertToSimpleValue(value);
      this.element.nativeElement.value = value;
    }
  }

  @HostListener('change', ['$event'])
  inputCompleted(event) {
    if (event.target.value) {
      if (event.target.ariaLabel) {
        return;
      }
      // ////commentRemoved
      // //commentRemoved(event.target.value);
      let decimalSymbol = '.';
      let digitGroupingSymbol = ',';
      let a = '1000';
      let b = '0.11';
      digitGroupingSymbol = Number.parseFloat(a).toLocaleString()[1];
      decimalSymbol = Number.parseFloat(b).toLocaleString()[1];
      // //commentRemoved(digitGroupingSymbol, decimalSymbol, '---->');
      let value: any;
      value = event.target.value + '';

      value = value.includes(digitGroupingSymbol)
        ? value.split(digitGroupingSymbol).join('')
        : value;

      try {
        value = this.decimalPipe.transform(
          value,
          `1.${this.precision}-${this.precision}`
        );
      } catch (err) {
        this.tests(0);
        return;
      }
      if (value.includes('.')) {
        value = value.split('.');
        value[0] = value[0].split(',').join(digitGroupingSymbol);
        value = value.join(decimalSymbol);
      } else {
        value = value.split(',').join(digitGroupingSymbol);
      }

      this.element.nativeElement.value = value;
    }
  }

  @HostListener('input', ['$event'])
  inputChanged(event) {
    this.isPristine = true;
    console.log('CHANGED');

    //   this.isPristine = true;
    //   // this.element.nativeElement.ref.reattach();

    //   // //commentRemoved(event.target.value);
    //   let decimalSymbol = '.';
    //   let digitGroupingSymbol = ',';
    //   let a = '1000';
    //   let b = '0.11';
    //   digitGroupingSymbol = Number.parseFloat(a).toLocaleString()[1];
    //   decimalSymbol = Number.parseFloat(b).toLocaleString()[1];
    //   // //commentRemoved(digitGroupingSymbol, decimalSymbol, '---->');

    //   let value = event.target.value;
    //   value = value.split(digitGroupingSymbol).join('');

    //   let lastIndexValue = value[value.length - 1];
    //   if (lastIndexValue == decimalSymbol) {
    //     if (value.substr(0, value.length - 1).includes(decimalSymbol)) {
    //       value = value.substr(0, value.length - 1);
    //       // //commentRemoved(value);
    //       value = this.decimalPipe.transform(value, `1.0-${this.precision}`);

    //       this.element.nativeElement.value = value;
    //     }

    //     ////commentRemoved(value.substr(0,value.length-1));

    //     return;
    //   }
    //   value = value.replace(decimalSymbol, '.');
    //   let isNumber = /^\d+$/.test(value.replace('.', ''));
    //   // //commentRemoved(isNumber, 'Number', value);
    //   if (!isNumber) {
    //     // //commentRemoved(isNumber, 'Number');

    //     this.element.nativeElement.value = this.prevValue;
    //     return;
    //   }
    //   value = this.decimalPipe.transform(value, `1.0-${this.precision}`);
    //   if (value.toString().includes('.')) {
    //     value = value.split(',').join(digitGroupingSymbol);
    //     let lastIndex = value.lastIndexOf('.');
    //     value =
    //       value.substr(0, lastIndex) +
    //       decimalSymbol +
    //       value.substr(lastIndex + 1);
    //   } else value = value.split(',').join(digitGroupingSymbol);

    //   // //commentRemoved(value);

    //   this.element.nativeElement.value = value;
    //   this.prevValue = value;
    // } else {
    //   this.element.nativeElement.value = '';
    // }
  }
  array: any = [];
  // ngOnChanges(changes: SimpleChanges) {
  //   // //commentRemoved(changes, 'Changes');

  //   // ////commentRemoved
  //   let changed = changes.inputValue;

  //   // if (changed) {
  //   //   //commentRemoved(changed, changed.previousValue);
  //   // }

  //   if (changed) {
  //     // setTimeout(() => {
  //     // ////commentRemoved>', 'input changed', changes.inputValue);

  //     let pr = changes.inputValue.previousValue;
  //     let cr = changes.inputValue.currentValue;

  //     if (cr || cr == 0) {
  //       let decimalSymbol = '.';
  //       let digitGroupingSymbol = ',';
  //       let a = '1000';
  //       let b = '0.11';
  //       digitGroupingSymbol = Number.parseFloat(a).toLocaleString()[1];
  //       decimalSymbol = Number.parseFloat(b).toLocaleString()[1];

  //       if (this.isPristine) {
  //         this.isPristine = false;
  //         return;
  //       }
  //       if (typeof cr == 'object') {
  //         for (let index = 0; index < cr.length; index++) {
  //           const element = cr[index];
  //           this.name.forEach(name => {
  //             let value: any;
  //             if (element[name]) {
  //             } else {
  //               element[name] = '0';
  //             }
  //             value = element[name] + '';

  //             value = value.includes(digitGroupingSymbol)
  //               ? value.split(digitGroupingSymbol).join('')
  //               : element[name];
  //             value = this.decimalPipe.transform(
  //               value,
  //               `1.${this.precision}-${this.precision}`
  //             );
  //             if (value.includes('.')) {
  //               value = value.split('.');
  //               value[0] = value[0].split(',').join(digitGroupingSymbol);
  //               value = value.join(decimalSymbol);
  //             } else {
  //               value = value.split(',').join(digitGroupingSymbol);
  //             }

  //             this.inputValue[index][name] = value;
  //           });
  //         }
  //         return;
  //       }

  //       let value = cr.includes(digitGroupingSymbol)
  //         ? cr.split(digitGroupingSymbol).join('')
  //         : cr;
  //       if (value) {
  //         if (value == 'NaN') {
  //           this.tests(0);
  //           return;
  //         }
  //         value = this.decimalPipe.transform(
  //           value,
  //           `1.${this.precision}-${this.precision}`
  //         );
  //         if (value.includes('.')) {
  //           value = value.split('.');
  //           value[0] = value[0].split(',').join(digitGroupingSymbol);
  //           value = value.join(decimalSymbol);
  //         } else {
  //           value = value.split(',').join(digitGroupingSymbol);
  //         }

  //         this.tests(value);
  //       }
  //       return;
  //     }
  //     // }, 0);
  //   }
  // }

  ngOnChanges(changes: SimpleChanges) {
    console.log('CHANGES');

    let changed = changes.inputValue;

    // if (changed) {
    //   //commentRemoved(changed, changed.previousValue);
    // }

    if (changed) {
      // setTimeout(() => {
      // ////commentRemoved>', 'input changed', changes.inputValue);

      let pr = changes.inputValue.previousValue;
      let cr = changes.inputValue.currentValue;

      // ////commentRemoved
      // //commentRemoved(event.target.value);
      let decimalSymbol = '.';
      let digitGroupingSymbol = ',';
      let a = '1000';
      let b = '0.11';
      digitGroupingSymbol = Number.parseFloat(a).toLocaleString()[1];
      decimalSymbol = Number.parseFloat(b).toLocaleString()[1];
      // //commentRemoved(digitGroupingSymbol, decimalSymbol, '---->');
      let value: any;
      value = cr + '';

      value = value.includes(digitGroupingSymbol)
        ? value.split(digitGroupingSymbol).join('')
        : value;
      // debugger;
      if (!this.isAllowNegNos && value.includes('-')) {
        this.tests(0);
        return;
      } else if (this.isAllowNegNos && value == '-') {
        return;
      }
      try {
        value = this.decimalPipe.transform(
          value,
          `1.${this.precision}-${this.precision}`
        );
      } catch (err) {
        this.tests(pr);
        return;
      }
    }
  }

  tests(value) {
    setTimeout(() => {
      this.element.nativeElement.value = value;
    }, 1);
  }

  public isPristine: boolean;
  @Input() public isAllowNegNos: boolean;
  @Input() public name: any;
  @Input() public precision: any;
  @Input() public inputValue: any;
  @Input() public isReadOnlyValue: boolean;
}
