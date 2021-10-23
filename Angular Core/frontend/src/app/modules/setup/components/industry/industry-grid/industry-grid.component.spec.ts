import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { IndustryGridComponent } from './industry-grid.component';

describe('IndustryGridComponent', () => {
  let component: IndustryGridComponent;
  let fixture: ComponentFixture<IndustryGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ IndustryGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(IndustryGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
