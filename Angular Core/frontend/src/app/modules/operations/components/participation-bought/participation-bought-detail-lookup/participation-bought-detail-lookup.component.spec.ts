import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ParticipationBoughtDetailLookupComponent } from './participation-bought-detail-lookup.component';

describe('ParticipationBoughtDetailLookupComponent', () => {
  let component: ParticipationBoughtDetailLookupComponent;
  let fixture: ComponentFixture<ParticipationBoughtDetailLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ParticipationBoughtDetailLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ParticipationBoughtDetailLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
