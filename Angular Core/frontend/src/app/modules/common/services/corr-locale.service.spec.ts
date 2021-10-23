import { TestBed } from '@angular/core/testing';

import { CorrLocaleService } from './corr-locale.service';

describe('CorrLocaleService', () => {
  beforeEach(() => TestBed.configureTestingModule({}));

  it('should be created', () => {
    const service: CorrLocaleService = TestBed.get(CorrLocaleService);
    expect(service).toBeTruthy();
  });
});
