import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { UCRComponent } from './ucr.component';

describe('UCRComponent', () => {
  let component: UCRComponent;
  let fixture: ComponentFixture<UCRComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ UCRComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(UCRComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
