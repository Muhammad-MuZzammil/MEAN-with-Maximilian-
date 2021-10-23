import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SectorDetailContainerComponent } from './sector-detail-container.component';

describe('SectorDetailContainerComponent', () => {
  let component: SectorDetailContainerComponent;
  let fixture: ComponentFixture<SectorDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ SectorDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SectorDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
