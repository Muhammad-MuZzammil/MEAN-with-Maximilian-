import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CtrylimitInfoLookupComponent } from './ctrylimit-info-lookup.component';

describe('CtrylimitInfoLookupComponent', () => {
  let component: CtrylimitInfoLookupComponent;
  let fixture: ComponentFixture<CtrylimitInfoLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CtrylimitInfoLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CtrylimitInfoLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
