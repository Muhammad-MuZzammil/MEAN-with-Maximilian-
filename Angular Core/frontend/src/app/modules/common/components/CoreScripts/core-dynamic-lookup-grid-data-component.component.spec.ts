import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CoreDynamicLookupGridDataComponentComponent } from './core-dynamic-lookup-grid-data-component.component';

describe('CoreDynamicLookupGridDataComponentComponent', () => {
  let component: CoreDynamicLookupGridDataComponentComponent;
  let fixture: ComponentFixture<CoreDynamicLookupGridDataComponentComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CoreDynamicLookupGridDataComponentComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      CoreDynamicLookupGridDataComponentComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
