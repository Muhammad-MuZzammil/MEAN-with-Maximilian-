import { TestBed, inject } from '@angular/core/testing';

import { CorrValidationService } from './corr-validation.service';

describe('CorrValidationService', () => {
  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [CorrValidationService]
    });
  });

  it('should be created', inject([CorrValidationService], (service: CorrValidationService) => {
    expect(service).toBeTruthy();
  }));
});
