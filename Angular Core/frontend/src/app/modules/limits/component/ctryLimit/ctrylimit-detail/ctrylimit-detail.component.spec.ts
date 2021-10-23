import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CtrylimitDetailComponent } from './ctrylimit-detail.component';

describe('CtrylimitDetailComponent', () => {
  let component: CtrylimitDetailComponent;
  let fixture: ComponentFixture<CtrylimitDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CtrylimitDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CtrylimitDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
