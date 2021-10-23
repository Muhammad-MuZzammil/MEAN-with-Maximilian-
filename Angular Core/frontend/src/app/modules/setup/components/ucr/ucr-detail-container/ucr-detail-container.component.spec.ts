import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { UCRDetailContainerComponent } from './ucr-detail-container.component';

describe('UCRDetailContainerComponent', () => {
  let component: UCRDetailContainerComponent;
  let fixture: ComponentFixture<UCRDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ UCRDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(UCRDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
