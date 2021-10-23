import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealActorComponent } from './deal-actor.component';

describe('DealActorComponent', () => {
  let component: DealActorComponent;
  let fixture: ComponentFixture<DealActorComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DealActorComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealActorComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
