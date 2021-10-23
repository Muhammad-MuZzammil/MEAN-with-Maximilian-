import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { GroupLookupComponent } from './group-lookup.component';

describe('GroupLookupComponent', () => {
  let component: GroupLookupComponent;
  let fixture: ComponentFixture<GroupLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [GroupLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(GroupLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
