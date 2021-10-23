import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DsrDetailContainerComponent } from './dsr-detail-container.component';

describe('DsrDetailContainerComponent', () => {
  let component: DsrDetailContainerComponent;
  let fixture: ComponentFixture<DsrDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DsrDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DsrDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
