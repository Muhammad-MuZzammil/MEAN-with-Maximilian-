import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CtrylimitComponent } from './ctrylimit.component';

describe('CtrylimitComponent', () => {
  let component: CtrylimitComponent;
  let fixture: ComponentFixture<CtrylimitComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CtrylimitComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CtrylimitComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
