import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CtrylimitDetailContainerComponent } from './ctrylimit-detail-container.component';

describe('CtrylimitDetailContainerComponent', () => {
  let component: CtrylimitDetailContainerComponent;
  let fixture: ComponentFixture<CtrylimitDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CtrylimitDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CtrylimitDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
