import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LegalentityGridComponent } from './legalentity-grid.component';

describe('LegalentityGridComponent', () => {
  let component: LegalentityGridComponent;
  let fixture: ComponentFixture<LegalentityGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LegalentityGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LegalentityGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
