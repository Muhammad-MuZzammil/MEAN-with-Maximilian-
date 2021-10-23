import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CuDetailComponent } from './cu-detail.component';

describe('CuDetailComponent', () => {
  let component: CuDetailComponent;
  let fixture: ComponentFixture<CuDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CuDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CuDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
