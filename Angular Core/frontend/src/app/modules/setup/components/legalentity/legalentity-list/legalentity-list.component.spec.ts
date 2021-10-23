import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LegalentityListComponent } from './legalentity-list.component';

describe('LegalentityListComponent', () => {
  let component: LegalentityListComponent;
  let fixture: ComponentFixture<LegalentityListComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LegalentityListComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LegalentityListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
