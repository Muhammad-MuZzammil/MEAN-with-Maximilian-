import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealActionLookupComponent } from './deal-action-lookup.component';

describe('DealActionLookupComponent', () => {
  let component: DealActionLookupComponent;
  let fixture: ComponentFixture<DealActionLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DealActionLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealActionLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
