import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CblimitGridComponent } from './cblimit-grid.component';

describe('CblimitGridComponent', () => {
  let component: CblimitGridComponent;
  let fixture: ComponentFixture<CblimitGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CblimitGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CblimitGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
