import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ChangePinDetailComponent } from './change-pin-detail.component';

describe('ChangePinDetailComponent', () => {
  let component: ChangePinDetailComponent;
  let fixture: ComponentFixture<ChangePinDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ ChangePinDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ChangePinDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
