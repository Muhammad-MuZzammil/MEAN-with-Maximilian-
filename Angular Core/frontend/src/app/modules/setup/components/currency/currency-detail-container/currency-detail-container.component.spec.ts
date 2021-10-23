import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CurrencyDetailContainerComponent } from './currency-detail-container.component';

describe('CurrencyDetailContainerComponent', () => {
  let component: CurrencyDetailContainerComponent;
  let fixture: ComponentFixture<CurrencyDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CurrencyDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CurrencyDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
