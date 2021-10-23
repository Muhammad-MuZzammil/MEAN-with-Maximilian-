import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealActorDetailContainerComponent } from './deal-actor-detail-container.component';

describe('DealActorDetailContainerComponent', () => {
  let component: DealActorDetailContainerComponent;
  let fixture: ComponentFixture<DealActorDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DealActorDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealActorDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
