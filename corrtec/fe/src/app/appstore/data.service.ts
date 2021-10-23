import { Injectable, Inject, LOCALE_ID } from '@angular/core';
import {
  HttpClient,
  HttpHeaders,
  HttpParams,
  HttpRequest
} from '@angular/common/http';
import { Http, ResponseContentType } from '@angular/http';
import { ContentType } from '@angular/http/src/enums';

import { Observable } from 'rxjs';

import {
  ActionEnums,
  GridEnums
} from 'app/modules/common/enums-constants/detail-enums.enum';
import { AppLinks } from 'app/modules/common/enums-constants/app-links.const';
import { FileUpload } from 'app/modules/common/components/CustomControls/file-upload/FileUpload';

import { locale } from 'devextreme/localization';

const baseUrl = AppLinks.BASE_API_URL;
const lang = 'en';
const _headers = new HttpHeaders({
  'Content-Type': 'application/json; charset=UTF-8',
  locale: lang
});

@Injectable({
  providedIn: 'root'
})
export class DataService {
  constructor(private httpclient: HttpClient, private http: Http) {}

  /*************************** HTTP CALL FOR MENU *******************************************/
  fetchMenu(): Observable<any> {
    return this.httpclient.get(baseUrl + AppLinks.MENU_URL, {
      headers: _headers
    });
  }

  postWithOnlyParams(actionUrl: any, _params: any): Observable<any> {
    // debugger;
    return this.httpclient.post(baseUrl + actionUrl, _params, {
      headers: _headers,
      params: _params
    });
  }

  /*************************** HTTP CALL FOR GENERAL PURPOSE ********************************/
  post(actionUrl: any, params: any): Observable<any> {
    return this.httpclient.post(baseUrl + actionUrl, params, {
      headers: _headers
    });
  }

  postWithParams(actionUrl: any, data: any, params: any): Observable<any> {
    return this.httpclient.post(baseUrl + actionUrl, data, {
      headers: _headers,
      params: params
    });
  }

  /*************************** HTTP CALL FOR CORRRISK OBJECT ********************************/

  // getPinValidationResponse(actionUrl: string, objModel): Observable<any> {
  //   return this.httpclient.get(baseUrl + actionUrl + objModel, {
  //     headers: _headers
  //   });

  getPinValidationResponse(actionUrl: string, objModel1: any): Observable<any> {
    return this.httpclient.put(baseUrl + actionUrl + '/', objModel1, {
      headers: _headers
    });
  }
  getLookup(
    actionUrl: string,
    _params: any,
    lookupParams,
    additionalUrl: string,
    commentUrl: string
  ): Observable<any> {
    console.log('Gett Lookup');
    let currentUrl = baseUrl + actionUrl + ActionEnums.LOOKUP;
    if (additionalUrl !== undefined) {
      currentUrl = baseUrl + actionUrl + additionalUrl;
    }

    if (commentUrl !== undefined) {
      currentUrl = baseUrl + commentUrl;
    }
    return this.httpclient.post(
      currentUrl,
      { ..._params, ...lookupParams },
      {
        headers: _headers
      }
    );
  }

  getLookupGrid(
    actionUrl: string,
    additionalUrl: string,
    _params: any,
    ConditionObjUrl: string,
    commentUrl: string
  ): Observable<any> {
    console.log('Gett Lookup Grid');
    let currentUrl = baseUrl + actionUrl + ActionEnums.LOOKUP;
    if (additionalUrl !== undefined) {
      currentUrl = baseUrl + actionUrl + additionalUrl;
    }
    if (ConditionObjUrl !== undefined) {
      currentUrl = baseUrl + ConditionObjUrl + ActionEnums.LOOKUP;
    }
    if (commentUrl !== undefined) {
      currentUrl = baseUrl + commentUrl;
    }
    // alert(baseUrl + actionUrl + ActionEnums.LOOKUP);
    return this.httpclient.post(currentUrl, _params, { headers: _headers });
  }

  getLookupGridForOperation(
    actionUrl: string,
    additionalUrl: string,
    _params: any,
    ConditionObjUrl: string,
    commentUrl: string
  ): Observable<any> {
    console.log('Gett Lookup Grid');
    let currentUrl = baseUrl + actionUrl + ActionEnums.LOOKUPOPERATION;
    if (additionalUrl !== undefined) {
      currentUrl = baseUrl + actionUrl + additionalUrl;
    }
    if (ConditionObjUrl !== undefined) {
      currentUrl = baseUrl + ConditionObjUrl + ActionEnums.LOOKUPOPERATION;
    }
    if (commentUrl !== undefined) {
      currentUrl = baseUrl + commentUrl;
    }
    // alert(baseUrl + actionUrl + ActionEnums.LOOKUP);
    return this.httpclient.post(currentUrl, _params, { headers: _headers });
  }

  getAll(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.GET,
      _params,
      { headers: _headers }
    );
  }

  getList(actionUrl: string): Observable<any> {
    return this.httpclient.get(baseUrl + actionUrl, { headers: _headers });
  }

  getNextLimitHirarchy(sysSeq: number): Observable<any> {
    // ActionEnums.DETAIL +

    return this.httpclient.get(
      baseUrl + '/limithierarchy/' + sysSeq + '/getchild',
      {
        headers: _headers
      }
    );
  }
  getGrid(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.GRID,
      _params,
      { headers: _headers }
    );
  }

  getBidLookupValidations(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + '/bidlookupvalidationchecks',
      _params,
      { headers: _headers }
    );
  }

  getDetail(actionUrl: string, sysSeq: number): Observable<any> {
    // ActionEnums.DETAIL +
    return this.httpclient.get(baseUrl + actionUrl + '/' + sysSeq, {
      headers: _headers
    });
  }
  getTransDetailLookup(actionUrl: string, sysSeq: number): Observable<any> {
    // ActionEnums.DETAIL +
    return this.httpclient.get(baseUrl + actionUrl + '/' + sysSeq, {
      headers: _headers
    });
  }

  getDistUWGrid(actionUrl: string, model): Observable<any> {
    // ActionEnums.DETAIL +
    return this.httpclient.post(baseUrl + actionUrl, model, {
      headers: _headers
    });
  }

  getCommentDetail(actionUrl: string): Observable<any> {
    // ActionEnums.DETAIL +
    return this.httpclient.get(baseUrl + actionUrl, {
      headers: _headers
    });
  }

  getPaymentEffectLookup(actionUrl: string, pymntSysSeq): Observable<any> {
    console.log('GET REQUEST');
    return this.httpclient.get(baseUrl + actionUrl + '/' + pymntSysSeq, {
      headers: _headers
    });
  }

  getCpViewMoreDetail(
    actionUrl: string,
    sysSeq: number,
    branchSysSeq: number
  ): Observable<any> {
    // ActionEnums.DETAIL +
    return this.httpclient.get(
      baseUrl + actionUrl + '/' + sysSeq + '/' + branchSysSeq,
      {
        headers: _headers
      }
    );
  }

  getCollateralAndGuarantorAmount(
    actionUrl: string,
    sysSeq: number
  ): Observable<any> {
    // ActionEnums.DETAIL +
    return this.httpclient.get(
      baseUrl + actionUrl + '/' + sysSeq + '/fetchamountsforvalidations',
      {
        headers: _headers
      }
    );
  }

  getGridDetail(actionUrl: string, sysSeq: number): Observable<any> {
    // ActionEnums.DETAIL +
    return this.httpclient.get(
      baseUrl + actionUrl + '/' + sysSeq + ActionEnums.GRID,
      {
        headers: _headers
      }
    );
  }

  getDealExposureGrid(actionUrl: string, sysSeq: number): Observable<any> {
    // //commentRemoved(
    //   baseUrl + actionUrl + '/' + sysSeq + GridEnums.EXPOSURE,
    //   'Distribution'
    // );
    return this.httpclient.get(
      baseUrl + actionUrl + '/' + sysSeq + GridEnums.EXPOSURE,
      {
        headers: _headers
      }
    );
  }

  getAmndDealExposureGrid(actionUrl: string, sysSeq: number): Observable<any> {
    // debugger
    // //commentRemoved(
    //   baseUrl + actionUrl + '/' + sysSeq + GridEnums.EXPOSURE,
    //   'Distribution'
    // );
    return this.httpclient.get(
      baseUrl + actionUrl + '/' + sysSeq + GridEnums.EXPOSURE,
      {
        headers: _headers
      }
    );
  }

  getDetailScreenCounts(actionUrl: string, sysSeq: number): Observable<any> {
    return this.httpclient.get(
      baseUrl + actionUrl + '/' + sysSeq + '/childcountdetails',
      {
        headers: _headers
      }
    );
  }

  getDistExposureGrid(
    actionUrl: string,
    sysSeq: number,
    cpSysSeq: number
  ): Observable<any> {
    // debugger;
    // //commentRemoved(
    //   baseUrl + actionUrl + '/' + sysSeq + GridEnums.EXPOSURE,
    //   'Distribution'
    // );
    //ssk change api in case of UnderWriter and send UwSysSeq 26092020
    return this.httpclient.get(
      baseUrl + actionUrl + '/' + sysSeq + '/' + cpSysSeq + GridEnums.EXPOSURE,
      {
        headers: _headers
      }
    );
  }

  getApprovalDetail(actionUrl: string, sysSeq: number): Observable<any> {
    return this.httpclient.get(baseUrl + actionUrl + '/' + sysSeq, {
      headers: _headers
    });
  }

  getuserDetail(actionUrl: string): Observable<any> {
    // ActionEnums.DETAIL +
    return this.httpclient.get(baseUrl + actionUrl, {
      headers: _headers
    });
  }

  getChildDetail(
    actionUrl: string,
    sysSeq: number,
    childUrl: string,
    childSysSeq: number
  ): Observable<any> {
    // ActionEnums.DETAIL +
    return this.httpclient.get(baseUrl + actionUrl + '/' + sysSeq, {
      headers: _headers
    });
  }

  /*
========================================================================================================
===================== Add / Update / Verify / Delete  Records ==========================================
========================================================================================================
*/
  addData(actionUrl: string, objModel): Observable<any> {
    //commentRemoved(baseUrl + actionUrl);
    // + ActionEnums.ADD

    /*
    for version No
    */

    return this.httpclient.post(baseUrl + actionUrl, objModel, {
      headers: _headers
    });
  }

  submitData(actionUrl: string, objModel): Observable<any> {
    ////commentRemoved>> dataservice');
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.SUBMIT,
      objModel,
      { headers: _headers }
    );
  }
  resubmitData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.RESUBMIT,
      objModel,
      { headers: _headers }
    );
  }
  declineData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.DECLINE,
      objModel,
      { headers: _headers }
    );
  }

  declineAndDeleteViolations(
    actionUrl: string,
    objModel,
    violationSysSeq
  ): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.DECLINE + '/' + violationSysSeq,
      objModel,
      { headers: _headers }
    );
  }

  permitData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.PERMIT,
      objModel,
      { headers: _headers }
    );
  }

  declineDealData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.DEALDECLINE,
      objModel,
      { headers: _headers }
    );
  }
  reboundData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.REBOUND,
      objModel,
      { headers: _headers }
    );
  }

  bookData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.BOOK,
      objModel,
      { headers: _headers }
    );
  }

  approveData(actionUrl: string, objModel): Observable<any> {
    //commentRemoved(objModel);
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.APPROVE,
      objModel,
      { headers: _headers }
    );
  }

  cancelData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.CANCEL,
      objModel,
      { headers: _headers }
    );
  }

  pullbackData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.PULLBACK,
      objModel,
      { headers: _headers }
    );
  }

  maturedData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.MATURED,
      objModel,
      { headers: _headers }
    );
  }

  dlDistRequestData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(baseUrl + actionUrl, objModel, {
      headers: _headers
    });
  }
  dealReleaseLockData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(baseUrl + actionUrl, objModel, {
      headers: _headers
    });
  }
  dealReleaseAllLocks(actionUrl: string): Observable<any> {
    return this.httpclient.post(baseUrl + actionUrl, '', {
      headers: _headers
    });
  }
  dealReleaseParentLock(actionUrl: string): Observable<any> {
    return this.httpclient.post(baseUrl + actionUrl, [], {
      headers: _headers
    });
  }
  dealLockData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(baseUrl + actionUrl, objModel, {
      headers: _headers
    });
  }
  reserveData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.RESERVELIMIT,
      objModel,
      { headers: _headers }
    );
  }

  reboundwithreserveData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.REBOUNDWITHRESERVE,
      objModel,
      { headers: _headers }
    );
  }

  unboundData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.UNBOUND,
      objModel,
      { headers: _headers }
    );
  }

  unboundWithUnReserveData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.UNBOUNDWITHUNRESERVE,
      objModel,
      { headers: _headers }
    );
  }

  rollbackData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.ROLLBACK,
      objModel,
      { headers: _headers }
    );
  }

  unreserveData(actionUrl: string, objModel): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.UNRESERVE,
      objModel,
      { headers: _headers }
    );
  }

  updateData(actionUrl: string, objModel): Observable<any> {
    // + ActionEnums.UPDATE
    return this.httpclient.put(baseUrl + actionUrl, objModel, {
      headers: _headers
    });
  }

  updateValidityData(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.put(
      baseUrl + actionUrl + '/' + _params.sysSeq + '/updatevaliditydate',
      _params,
      { headers: _headers }
    );
  }

  updateValueDate(actionUrl: string, objModel): Observable<any> {
    // debugger
    let date = new Date(objModel.valueDate);
    return this.httpclient.put(
      baseUrl +
        '/transaction' +
        '/' +
        objModel.sysSeq +
        '/updateValueDate?valueDate=' +
        date.toLocaleDateString(),
      objModel,
      { headers: _headers }
    );
  }

  verifyData(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.put(
      baseUrl + actionUrl + '/' + _params.sysSeq + ActionEnums.VERIFY,
      _params,
      { headers: _headers }
    );
  }
  readAsData(actionUrl: string, _params: any): Observable<any> {
    //commentRemoved(_params, 'params');
    return this.httpclient.put(
      baseUrl + actionUrl + ActionEnums.READ,
      _params,
      { headers: _headers }
    );
  }
  unReadData(actionUrl: string, _params: any): Observable<any> {
    //commentRemoved(_params, 'params');
    return this.httpclient.put(
      baseUrl + actionUrl + ActionEnums.UNREAD,
      _params,
      { headers: _headers }
    );
  }
  deleteFailedEmailData(actionUrl: string, _params: any): Observable<Object> {
    //  ;
    //commentRemoved(_headers, 'DELETE CALLED');
    //commentRemoved(_params, 'DELETE CALLED');
    //commentRemoved(baseUrl + actionUrl, 'baseUrl + actionUrl');

    return this.httpclient.put(baseUrl + actionUrl, _params, {
      headers: _headers
    });
  }

  revertData(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.put(
      baseUrl + actionUrl + '/' + _params.sysSeq + ActionEnums.REVERTCHANGES,
      _params,
      { headers: _headers }
    );
  }

  deleteData(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.delete(baseUrl + actionUrl + '/' + _params.sysSeq, {
      // const params = _params.sysSeq;
      // delete _params.sysSeq;
      // ////commentRemoved_params.sysSeq);
      // ////commentRemoved_params);
      // ////commentRemoved/' + params, {
      //   headers: _headers,
      //   params: _params
      // });
      // return this.httpclient.delete(baseUrl + actionUrl + '/' + params, {
      headers: _headers,
      params: _params
    });
  }

  deletesubtabData(actionUrl: string, _params: any): Observable<any> {
    //  ;
    ////commentRemoved
    return this.httpclient.delete(baseUrl + actionUrl, {
      headers: _headers,
      params: _params
    });
  }
  verifysubtabData(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.put(
      baseUrl + actionUrl + ActionEnums.VERIFY,
      _params,
      { headers: _headers }
    );
  }

  revertChangessubtabData(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.put(
      baseUrl + actionUrl + ActionEnums.REVERTCHANGES,
      _params,
      { headers: _headers }
    );
  }

  /*
========================================================================================================
===================== Add / Delete Child Records =======================================================
========================================================================================================
*/

  addChildData(
    actionUrl: string,
    sysSeq: number,
    childUrl: string,
    objModel
  ): Observable<any> {
    // + ActionEnums.ADD
    return this.httpclient.put(
      baseUrl + actionUrl + '/' + sysSeq + '/' + childUrl + ActionEnums.ADD,
      objModel,
      { headers: _headers }
    );
  }
  updateChildData(
    actionUrl: string,
    sysSeq: number,
    childUrl: string,
    objModel
  ): Observable<any> {
    // + ActionEnums.ADD
    return this.httpclient.put(
      baseUrl + actionUrl + '/' + sysSeq + '/' + childUrl + ActionEnums.UPDATE,
      objModel,
      { headers: _headers }
    );
  }
  deleteChildData(
    actionUrl: string,
    sysSeq: number,
    childUrl: string,
    childSysSeq: number
  ): Observable<any> {
    return this.httpclient.put(
      baseUrl +
        actionUrl +
        '/' +
        sysSeq +
        '/' +
        childUrl +
        '/' +
        childSysSeq +
        ActionEnums.DELETE,
      '',
      { headers: _headers }
    );
  }

  /*
========================================================================================================
=====================Activate / Deactivate Records =====================================================
========================================================================================================
*/

  activateData(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.put(
      baseUrl + actionUrl + '/' + _params.sysSeq + ActionEnums.ACTIVATE,
      _params,
      { headers: _headers }
    );
  }

  deactivateData(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.put(
      baseUrl + actionUrl + '/' + _params.sysSeq + ActionEnums.DEACTIVATE,
      _params,
      { headers: _headers }
    );
  }

  /*
========================================================================================================
=====================Associate / Deassociate List Records ==============================================
========================================================================================================
*/

  associateData(
    currentUrl: string,
    sysSeq: number,
    listUrl: string,
    id: number
  ): Observable<any> {
    return this.httpclient.put(
      baseUrl +
        currentUrl +
        '/' +
        sysSeq +
        listUrl +
        '/' +
        id +
        ActionEnums.ASSOCIATE,
      id,
      { headers: _headers }
    );
  }

  specificDisassociateData(
    currentUrl: string,
    sysSeq: number,
    listUrl: string,
    id: number
  ): Observable<any> {
    return this.httpclient.delete(
      baseUrl +
        currentUrl +
        '/' +
        sysSeq +
        listUrl +
        '/' +
        id +
        ActionEnums.DISSOCIATE,
      { headers: _headers }
    );
  }
  dissociateData(
    currentUrl: string,
    sysSeq: number,
    listUrl: string,
    id: number
  ): Observable<any> {
    return this.httpclient.put(
      baseUrl +
        currentUrl +
        '/' +
        sysSeq +
        listUrl +
        '/' +
        id +
        ActionEnums.DISSOCIATE,
      id,
      { headers: _headers }
    );
  }
  multiassociateData(
    currentUrl: string,
    sysSeq: number,
    listUrl: string,
    id: any
  ): Observable<any> {
    // //commentRemoved(id,"")
    return this.httpclient.put(
      baseUrl + currentUrl + '/' + sysSeq + listUrl + ActionEnums.ASSOCIATE,
      id,
      { headers: _headers }
    );
  }

  /*
========================================================================================================
===================== Add / Update / Verify / Delete Files ==========================================
========================================================================================================
*/

  addFile(actionUrl: string, _params: any): any {
    const _headers = new HttpHeaders({
      locale: lang
    });
    const req = new HttpRequest('POST', baseUrl + actionUrl, _params, {
      headers: _headers,
      reportProgress: true,
      responseType: 'json'
    });
    return this.httpclient.request(req);
  }

  getFiles(actionUrl: string, linkedDealSysSeq) {
    return this.httpclient.get<FileUpload>(
      baseUrl + actionUrl + '/' + linkedDealSysSeq,
      { headers: _headers }
    );
  }

  downloadFile(actionUrl: string, sysSeq): any {
    return this.http.get(baseUrl + actionUrl + '/' + sysSeq, {
      responseType: ResponseContentType.Blob
    });
  }

  downloadFileOnePage(actionUrl: string, sysSeq, _params): any {
    return this.http.get(baseUrl + actionUrl + '/' + sysSeq, {
      responseType: ResponseContentType.Blob,
      params: _params
    });
  }

  downloadFileLac(actionUrl: string, data, _params): any {
    // debugger;
    return this.httpclient.post(baseUrl + actionUrl, data, {
      // responseType: ResponseContentType.Blob,
      params: _params
    });
  }

  cleanDir(actionUrl) {
    return this.httpclient.get(baseUrl + actionUrl);
  }

  deleteFile(actionUrl: string, sysSeq, _params): any {
    return this.httpclient.delete(baseUrl + actionUrl + '/' + sysSeq, {
      headers: _headers,
      params: _params
    });
  }

  updateFile(actionUrl: string, objModel, _params): Observable<any> {
    return this.httpclient.put(baseUrl + actionUrl, objModel, {
      headers: _headers,
      params: _params
    });
  }

  /*
========================================================================================================
===================== Add / Update / Verify / Delete Files ==========================================
========================================================================================================
*/

  getResult(actionUrl: string, _params: any): Observable<any> {
    return this.httpclient.post(
      baseUrl + actionUrl + ActionEnums.GRID,
      _params,
      { headers: _headers }
    );
  }

  AddEmailRecipient(actionUrl, sysSeq, record): Observable<any> {
    // //commentRemoved(id,"")
    return this.httpclient.put(
      baseUrl +
        '/messageworkflow/' +
        sysSeq +
        actionUrl +
        ActionEnums.ASSOCIATE,
      record,
      { headers: _headers }
    );
  }
}
