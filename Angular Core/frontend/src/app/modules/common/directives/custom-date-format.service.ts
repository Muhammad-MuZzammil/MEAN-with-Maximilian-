import { Injectable, PipeTransform } from '@angular/core';
import { DatePipe } from '@angular/common';

@Injectable({
  providedIn: 'root'
})
export class CustomDateFormatService {
  constructor(public datePipe: DatePipe) {}
  jsDateFormat(value) {
    value = new Date(value).toLocaleDateString(navigator.language);
    return value;
  }
  customizeDateFormat(value, showDate?) {
    // this.datePipe = new DatePipe('en-US');
    // value = this.datePipe.transform(value, 'MM/dd/yyyy' + (showDate === true ? ', h:mm a' : '') );
    value = this.datePipe.transform(value, 'MM/dd/yyyy');
    // value = this.datePipe.transform(value, 'dd-MMM-yy');
    // value = this.datePipe.transform(value,'yyyy-MM-dd');

    return value;
  }

  customizedefaultFormat(value) {
    return (value = this.datePipe.transform(value, 'yyyy-MM-dd'));
  }

  dateTransformation(data) {
    // debugger
    console.log(data, 'data');

    for (let i = 0; i < data.length; i++) {
      const dataObj = data[i];
      for (const key in dataObj) {
        if (dataObj.hasOwnProperty(key)) {
          const dateField = dataObj[key];
          let v = parseInt(dateField);
          // let takeDateStr = key.substr(key.lastIndexOf(key[key.length-4]));

          // console.log(key,key.substr(0,4), 'dateField');
          if (
            dateField === null ||
            !isNaN(v) ||
            typeof dateField === 'object'
          ) {
            // console.log(dateField,"INT")
          } else {
            console.log('IF VALUE', parseInt(dateField), 'V', v);
            let u = dateField.split('-');
            if (
              u.length == 3 &&
              u[0].length == 3 &&
              u[1].length == 2 &&
              u[2].length == 4
            ) {
            } else {
              continue;
            }

            if (Date.parse(dateField) && dateField !== null) {
              let test = this.customizedefaultFormat(dateField);
              console.log('KEY', key, dateField, 'VAL', 'TEST', test);
              data[i][key] = test;
            }
          }
        }
      }
    }
    return data;
  }
}
