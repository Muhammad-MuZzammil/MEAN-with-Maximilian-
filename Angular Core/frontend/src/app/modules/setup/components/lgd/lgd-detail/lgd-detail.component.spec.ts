import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LgdDetailComponent } from './lgd-detail.component';

describe('LgdDetailComponent', () => {
  let component: LgdDetailComponent;
  let fixture: ComponentFixture<LgdDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LgdDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LgdDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
