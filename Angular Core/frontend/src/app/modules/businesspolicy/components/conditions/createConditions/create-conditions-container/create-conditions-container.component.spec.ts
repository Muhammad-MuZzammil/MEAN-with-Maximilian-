import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CreateConditionsContainerComponent } from './create-conditions-container.component';

describe('CreateConditionsContainerComponent', () => {
  let component: CreateConditionsContainerComponent;
  let fixture: ComponentFixture<CreateConditionsContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CreateConditionsContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CreateConditionsContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
