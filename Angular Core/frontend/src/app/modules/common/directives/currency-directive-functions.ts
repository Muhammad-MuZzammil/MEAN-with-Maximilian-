import { Injectable } from '@angular/core';
import { DecimalPipe } from '@angular/common';

import { CustomDateFormatService } from './custom-date-format.service';
// import { customDateFormat } from './custom-date-format.service';
@Injectable({
  providedIn: 'root'
})
// tslint:disable-next-line: component-class-suffix
export class CurrencyDirectiveFunctions {
  constructor(
    public decimalPipe: DecimalPipe,
    public customDateFormatService: CustomDateFormatService
  ) {}

  savePreviousValues(name, obj, form) {
    obj[name] = form.controls[name].value;
    console.log(form.controls[name].value, obj[name]);
    //let i = obj[name].indexOf(',')
    // if ((obj[name] + '').includes(',')) {
    //   let s = obj[name].split(String.fromCharCode(44));
    //   console.log(s,"Split k baad");
    //   if (s[s.length - 1].length >= 4)
    //     for (let index = 0; index < s.length - 1; index++) {
    //       s[index] += s[index + 1][0];
    //       s[index + 1] = s[index + 1].substr(1, s[index + 1].length);
    //     }
    //   console.log(s,"theek krny k baad");
    //   let t = s.join(',');

    //   obj[name] = t;
    // }
    ////commentRemoved(t,"TEST")
    let test = this.convertToSimpleValue(obj[name]);
    ////commentRemoved(test,"TEST")
    form.controls[name].setValue(test);
  }

  resetTheValues(obj, form) {
    for (const key in obj) {
      if (obj.hasOwnProperty(key)) {
        const element = obj[key];
        // //commentRemoved(element, 'TEST');
        form.controls[key].setValue(element);
        // //commentRemoved(form.controls[key].value, 'TEST');
      }
    }
    obj = {};
  }

  convertToSimpleValue(value) {
    let decimalSymbol = '.';
    let digitGroupingSymbol = ',';
    let a = '1000';
    let b = '0.11';
    digitGroupingSymbol = Number.parseFloat(a).toLocaleString()[1];
    decimalSymbol = Number.parseFloat(b).toLocaleString()[1];
    value = value + '';
    let simplValue = value;
    if (value.includes(','))
      simplValue = value.split(digitGroupingSymbol).join('');
    return simplValue === null ? 0 : simplValue;
  }

  localizeAmount(prevValue, precision) {
    if (prevValue || prevValue == 0) {
      let amountLocalize = AmountLocalize.bind(this);
      return amountLocalize(prevValue, precision);
    } else {
      return 0.0;
    }
  }

  localizePercenatge(prevValue, precision) {
    if (prevValue || prevValue == 0) {
      let amountLocalize = PercentageLocalize.bind(this);
      return amountLocalize(prevValue, precision);
    } else {
      return 0.0;
    }
  }
}

export function localizeData(data, map) {
  // debugger
  // data = this.customDateFormatService.dateTransformation(data);

  let localize = AmountLocalize.bind(this);

  for (const key in data) {
    if (data.hasOwnProperty(key)) {
      const element = data[key];
      for (const child in map) {
        if (element.hasOwnProperty(child)) {
          const columnValue = element[child];
          //  console.log(key, child, columnValue, map[child]);
          if (typeof columnValue == 'number') {
            let precision = map[child];
            data[key][child] = localize(columnValue, precision);
            // console.log(
            //   key,
            //   child,
            //   columnValue,
            //   map[child],
            //   'INSIDE IF',
            //   data[key][child]
            // );
          }
        }
      }
    }
  }
  return data;
}

export function localizeDetailData(data, map) {
  let localize = AmountLocalize.bind(this);

  for (const child in map) {
    if (data.hasOwnProperty(child)) {
      const columnValue = data[child];

      if (typeof columnValue == 'number') {
        let precision = map[child];
        data[child] = localize(columnValue, precision);
      }
    }
  }
  return data;
}

export function AmountLocalize(prevValue, precision) {
  if (prevValue == 0) {
    return this.decimalPipe.transform(prevValue, `1.${precision}-${precision}`);
  } else if (prevValue) {
  } else {
    return 0;
  }
  let decimalSymbol = '.';
  let digitGroupingSymbol = ',';
  let a = '1000';
  let b = '0.11';
  digitGroupingSymbol = Number.parseFloat(a).toLocaleString()[1];
  decimalSymbol = Number.parseFloat(b).toLocaleString()[1];
  // //commentRemoved(digitGroupingSymbol, decimalSymbol, '---->');
  prevValue = prevValue + '';
  let value = prevValue.includes(digitGroupingSymbol)
    ? prevValue.split(digitGroupingSymbol).join('')
    : prevValue;
  if (value) {
    value = this.decimalPipe.transform(value, `1.${precision}-${precision}`);
    if (value.includes('.')) {
      value = value.split('.');
      value[0] = value[0].split(',').join(digitGroupingSymbol);
      value = value.join(decimalSymbol);
    } else {
      value = value.split(',').join(digitGroupingSymbol);
    }
    // //commentRemoved(value);
    // setTimeout(() => {
    return value;
    // }, 1);
  }
}

export function PercentageLocalize(prevValue, precision) {
  if (prevValue == 0) {
    return this.decimalPipe.transform(prevValue, `1.${precision}-${precision}`);
  } else if (prevValue) {
  } else {
    return 0;
  }
  let decimalSymbol = '.';
  let digitGroupingSymbol = ',';
  let a = '1000';
  let b = '0.11';
  digitGroupingSymbol = Number.parseFloat(a).toLocaleString()[1];
  decimalSymbol = Number.parseFloat(b).toLocaleString()[1];
  // //commentRemoved(digitGroupingSymbol, decimalSymbol, '---->');
  prevValue = prevValue + '';
  let value = prevValue.includes(digitGroupingSymbol)
    ? prevValue.split(digitGroupingSymbol).join('')
    : prevValue;
  if (value) {
    value = this.decimalPipe.transform(value, `1.${precision}-${precision}`);
    if (value.includes('.')) {
      value = value.split('.');
      value[0] = value[0].split(',').join(digitGroupingSymbol);
      value = value.join(decimalSymbol);
    } else {
      value = value.split(',').join(digitGroupingSymbol);
    }
    // //commentRemoved(value);
    // setTimeout(() => {
    return value;
    // }, 1);
  }
}
