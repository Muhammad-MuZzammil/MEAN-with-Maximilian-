import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CblimitDetailComponent } from './cblimit-detail.component';

describe('CblimitDetailComponent', () => {
  let component: CblimitDetailComponent;
  let fixture: ComponentFixture<CblimitDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CblimitDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CblimitDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
