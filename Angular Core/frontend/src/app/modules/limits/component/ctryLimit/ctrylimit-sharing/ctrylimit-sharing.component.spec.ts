import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CtrylimitSharingComponent } from './ctrylimit-sharing.component';

describe('CtrylimitSharingComponent', () => {
  let component: CtrylimitSharingComponent;
  let fixture: ComponentFixture<CtrylimitSharingComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CtrylimitSharingComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CtrylimitSharingComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
