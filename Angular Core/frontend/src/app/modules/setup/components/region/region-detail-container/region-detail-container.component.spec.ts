import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RegionDetailContainerComponent } from './region-detail-container.component';
import { DxTabPanelModule } from 'devextreme-angular';
import { appStoreProviders } from '../../../../../appstore/app.store';
import { DetailNavigationComponent } from '../../../../common/components/CustomControls/detail-navigation/detail-navigation.component';

describe('RegionDetailContainerComponent', () => {
  let component: RegionDetailContainerComponent;
  let fixture: ComponentFixture<RegionDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RegionDetailContainerComponent,DetailNavigationComponent ],
      imports:[DxTabPanelModule],
      providers:[appStoreProviders]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RegionDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
