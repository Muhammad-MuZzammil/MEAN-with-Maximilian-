const corrHeaders = new Headers({
  'Content-Type': 'application/json; charset=UTF-8',
  Bearer: ''
});

export function getData(url): Promise<any> {
  return fetch(url, {
    method: 'get',
    headers: corrHeaders,
    mode: 'cors'
  })
    .then(status)
    .then(json)
    .then(function(resData) {
      return Promise.resolve(resData);
    })
    .catch(function(error) {
      ////commentRemoved
      return Promise.reject(error);
    });
}

export function postData(url, reqData): Promise<any> {
  return fetch(url, {
    method: 'post',
    headers: corrHeaders,
    mode: 'cors',
    body: JSON.stringify(reqData)
  })
    .then(status)
    .then(json)
    .then(function(resData) {
      return Promise.resolve(resData);
    })
    .catch(function(error) {
      ////commentRemoved
      return Promise.reject(error);
    });
}

export function putData(url, reqData): Promise<any> {
  return fetch(url, {
    method: 'put',
    headers: corrHeaders,
    mode: 'cors',
    body: reqData
  })
    .then(status)
    .then(json)
    .then(function(resData) {
      return Promise.resolve(resData);
    })
    .catch(function(error) {
      ////commentRemoved
      return Promise.reject(error);
    });
}

export function deleteData(url): Promise<any> {
  return fetch(url, {
    method: 'delete',
    headers: corrHeaders,
    mode: 'cors'
  })
    .then(status)
    .catch(function(error) {
      ////commentRemoved
      return Promise.reject(error);
    });
}

/***************************/

function status(response) {
  if (response.status >= 200 && response.status < 300) {
    return Promise.resolve(response);
  } else {
    return Promise.reject(new Error(response));
  }
}

function json(response) {
  return response.json();
}

/***************************/
