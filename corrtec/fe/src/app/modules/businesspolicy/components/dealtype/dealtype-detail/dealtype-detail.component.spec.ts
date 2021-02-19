import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealtypeDetailComponent } from './dealtype-detail.component';

describe('DealtypeDetailComponent', () => {
  let component: DealtypeDetailComponent;
  let fixture: ComponentFixture<DealtypeDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DealtypeDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealtypeDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
