import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CrossReferencingListComponent } from './cross-referencing-list.component';

describe('CrossReferencingListComponent', () => {
  let component: CrossReferencingListComponent;
  let fixture: ComponentFixture<CrossReferencingListComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CrossReferencingListComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CrossReferencingListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
