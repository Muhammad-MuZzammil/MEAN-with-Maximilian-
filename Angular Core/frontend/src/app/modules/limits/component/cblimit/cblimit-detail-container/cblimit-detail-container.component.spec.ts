import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CblimitDetailContainerComponent } from './cblimit-detail-container.component';

describe('CblimitDetailContainerComponent', () => {
  let component: CblimitDetailContainerComponent;
  let fixture: ComponentFixture<CblimitDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CblimitDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CblimitDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
