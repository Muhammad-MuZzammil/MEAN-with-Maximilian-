import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimittypeDetailContainerComponent } from './limittype-detail-container.component';

describe('LimittypeDetailContainerComponent', () => {
  let component: LimittypeDetailContainerComponent;
  let fixture: ComponentFixture<LimittypeDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LimittypeDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimittypeDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
