import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { USERDetailContainerComponent } from './user-detail-container.component';

describe('USERDetailContainerComponent', () => {
  let component: USERDetailContainerComponent;
  let fixture: ComponentFixture<USERDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ USERDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(USERDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
