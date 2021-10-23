import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { PortfoliocapsGridComponent } from './portfoliocaps-grid.component';

describe('PortfoliocapsGridComponent', () => {
  let component: PortfoliocapsGridComponent;
  let fixture: ComponentFixture<PortfoliocapsGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [PortfoliocapsGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(PortfoliocapsGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
