import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LgdDetailContainerComponent } from './lgd-detail-container.component';

describe('LgdDetailContainerComponent', () => {
  let component: LgdDetailContainerComponent;
  let fixture: ComponentFixture<LgdDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LgdDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LgdDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
