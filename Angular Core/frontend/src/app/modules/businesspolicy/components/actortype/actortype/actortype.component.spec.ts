import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ActortypeComponent } from './actortype.component';

describe('ActortypeComponent', () => {
  let component: ActortypeComponent;
  let fixture: ComponentFixture<ActortypeComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ActortypeComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ActortypeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
