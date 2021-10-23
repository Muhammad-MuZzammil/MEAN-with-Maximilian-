import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { PermanentMisComponent } from './permanent-mis.component';

describe('PermanentMisComponent', () => {
  let component: PermanentMisComponent;
  let fixture: ComponentFixture<PermanentMisComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [PermanentMisComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(PermanentMisComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
