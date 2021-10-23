import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CoreMISComponent } from './core-mis.component';

describe('CoreMISComponent', () => {
  let component: CoreMISComponent;
  let fixture: ComponentFixture<CoreMISComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CoreMISComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CoreMISComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
