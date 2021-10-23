import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CblimitSharingComponent } from './cblimit-sharing.component';

describe('CblimitSharingComponent', () => {
  let component: CblimitSharingComponent;
  let fixture: ComponentFixture<CblimitSharingComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CblimitSharingComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CblimitSharingComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
