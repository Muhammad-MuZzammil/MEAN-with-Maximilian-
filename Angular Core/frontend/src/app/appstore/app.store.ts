import { InjectionToken } from '@angular/core';
import {
  createStore,
  Store,
  compose,
  StoreEnhancer,
  applyMiddleware
} from 'redux';

import { default as reducer } from './app.reducer';
import { AppStateRedux } from './app.state';

import thunk from 'redux-thunk';

export const AppStore = new InjectionToken('App.store');

// const devtools: StoreEnhancer<AppStateRedux> = window['devToolsExtension']
//   ? window['devToolsExtension']()
//   : f => f;

// Redux ecosystem middleware.
// const middleware = [thunk];

export function createAppStore(): Store<AppStateRedux> {
  // return createStore<AppStateRedux, null, null, null>(reducer, compose( applyMiddleware(...middleware), devtools));
  return createStore<AppStateRedux, null, null, null>(reducer);
}

export const appStoreProviders = [
  { provide: AppStore, useFactory: createAppStore }
];
