import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CtrylimitDetailAllocationsetupComponent } from './ctrylimit-detail-allocationsetup.component';

describe('CtrylimitDetailAllocationsetupComponent', () => {
  let component: CtrylimitDetailAllocationsetupComponent;
  let fixture: ComponentFixture<CtrylimitDetailAllocationsetupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CtrylimitDetailAllocationsetupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CtrylimitDetailAllocationsetupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
