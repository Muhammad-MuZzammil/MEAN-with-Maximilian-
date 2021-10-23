import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealActorDetailComponent } from './deal-actor-detail.component';

describe('DealActorDetailComponent', () => {
  let component: DealActorDetailComponent;
  let fixture: ComponentFixture<DealActorDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DealActorDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealActorDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
