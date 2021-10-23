import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CtrylimitGridComponent } from './ctrylimit-grid.component';

describe('CtrylimitGridComponent', () => {
  let component: CtrylimitGridComponent;
  let fixture: ComponentFixture<CtrylimitGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CtrylimitGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CtrylimitGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
