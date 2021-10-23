import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CtrylimitDetailGridLookupComponent } from './ctrylimit-detail-grid-lookup.component';

describe('CtrylimitDetailGridLookupComponent', () => {
  let component: CtrylimitDetailGridLookupComponent;
  let fixture: ComponentFixture<CtrylimitDetailGridLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CtrylimitDetailGridLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CtrylimitDetailGridLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
