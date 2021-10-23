import { Directive } from '@angular/core';
import { DatePipe } from '@angular/common';

@Directive({
  selector: '[corrCustomDateFormat]'
})
export class CustomDateFormatDirective {
  constructor(public datePipe: DatePipe) {}
  customDateFormat(value) {
    //  this.datePipe = new DatePipe('en-US');
    value = this.datePipe.transform(value, 'yyyy-MM-dd');
    return value;
  }
}
