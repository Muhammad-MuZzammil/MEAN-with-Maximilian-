import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CommitedLookupComponent } from './commited-lookup.component';

describe('CommitedLookupComponent', () => {
  let component: CommitedLookupComponent;
  let fixture: ComponentFixture<CommitedLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CommitedLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CommitedLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
