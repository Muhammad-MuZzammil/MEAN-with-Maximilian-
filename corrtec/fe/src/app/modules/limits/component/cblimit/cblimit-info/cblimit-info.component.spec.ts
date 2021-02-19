import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CblimitInfoComponent } from './cblimit-info.component';

describe('CblimitInfoComponent', () => {
  let component: CblimitInfoComponent;
  let fixture: ComponentFixture<CblimitInfoComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CblimitInfoComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CblimitInfoComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
