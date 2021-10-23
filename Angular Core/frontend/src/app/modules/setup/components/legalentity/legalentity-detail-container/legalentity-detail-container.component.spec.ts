import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LegalentityDetailContainerComponent } from './legalentity-detail-container.component';

describe('LegalentityDetailContainerComponent', () => {
  let component: LegalentityDetailContainerComponent;
  let fixture: ComponentFixture<LegalentityDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LegalentityDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LegalentityDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
