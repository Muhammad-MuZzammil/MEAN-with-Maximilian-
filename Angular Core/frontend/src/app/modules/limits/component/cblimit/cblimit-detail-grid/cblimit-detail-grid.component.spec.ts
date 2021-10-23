import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CblimitDetailGridComponent } from './cblimit-detail-grid.component';

describe('CblimitDetailGridComponent', () => {
  let component: CblimitDetailGridComponent;
  let fixture: ComponentFixture<CblimitDetailGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CblimitDetailGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CblimitDetailGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
