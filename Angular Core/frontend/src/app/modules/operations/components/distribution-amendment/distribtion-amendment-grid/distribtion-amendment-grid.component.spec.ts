import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistribtionAmendmentGridComponent } from './distribtion-amendment-grid.component';

describe('DistribtionAmendmentGridComponent', () => {
  let component: DistribtionAmendmentGridComponent;
  let fixture: ComponentFixture<DistribtionAmendmentGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistribtionAmendmentGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DistribtionAmendmentGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
