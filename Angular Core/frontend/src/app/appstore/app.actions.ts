import { Injectable } from '@angular/core';
import { ActionTypes } from './app.reducer';

@Injectable({
  providedIn: 'root'
})
export class AppActions {
  constructor() {}

  resetState() {
    return { type: ActionTypes.LOGOUT };
  }
}
