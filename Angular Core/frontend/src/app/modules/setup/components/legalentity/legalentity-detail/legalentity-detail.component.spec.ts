import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LegalentityDetailComponent } from './legalentity-detail.component';

describe('LegalentityDetailComponent', () => {
  let component: LegalentityDetailComponent;
  let fixture: ComponentFixture<LegalentityDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LegalentityDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LegalentityDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
