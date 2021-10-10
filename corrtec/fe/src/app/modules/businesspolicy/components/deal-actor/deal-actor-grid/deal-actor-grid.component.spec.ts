import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealActorGridComponent } from './deal-actor-grid.component';

describe('DealActorGridComponent', () => {
  let component: DealActorGridComponent;
  let fixture: ComponentFixture<DealActorGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DealActorGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealActorGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
