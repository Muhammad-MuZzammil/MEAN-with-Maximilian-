import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CorrriskHomeComponent } from './corrrisk-home.component';

describe('CorrriskHomeComponent', () => {
  let component: CorrriskHomeComponent;
  let fixture: ComponentFixture<CorrriskHomeComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CorrriskHomeComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CorrriskHomeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
