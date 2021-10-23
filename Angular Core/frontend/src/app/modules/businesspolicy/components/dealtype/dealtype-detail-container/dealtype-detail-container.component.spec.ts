import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealtypeDetailContainerComponent } from './dealtype-detail-container.component';

describe('DealtypeDetailContainerComponent', () => {
  let component: DealtypeDetailContainerComponent;
  let fixture: ComponentFixture<DealtypeDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DealtypeDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealtypeDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
