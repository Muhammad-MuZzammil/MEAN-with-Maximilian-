import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimittypeDetailComponent } from './limittype-detail.component';

describe('LimittypeDetailComponent', () => {
  let component: LimittypeDetailComponent;
  let fixture: ComponentFixture<LimittypeDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LimittypeDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimittypeDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
