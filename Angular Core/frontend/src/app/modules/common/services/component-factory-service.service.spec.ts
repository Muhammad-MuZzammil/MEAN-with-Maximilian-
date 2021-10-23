import { TestBed } from '@angular/core/testing';

import { ComponentFactoryServiceService } from './component-factory-service.service';

describe('ComponentFactoryServiceService', () => {
  beforeEach(() => TestBed.configureTestingModule({}));

  it('should be created', () => {
    const service: ComponentFactoryServiceService = TestBed.get(
      ComponentFactoryServiceService
    );
    expect(service).toBeTruthy();
  });
});
