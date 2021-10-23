import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { UCRGridComponent } from './ucr-grid.component';

describe('LgdGridComponent', () => {
  let component: UCRGridComponent;
  let fixture: ComponentFixture<UCRGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ UCRGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(UCRGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
