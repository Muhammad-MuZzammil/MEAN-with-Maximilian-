import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistribtionAmendmentComponent } from './distribtion-amendment.component';

describe('DistribtionAmendmentComponent', () => {
  let component: DistribtionAmendmentComponent;
  let fixture: ComponentFixture<DistribtionAmendmentComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistribtionAmendmentComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DistribtionAmendmentComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
