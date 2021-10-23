import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SystemDetailContainerComponent } from './system-detail-container.component';

describe('SystemDetailContainerComponent', () => {
  let component: SystemDetailContainerComponent;
  let fixture: ComponentFixture<SystemDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ SystemDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SystemDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
