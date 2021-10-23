import { TestBed, inject } from '@angular/core/testing';

import { CorrMessagingService } from './corr-messaging.service';

describe('CorrMessagingService', () => {
  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [CorrMessagingService]
    });
  });

  it('should be created', inject([CorrMessagingService], (service: CorrMessagingService) => {
    expect(service).toBeTruthy();
  }));
});
