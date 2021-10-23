import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { PortfoliocapsDetailAllocationsetupComponent } from './portfoliocaps-detail-allocationsetup.component';

describe('PortfoliocapsDetailAllocationsetupComponent', () => {
  let component: PortfoliocapsDetailAllocationsetupComponent;
  let fixture: ComponentFixture<PortfoliocapsDetailAllocationsetupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [PortfoliocapsDetailAllocationsetupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      PortfoliocapsDetailAllocationsetupComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
