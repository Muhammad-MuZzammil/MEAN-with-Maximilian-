import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistribtionAmendmentDetailComponent } from './distribtion-amendment-detail.component';

describe('DistribtionAmendmentDetailComponent', () => {
  let component: DistribtionAmendmentDetailComponent;
  let fixture: ComponentFixture<DistribtionAmendmentDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistribtionAmendmentDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DistribtionAmendmentDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
