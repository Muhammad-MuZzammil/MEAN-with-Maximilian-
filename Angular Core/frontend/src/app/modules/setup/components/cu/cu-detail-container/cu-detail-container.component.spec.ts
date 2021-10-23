import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CuDetailContainerComponent } from './cu-detail-container.component';

describe('CuDetailContainerComponent', () => {
  let component: CuDetailContainerComponent;
  let fixture: ComponentFixture<CuDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CuDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CuDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
