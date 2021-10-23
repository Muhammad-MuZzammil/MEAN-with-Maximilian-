import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LtfacilityLookupFromcblimitshareComponent } from './ltfacility-lookup-fromcblimitshare.component';

describe('LtfacilityLookupFromcblimitshareComponent', () => {
  let component: LtfacilityLookupFromcblimitshareComponent;
  let fixture: ComponentFixture<LtfacilityLookupFromcblimitshareComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LtfacilityLookupFromcblimitshareComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      LtfacilityLookupFromcblimitshareComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
