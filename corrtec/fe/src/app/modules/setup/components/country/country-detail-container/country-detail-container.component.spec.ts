import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CountryDetailContainerComponent } from './country-detail-container.component';
import { DxTabPanelModule } from 'devextreme-angular';
import { appStoreProviders } from '../../../../../appstore/app.store';



describe('CountryDetailContainerComponent', () => {
  let component: CountryDetailContainerComponent;
  let fixture: ComponentFixture<CountryDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CountryDetailContainerComponent ],
      imports:[DxTabPanelModule],
      providers:[appStoreProviders]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CountryDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
