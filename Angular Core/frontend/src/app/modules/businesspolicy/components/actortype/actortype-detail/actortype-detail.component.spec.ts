import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ActortypeDetailComponent } from './actortype-detail.component';

describe('ActortypeDetailComponent', () => {
  let component: ActortypeDetailComponent;
  let fixture: ComponentFixture<ActortypeDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ActortypeDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ActortypeDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
