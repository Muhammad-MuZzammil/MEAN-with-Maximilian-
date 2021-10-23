import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { PortfoliocapsComponent } from './portfoliocaps.component';

describe('PortfoliocapsComponent', () => {
  let component: PortfoliocapsComponent;
  let fixture: ComponentFixture<PortfoliocapsComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [PortfoliocapsComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(PortfoliocapsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
