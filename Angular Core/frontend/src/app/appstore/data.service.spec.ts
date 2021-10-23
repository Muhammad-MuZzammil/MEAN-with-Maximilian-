import { TestBed, getTestBed, inject } from '@angular/core/testing';
import {
  HttpClientTestingModule,
  HttpTestingController
} from '@angular/common/http/testing';
import { HttpParams } from '@angular/common/http';
import { DataService } from './data.service';
// import { Country } from 'app/modules/setup/components/country/country';

describe('DataService', () => {
  let injector;
  let service: DataService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
      providers: [DataService]
    });

    injector = getTestBed();
    service = injector.get(DataService);
    httpMock = injector.get(HttpTestingController);
  });

  describe('#getAll in DataService', () => {
    it('should return Country[] grid data', () => {
      // let dummyCountries: {};
      // service.getAll('http://localhost:8082/country/get').subscribe(data => {
      //  expect(data.length).toBeGreaterThan(2);
      //  expect(data).toEqual(dummyCountries);
      // });
      // const req1 = httpMock.match(`http://localhost:8082/country/get`);
      // const req = httpMock.expectOne(`http://localhost:8082/country/get`);
      // //commentRemoved(req.request.url);
      //  expect(req.request.method).toBe('GET');
      //  req.flush(dummyCountries);
    });
  });
  /*
  describe('#search', () => {
    const dummyParams = new HttpParams().set('q', 'cironunes');

    it('should throw an error if trying to search for not supported `what`', () => {
      service.search('unknown', dummyParams)
        .subscribe(() => {}, err => {
          expect(err).toBe(`Searching for unknown is not supported. The available types are: ${service.WHAT.join(', ')}.`);
        });

      const req = httpMock.expectNone(`${service.API_URL}/search/users?q=cironunes`);
    });

    it('should return an Observable<SearchResults>', () => {
      service.search('users', dummyParams)
        .subscribe(result => {
          expect(result.items.length).toBe(2);
        });

      const req = httpMock.expectOne(`${service.API_URL}/search/users?q=cironunes`);
      expect(req.request.url).toBe(`${service.API_URL}/search/users`);
      expect(req.request.params).toEqual(dummyParams);

      req.flush({
        incomplete_results: false,
        items: [{}, {}],
        total_count: 2
      });
    });
  });
*/
});
