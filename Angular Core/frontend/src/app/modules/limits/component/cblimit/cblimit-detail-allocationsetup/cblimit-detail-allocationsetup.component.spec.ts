import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CblimitDetailAllocationsetupComponent } from './cblimit-detail-allocationsetup.component';

describe('CblimitDetailAllocationsetupComponent', () => {
  let component: CblimitDetailAllocationsetupComponent;
  let fixture: ComponentFixture<CblimitDetailAllocationsetupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CblimitDetailAllocationsetupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CblimitDetailAllocationsetupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
