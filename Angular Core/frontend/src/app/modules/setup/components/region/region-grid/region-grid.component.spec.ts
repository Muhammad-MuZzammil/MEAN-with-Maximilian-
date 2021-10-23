import { async, ComponentFixture, TestBed } from '@angular/core/testing';
import { RegionGridComponent } from './region-grid.component';
import { DxDataGridModule, DxTabPanelModule } from 'devextreme-angular';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { DataService } from '../../../../../appstore/data.service';
import { appStoreProviders } from '../../../../../appstore/app.store';
import { DetailNavigationComponent } from '../../../../common/components/CustomControls/detail-navigation/detail-navigation.component';
import { CountryDetailContainerComponent } from '../../country/country-detail-container/country-detail-container.component';



describe('RegionComponent', () => {
  let component: RegionGridComponent;
  let fixture: ComponentFixture<RegionGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RegionGridComponent, CountryDetailContainerComponent],
      imports: [DxDataGridModule, DxTabPanelModule, HttpClientTestingModule],
      providers: [DataService, appStoreProviders]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RegionGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
