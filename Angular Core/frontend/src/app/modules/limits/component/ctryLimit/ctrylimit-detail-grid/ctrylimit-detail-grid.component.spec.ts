import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CtrylimitDetailGridComponent } from './ctrylimit-detail-grid.component';

describe('CtrylimitDetailGridComponent', () => {
  let component: CtrylimitDetailGridComponent;
  let fixture: ComponentFixture<CtrylimitDetailGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CtrylimitDetailGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CtrylimitDetailGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
