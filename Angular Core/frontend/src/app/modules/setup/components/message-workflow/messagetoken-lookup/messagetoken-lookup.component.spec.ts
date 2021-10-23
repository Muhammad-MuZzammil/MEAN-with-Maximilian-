import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { MessagetokenLookupComponent } from './messagetoken-lookup.component';

describe('MessagetokenLookupComponent', () => {
  let component: MessagetokenLookupComponent;
  let fixture: ComponentFixture<MessagetokenLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [MessagetokenLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(MessagetokenLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
