import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ActortypeLookupComponent } from './actortype-lookup.component';

describe('ActortypeLookupComponent', () => {
  let component: ActortypeLookupComponent;
  let fixture: ComponentFixture<ActortypeLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ ActortypeLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ActortypeLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
