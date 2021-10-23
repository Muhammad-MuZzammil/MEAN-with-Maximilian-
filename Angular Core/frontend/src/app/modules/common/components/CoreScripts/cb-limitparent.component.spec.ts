import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CbLimitparentComponent } from './cb-limitparent.component';

describe('CbLimitparentComponent', () => {
  let component: CbLimitparentComponent;
  let fixture: ComponentFixture<CbLimitparentComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CbLimitparentComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CbLimitparentComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
