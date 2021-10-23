import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { UCRDetailComponent } from './ucr-detail.component';

describe('LgdDetailComponent', () => {
  let component: UCRDetailComponent;
  let fixture: ComponentFixture<UCRDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ UCRDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(UCRDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
