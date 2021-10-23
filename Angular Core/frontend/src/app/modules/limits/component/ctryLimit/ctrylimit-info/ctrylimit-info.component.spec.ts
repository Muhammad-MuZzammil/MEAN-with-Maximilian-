import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CtrylimitInfoComponent } from './ctrylimit-info.component';

describe('CtrylimitInfoComponent', () => {
  let component: CtrylimitInfoComponent;
  let fixture: ComponentFixture<CtrylimitInfoComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CtrylimitInfoComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CtrylimitInfoComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
