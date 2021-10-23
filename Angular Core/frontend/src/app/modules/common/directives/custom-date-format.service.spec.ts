import { TestBed } from '@angular/core/testing';

import { CustomDateFormatService } from './custom-date-format.service';

describe('CustomDateFormatService', () => {
  beforeEach(() => TestBed.configureTestingModule({}));

  it('should be created', () => {
    const service: CustomDateFormatService = TestBed.get(
      CustomDateFormatService
    );
    expect(service).toBeTruthy();
  });
});
