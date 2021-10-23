import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { PartboughtAllDetailComponent } from './partbought-all-detail.component';

describe('PartboughtAllDetailComponent', () => {
  let component: PartboughtAllDetailComponent;
  let fixture: ComponentFixture<PartboughtAllDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [PartboughtAllDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(PartboughtAllDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
