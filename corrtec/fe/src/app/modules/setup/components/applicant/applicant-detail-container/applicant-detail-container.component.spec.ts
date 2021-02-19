import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ApplicantDetailContainerComponent } from './applicant-detail-container.component';

describe('ApplicantDetailContainerComponent', () => {
  let component: ApplicantDetailContainerComponent;
  let fixture: ComponentFixture<ApplicantDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ ApplicantDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ApplicantDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
