import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistribtionAmendmentDetailContainerComponent } from './distribtion-amendment-detail-container.component';

describe('DistribtionAmendmentDetailContainerComponent', () => {
  let component: DistribtionAmendmentDetailContainerComponent;
  let fixture: ComponentFixture<DistribtionAmendmentDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistribtionAmendmentDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      DistribtionAmendmentDetailContainerComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
