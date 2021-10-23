import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CblimitComponent } from './cblimit.component';

describe('CblimitComponent', () => {
  let component: CblimitComponent;
  let fixture: ComponentFixture<CblimitComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CblimitComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CblimitComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
