import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CblimitInfoLookupComponent } from './cblimit-info-lookup.component';

describe('CblimitInfoLookupComponent', () => {
  let component: CblimitInfoLookupComponent;
  let fixture: ComponentFixture<CblimitInfoLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CblimitInfoLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CblimitInfoLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
