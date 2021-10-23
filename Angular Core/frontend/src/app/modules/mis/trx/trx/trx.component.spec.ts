import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { TrxPbComponent } from './trx.component';

describe('TrxPbComponent', () => {
  let component: TrxPbComponent;
  let fixture: ComponentFixture<TrxPbComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [TrxPbComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(TrxPbComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
