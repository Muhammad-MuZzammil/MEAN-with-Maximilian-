import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { PortfoliocapsLookupComponent } from './portfoliocaps-lookup.component';

describe('PortfoliocapsLookupComponent', () => {
  let component: PortfoliocapsLookupComponent;
  let fixture: ComponentFixture<PortfoliocapsLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [PortfoliocapsLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(PortfoliocapsLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
