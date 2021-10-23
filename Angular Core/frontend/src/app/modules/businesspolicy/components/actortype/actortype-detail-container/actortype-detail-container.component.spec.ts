import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ActortypeDetailContainerComponent } from './actortype-detail-container.component';

describe('ActortypeDetailContainerComponent', () => {
  let component: ActortypeDetailContainerComponent;
  let fixture: ComponentFixture<ActortypeDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ActortypeDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ActortypeDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
