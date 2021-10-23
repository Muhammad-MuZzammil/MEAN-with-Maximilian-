import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { PortfoliocapsDetailContainerComponent } from './portfoliocaps-detail-container.component';

describe('PortfoliocapsDetailContainerComponent', () => {
  let component: PortfoliocapsDetailContainerComponent;
  let fixture: ComponentFixture<PortfoliocapsDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [PortfoliocapsDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(PortfoliocapsDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
