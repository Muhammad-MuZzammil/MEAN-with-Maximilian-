import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import notify from 'devextreme/ui/notify';

export function clearLookupData(name, map, isOnValueChange?) {
  let mapObject = map[name];
  let arrValues = this.store.getState().common.csAutoLookupData;
  let arr = arrValues.content;
  let controls = mapObject[0].split(',');
  let targetControls = mapObject[0].split(',');
  let sourceControls = mapObject[1].split(',');
  // debugger;
  let val = this[this.formName].controls[targetControls[1].trim()].value;

  let isValChange = false;

  if (isOnValueChange) {
    if (val && val.length > 0) {
      return;
    } else {
      isValChange = true;
    }
  }

  if (arr && val && !isValChange) {
    val = val.toLowerCase();
    let pickedOrNot = arr.filter(
      alias => alias[sourceControls[1].trim()].toLowerCase() == val
      // alias => alias[sourceControls[1].trim()].toLowerCase().includes(val)
    );

    if (pickedOrNot.length > 0 && val.length > 0) {
      // everything's fine. return no error. therefore it's null.
      this.autoLookupStatus = 'VALID';
    } else {
      //there's no matching selectboxvalue selected. so return match error.
      this.autoLookupStatus = 'INVALID';
      notify('Record not found.');
      for (let index = 0; index < sourceControls.length; index++) {
        const element = targetControls[index].trim();
        this[this.formName].controls[element].setValue('');
        // this.gDetailDS[element] = '';
      }
    }
  } else {
    let value = this[this.formName].controls[controls[1].trim()];
    if (name && value && (value.value === null || value.value === '')) {
      for (let index = 0; index < controls.length; index++) {
        const element = controls[index];
        if (this[this.formName].controls[controls[index].trim()])
          this[this.formName].controls[element.trim()].setValue('');
        this[this.detailName][element.trim()] = '';
      }
    }
  }
}

export function itemClick(event, name, map) {
  let mapObject = map[name];

  let controls = mapObject[0].split(',');
  let fields = mapObject[1].split(',');

  for (let index = 0; index < fields.length; index++) {
    const element = fields[index].trim();

    if (this[this.formName].controls[controls[index].trim()])
      this[this.formName].controls[controls[index].trim()].setValue(
        event.itemData[element.trim()]
      );
  }
  this.gDetailDS = this[this.formName].value;
  //commentRemoved(this.gDetailDS);
}
export function getlookupData(
  lookupUrlParam: any = {},
  event,
  store: NgRedux<any>,
  commonActions: CommonActions,
  additionalUrl?
) {
  store.dispatch<any>(
    commonActions.loadAutoLookup({
      filter: lookupUrlParam,
      lookupUrl: `/${lookupUrlParam.lookupUrl}`,
      ConditionObjUrl: additionalUrl
    })
  );
}
