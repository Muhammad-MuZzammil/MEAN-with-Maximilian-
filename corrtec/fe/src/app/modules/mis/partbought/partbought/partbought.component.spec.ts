import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { PartboughtComponent } from './partbought.component';

describe('PartboughtComponent', () => {
  let component: PartboughtComponent;
  let fixture: ComponentFixture<PartboughtComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [PartboughtComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(PartboughtComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
