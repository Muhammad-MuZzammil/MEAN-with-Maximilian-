import { DocumentState } from './document.state';
// import { SubtabActions } from './subtab.actions';
import * as DocumentActions from './document.actions';

const initialState: DocumentState = {
  documentAddData: '',
  documentDownloadData: '',
  documentGridData: '',
  documentUpdateData: '',
  documentDeleteData: '',
  errormsg: ''
};

export const DocumentReducer = function(
  state: DocumentState = initialState,
  action: any
): DocumentState {
  switch (action.type) {
    case DocumentActions.RE_INITIALIZE:
      return initialState;
    case DocumentActions.ADD_DOCUMENT:
      return { ...state, documentAddData: action.payload };
    case DocumentActions.DOWNLOAD_DOCUMENT:
      return { ...state, documentDownloadData: action.payload };
    case DocumentActions.GRID_DOCUMENT:
      return { ...state, documentGridData: action.payload };
    case DocumentActions.UPDATE_DOCUMENT:
      return { ...state, documentUpdateData: action.payload };
    case DocumentActions.DELETE_DOCUMENT:
      return { ...state, documentUpdateData: action.payload };
    case DocumentActions.ERROR_MSG:
      return { ...state, errormsg: action.payload };

    default:
      return state;
  }
};
