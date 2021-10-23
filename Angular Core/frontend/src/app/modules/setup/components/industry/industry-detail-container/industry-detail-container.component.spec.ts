import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { IndustryDetailContainerComponent } from './industry-detail-container.component';

describe('IndustryDetailContainerComponent', () => {
  let component: IndustryDetailContainerComponent;
  let fixture: ComponentFixture<IndustryDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ IndustryDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(IndustryDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
