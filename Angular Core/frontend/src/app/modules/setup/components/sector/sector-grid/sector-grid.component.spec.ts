import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SectorGridComponent } from './sector-grid.component';

describe('SectorGridComponent', () => {
  let component: SectorGridComponent;
  let fixture: ComponentFixture<SectorGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ SectorGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SectorGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
