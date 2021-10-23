import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DetailNavigationComponent } from './detail-navigation.component';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { DataService } from '../../../../../appstore/data.service';
import { appStoreProviders } from '../../../../../appstore/app.store';

describe('DetailNavigationComponent', () => {
  let component: DetailNavigationComponent;
  let fixture: ComponentFixture<DetailNavigationComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DetailNavigationComponent ],
      imports: [HttpClientTestingModule],
      providers: [DataService, appStoreProviders]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DetailNavigationComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
