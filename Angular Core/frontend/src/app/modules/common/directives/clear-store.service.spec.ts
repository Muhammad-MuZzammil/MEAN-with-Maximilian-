import { TestBed } from '@angular/core/testing';

import { ClearStoreService } from './clear-store.service';

describe('ClearStoreService', () => {
  beforeEach(() => TestBed.configureTestingModule({}));

  it('should be created', () => {
    const service: ClearStoreService = TestBed.get(ClearStoreService);
    expect(service).toBeTruthy();
  });
});
