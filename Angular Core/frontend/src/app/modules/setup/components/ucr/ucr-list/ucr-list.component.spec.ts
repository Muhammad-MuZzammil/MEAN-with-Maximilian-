import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { UcrListComponent } from './ucr-list.component';

describe('UcrListComponent', () => {
  let component: UcrListComponent;
  let fixture: ComponentFixture<UcrListComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [UcrListComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(UcrListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
