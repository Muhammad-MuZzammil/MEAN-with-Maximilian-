import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { GeneratedReportsGridComponent } from './generated-reports-grid.component';

describe('GeneratedReportsGridComponent', () => {
  let component: GeneratedReportsGridComponent;
  let fixture: ComponentFixture<GeneratedReportsGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [GeneratedReportsGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(GeneratedReportsGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
